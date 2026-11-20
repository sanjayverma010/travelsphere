package com.travelsphere.ui;

import com.travelsphere.places.Place;
import com.travelsphere.places.PlaceCatalog;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;

@Route(value = "nearby", layout = MainLayout.class)
@PageTitle("Nearby Tourist Places | TravelSphere")
public class NearbyView extends HorizontalLayout implements BeforeEnterObserver {

    private final VerticalLayout listPane = new VerticalLayout();
    private final Div mapContainer = new Div();
    private final VerticalLayout cardsContainer = new VerticalLayout();
    private final Span resultCountSpan = new Span();
    private final Span locationStatusSpan = new Span("Location: Default / All Places");

    private TextField searchField;
    private ComboBox<String> categoryFilter;
    private ComboBox<String> radiusFilter;

    private Double currentUserLat = null;
    private Double currentUserLon = null;
    private double currentRadiusKm = 1000.0;
    private String currentCategory = "All";
    private String currentSearch = "";

    public NearbyView() {
        setWidthFull();
        setHeightFull();
        setSpacing(false);
        setPadding(false);
        addClassName("nearby-view");

        setupListPane();
        setupMapPane();

        add(listPane, mapContainer);
    }

    private void setupListPane() {
        listPane.setWidth("48%");
        listPane.setHeightFull();
        listPane.setPadding(false);
        listPane.addClassName("nearby-list");

        H1 heading = new H1("Explore Nearby Places");
        heading.addClassName("nearby-heading");
        Paragraph intro = new Paragraph("Discover temples, waterfalls, monuments, mountains, and heritage around your location.");
        intro.getStyle().set("margin", "0 0 16px 0").set("color", "#66766f");

        // Location Action Row
        HorizontalLayout locationRow = new HorizontalLayout();
        locationRow.setWidthFull();
        locationRow.setAlignItems(FlexComponent.Alignment.CENTER);
        locationRow.getStyle().set("margin-bottom", "14px").set("gap", "12px");

        Button detectLocationBtn = new Button("Detect My GPS Location", VaadinIcon.MAP_MARKER.create());
        detectLocationBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        detectLocationBtn.addClickListener(e -> requestBrowserGeolocation());

        locationStatusSpan.addClassName("distance-badge");
        locationRow.add(detectLocationBtn, locationStatusSpan);

        // Filter Controls
        HorizontalLayout filterRow = new HorizontalLayout();
        filterRow.setWidthFull();
        filterRow.setAlignItems(FlexComponent.Alignment.CENTER);
        filterRow.getStyle().set("gap", "10px").set("margin-bottom", "12px");

        searchField = new TextField();
        searchField.setPlaceholder("Search place or city...");
        searchField.setPrefixComponent(VaadinIcon.SEARCH.create());
        searchField.setClearButtonVisible(true);
        searchField.setValueChangeMode(ValueChangeMode.LAZY);
        searchField.addValueChangeListener(e -> {
            currentSearch = e.getValue() != null ? e.getValue().trim() : "";
            refreshPlaces();
        });
        searchField.setWidth("40%");

        categoryFilter = new ComboBox<>();
        categoryFilter.setItems(
                "All",
                "Monument",
                "Forts & Heritage",
                "Temples",
                "Waterfalls",
                "Lakes & Rivers",
                "Mountains",
                "Beaches",
                "Wildlife",
                "Adventure"
        );
        categoryFilter.setValue("All");
        categoryFilter.setPlaceholder("Category");
        categoryFilter.addValueChangeListener(e -> {
            currentCategory = e.getValue() != null ? e.getValue() : "All";
            refreshPlaces();
        });
        categoryFilter.setWidth("35%");

        radiusFilter = new ComboBox<>();
        radiusFilter.setItems("25 km", "50 km", "100 km", "500 km", "Any distance");
        radiusFilter.setValue("Any distance");
        radiusFilter.addValueChangeListener(e -> {
            String val = e.getValue();
            if (val == null || val.startsWith("Any")) {
                currentRadiusKm = 20000.0;
            } else {
                currentRadiusKm = Double.parseDouble(val.replace(" km", "").trim());
            }
            refreshPlaces();
        });
        radiusFilter.setWidth("25%");

        filterRow.add(searchField, categoryFilter, radiusFilter);

        // Result Count Banner
        resultCountSpan.getStyle().set("font-size", "13px")
                .set("font-weight", "600")
                .set("color", "#4b6357")
                .set("margin-bottom", "10px");

        cardsContainer.setWidthFull();
        cardsContainer.setPadding(false);
        cardsContainer.setSpacing(true);

        listPane.add(heading, intro, locationRow, filterRow, resultCountSpan, cardsContainer);
    }

    private void setupMapPane() {
        mapContainer.setId("travelsphere-map");
        mapContainer.setWidth("52%");
        mapContainer.setHeightFull();
        mapContainer.addClassName("nearby-map");
    }

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        Map<String, List<String>> params = event.getLocation().getQueryParameters().getParameters();

        if (params.containsKey("lat") && params.containsKey("lon")) {
            try {
                currentUserLat = Double.parseDouble(params.get("lat").get(0));
                currentUserLon = Double.parseDouble(params.get("lon").get(0));
                locationStatusSpan.setText(String.format("📍 GPS: %.3f, %.3f", currentUserLat, currentUserLon));
            } catch (Exception ignored) {}
        }

        if (params.containsKey("category")) {
            String cat = params.get("category").get(0);
            categoryFilter.setValue(cat);
            currentCategory = cat;
        }

        if (params.containsKey("q")) {
            String q = params.get("q").get(0);
            searchField.setValue(q);
            currentSearch = q;
        }

        refreshPlaces();
    }

    private void requestBrowserGeolocation() {
        Notification.show("Requesting device GPS coordinates...", 3000, Notification.Position.TOP_CENTER);

        String js = """
            if (navigator.geolocation) {
                navigator.geolocation.getCurrentPosition(
                    function(position) {
                        var lat = position.coords.latitude;
                        var lon = position.coords.longitude;
                        var newUrl = window.location.pathname + '?lat=' + lat + '&lon=' + lon;
                        window.location.href = newUrl;
                    },
                    function(error) {
                        var msg = 'Location error: ' + error.message;
                        if (error.code === 1) {
                            msg = 'Location permission was denied. You can search by city name manually.';
                        }
                        alert(msg);
                    },
                    { enableHighAccuracy: true, timeout: 10000, maximumAge: 60000 }
                );
            } else {
                alert('Geolocation is not supported by your browser.');
            }
        """;
        UI.getCurrent().getPage().executeJs(js);
    }

    private void refreshPlaces() {
        List<Place> places = PlaceCatalog.findNearby(
                currentUserLat,
                currentUserLon,
                currentRadiusKm,
                currentCategory,
                currentSearch
        );

        cardsContainer.removeAll();
        resultCountSpan.setText(String.format("Showing %d tourist destinations", places.size()));

        if (places.isEmpty()) {
            Div empty = new Div();
            empty.getStyle().set("padding", "32px")
                    .set("text-align", "center")
                    .set("color", "#66766f");
            empty.add(new H3("No destinations found"));
            empty.add(new Paragraph("Try increasing the search radius or changing the category filter."));
            cardsContainer.add(empty);
        } else {
            for (Place place : places) {
                cardsContainer.add(createPlaceCard(place));
            }
        }

        updateLeafletMap(places);
    }

    private HorizontalLayout createPlaceCard(Place place) {
        HorizontalLayout card = new HorizontalLayout();
        card.addClassName("nearby-card");
        card.setWidthFull();

        Image img = new Image(place.image(), place.name());
        img.addClassName("nearby-card-image");

        VerticalLayout details = new VerticalLayout();
        details.setPadding(false);
        details.setSpacing(false);

        HorizontalLayout topTags = new HorizontalLayout();
        topTags.setAlignItems(FlexComponent.Alignment.CENTER);
        topTags.getStyle().set("gap", "8px").set("margin-bottom", "4px");

        Span catBadge = new Span(place.category());
        catBadge.addClassName("category-badge-tag");
        topTags.add(catBadge);

        if (place.distanceKm() != null) {
            Span distBadge = new Span("📍 " + place.distanceKm() + " km away");
            distBadge.addClassName("distance-badge");
            topTags.add(distBadge);
        }

        H3 title = new H3(place.name());
        title.getStyle().set("margin", "2px 0").set("cursor", "pointer");

        Paragraph loc = new Paragraph(place.location());
        loc.getStyle().set("color", "#66766f").set("font-size", "13px").set("margin", "0 0 6px 0");

        Paragraph desc = new Paragraph(place.description());
        desc.getStyle().set("font-size", "13px").set("color", "#4a5851").set("margin", "0 0 8px 0");

        HorizontalLayout footer = new HorizontalLayout();
        footer.setAlignItems(FlexComponent.Alignment.CENTER);
        footer.getStyle().set("gap", "12px");

        Span rating = new Span("★ " + (place.rating() != null ? place.rating() : "4.8"));
        rating.getStyle().set("color", "#8a641f").set("font-weight", "700").set("font-size", "14px");

        Button viewOnMapBtn = new Button("View on Map", VaadinIcon.EYE.create());
        viewOnMapBtn.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);
        viewOnMapBtn.addClickListener(e -> focusMapOnPlace(place));

        Anchor directionsLink = new Anchor(
                String.format("https://www.google.com/maps/dir/?api=1&destination=%f,%f", place.latitude(), place.longitude()),
                "Directions ↗"
        );
        directionsLink.setTarget("_blank");
        directionsLink.getStyle().set("font-size", "13px")
                .set("font-weight", "600")
                .set("color", "var(--travelsphere-green)")
                .set("text-decoration", "none");

        footer.add(rating, viewOnMapBtn, directionsLink);

        details.add(topTags, title, loc, desc, footer);
        card.add(img, details);

        card.addClickListener(e -> focusMapOnPlace(place));
        return card;
    }

    private void focusMapOnPlace(Place place) {
        String js = String.format("""
            if (window.travelsphereMap) {
                window.travelsphereMap.flyTo([%f, %f], 14, { duration: 1.2 });
                if (window.travelsphereMarkers && window.travelsphereMarkers['%s']) {
                    window.travelsphereMarkers['%s'].openPopup();
                }
            }
        """, place.latitude(), place.longitude(), place.id(), place.id());
        UI.getCurrent().getPage().executeJs(js);
    }

    private void updateLeafletMap(List<Place> places) {
        StringBuilder placesJsArray = new StringBuilder("[");
        for (int i = 0; i < places.size(); i++) {
            Place p = places.get(i);
            if (i > 0) placesJsArray.append(",");
            placesJsArray.append(String.format(
                    "{\"id\":\"%s\",\"name\":\"%s\",\"category\":\"%s\",\"lat\":%f,\"lon\":%f,\"image\":\"%s\",\"location\":\"%s\",\"rating\":%s,\"dist\":%s}",
                    p.id(),
                    escapeJs(p.name()),
                    escapeJs(p.category()),
                    p.latitude(),
                    p.longitude(),
                    p.image(),
                    escapeJs(p.location()),
                    p.rating() != null ? p.rating() : "4.8",
                    p.distanceKm() != null ? p.distanceKm() : "null"
            ));
        }
        placesJsArray.append("]");

        String userLatStr = currentUserLat != null ? currentUserLat.toString() : "null";
        String userLonStr = currentUserLon != null ? currentUserLon.toString() : "null";

        String initScript = String.format("""
            (function() {
                function renderMap() {
                    var container = document.getElementById('travelsphere-map');
                    if (!container) return;
                    
                    if (window.travelsphereMap) {
                        try {
                            window.travelsphereMap.remove();
                        } catch(e) {}
                    }
                    
                    var userLat = %s;
                    var userLon = %s;
                    var places = %s;
                    
                    var defaultCenter = [22.5, 79.5]; // Center of India
                    var defaultZoom = 5;
                    
                    if (userLat !== null && userLon !== null) {
                        defaultCenter = [userLat, userLon];
                        defaultZoom = 9;
                    } else if (places.length > 0) {
                        defaultCenter = [places[0].lat, places[0].lon];
                        defaultZoom = 7;
                    }
                    
                    var map = L.map('travelsphere-map').setView(defaultCenter, defaultZoom);
                    window.travelsphereMap = map;
                    window.travelsphereMarkers = {};
                    
                    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
                        maxZoom: 19,
                        attribution: '© OpenStreetMap contributors | TravelSphere'
                    }).addTo(map);
                    
                    // User Location Marker
                    if (userLat !== null && userLon !== null) {
                        var userIcon = L.divIcon({
                            className: 'user-pin-icon',
                            html: '<div style="width:20px;height:20px;border-radius:50%%;background:#1e88e5;border:3px solid white;box-shadow:0 0 12px rgba(30,136,229,0.8);"></div>',
                            iconSize: [20, 20],
                            iconAnchor: [10, 10]
                        });
                        L.marker([userLat, userLon], { icon: userIcon })
                            .addTo(map)
                            .bindPopup('<b>📍 Your Current Location</b>')
                            .openPopup();
                    }
                    
                    // Places Markers
                    places.forEach(function(place) {
                        var marker = L.marker([place.lat, place.lon]).addTo(map);
                        window.travelsphereMarkers[place.id] = marker;
                        
                        var distText = place.dist !== null ? ('<div style="color:#2e7d32;font-weight:700;font-size:12px;margin:3px 0;">📍 ' + place.dist + ' km away</div>') : '';
                        var popupHtml = '<div class="map-popup-card">' +
                            '<img class="map-popup-img" src="' + place.image + '" alt="' + place.name + '"/>' +
                            '<div class="map-popup-cat">' + place.category + '</div>' +
                            '<div class="map-popup-title">' + place.name + '</div>' +
                            '<div style="font-size:12px;color:#66766f;">' + place.location + '</div>' +
                            distText +
                            '<div style="font-size:13px;color:#8a641f;font-weight:700;margin:4px 0;">★ ' + place.rating + '</div>' +
                            '<a class="map-popup-btn" href="https://www.google.com/maps/dir/?api=1&destination=' + place.lat + ',' + place.lon + '" target="_blank">Directions ↗</a>' +
                            '</div>';
                        marker.bindPopup(popupHtml);
                    });
                    
                    // Fit bounds if multiple places
                    if (places.length > 1 && userLat === null) {
                        var group = new L.featureGroup(Object.values(window.travelsphereMarkers));
                        map.fitBounds(group.getBounds().pad(0.15));
                    }
                }
                
                if (typeof L === 'undefined') {
                    var script = document.createElement('script');
                    script.src = 'https://unpkg.com/leaflet@1.9.4/dist/leaflet.js';
                    script.onload = renderMap;
                    document.head.appendChild(script);
                } else {
                    setTimeout(renderMap, 100);
                }
            })();
        """, userLatStr, userLonStr, placesJsArray.toString());

        UI.getCurrent().getPage().executeJs(initScript);
    }

    private String escapeJs(String input) {
        if (input == null) return "";
        return input.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("'", "\\'")
                .replace("\n", " ")
                .replace("\r", " ");
    }
}
