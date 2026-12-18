package com.travelsphere.ui;

import com.travelsphere.config.SpringContextBridge;
import com.travelsphere.favourites.FavouriteService;
import com.travelsphere.places.CloudPlaceService;
import com.travelsphere.places.Place;
import com.travelsphere.places.PlaceCatalog;
import com.travelsphere.user.dto.UserDto;
import com.vaadin.flow.component.ClientCallable;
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
import com.vaadin.flow.server.VaadinSession;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Route(value = "nearby", layout = MainLayout.class)
@PageTitle("Nearby Tourist Places | TravelSphere")
public class NearbyView extends HorizontalLayout implements BeforeEnterObserver {

    private final VerticalLayout listPane = new VerticalLayout();
    private final Div mapContainer = new Div();
    private final VerticalLayout cardsContainer = new VerticalLayout();
    private final Span resultCountSpan = new Span();
    private final Span locationStatusSpan = new Span("📍 Location: Detecting...");

    private TextField searchField;
    private ComboBox<String> citySelector;
    private ComboBox<String> categoryFilter;
    private ComboBox<String> radiusFilter;
    private Button hiddenGemsToggleBtn;

    private Double currentUserLat = null;
    private Double currentUserLon = null;
    private String currentAreaName = "Auto Detected";
    private double currentRadiusKm = 50.0;
    private String currentCategory = "All";
    private String currentSearch = "";
    private boolean onlyHiddenGems = false;

    // Predefined popular cities with their precise GPS coordinates
    private static final Map<String, double[]> CITY_COORDINATES = new HashMap<>();
    static {
        CITY_COORDINATES.put("Delhi NCR", new double[]{28.6139, 77.2090});
        CITY_COORDINATES.put("Mumbai, Maharashtra", new double[]{18.9220, 72.8347});
        CITY_COORDINATES.put("Bengaluru, Karnataka", new double[]{12.9716, 77.5946});
        CITY_COORDINATES.put("Pune, Maharashtra", new double[]{18.5204, 73.8567});
        CITY_COORDINATES.put("Jaipur, Rajasthan", new double[]{26.9124, 75.7873});
        CITY_COORDINATES.put("Agra, Uttar Pradesh", new double[]{27.1767, 78.0081});
        CITY_COORDINATES.put("Indore, Madhya Pradesh", new double[]{22.7196, 75.8577});
        CITY_COORDINATES.put("Bhopal, Madhya Pradesh", new double[]{23.2599, 77.4126});
        CITY_COORDINATES.put("Hyderabad, Telangana", new double[]{17.3850, 78.4867});
        CITY_COORDINATES.put("Kolkata, West Bengal", new double[]{22.5726, 88.3639});
        CITY_COORDINATES.put("Chennai, Tamil Nadu", new double[]{13.0827, 80.2707});
        CITY_COORDINATES.put("Goa", new double[]{15.4989, 73.8278});
        CITY_COORDINATES.put("Kochi / Alleppey, Kerala", new double[]{9.9312, 76.2673});
        CITY_COORDINATES.put("Varanasi, Uttar Pradesh", new double[]{25.3176, 82.9739});
        CITY_COORDINATES.put("Lucknow, Uttar Pradesh", new double[]{26.8467, 80.9462});
        CITY_COORDINATES.put("Ahmedabad, Gujarat", new double[]{23.0225, 72.5714});
        CITY_COORDINATES.put("Amritsar, Punjab", new double[]{31.6340, 74.8723});
        CITY_COORDINATES.put("Shimla, Himachal", new double[]{31.1048, 77.1734});
        CITY_COORDINATES.put("Manali, Himachal", new double[]{32.2396, 77.1887});
        CITY_COORDINATES.put("Udaipur, Rajasthan", new double[]{24.5854, 73.7125});
        CITY_COORDINATES.put("Rishikesh, Uttarakhand", new double[]{30.0869, 78.2676});
        CITY_COORDINATES.put("Srinagar, Kashmir", new double[]{34.0837, 74.7973});
        CITY_COORDINATES.put("Leh, Ladakh", new double[]{34.1526, 77.5771});
    }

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
        Paragraph intro = new Paragraph("Showing tourist destinations near your current location, sorted by distance.");
        intro.getStyle().set("margin", "0 0 14px 0").set("color", "#66766f");

        // Location & City Selector Row
        HorizontalLayout locationRow = new HorizontalLayout();
        locationRow.setWidthFull();
        locationRow.setAlignItems(FlexComponent.Alignment.CENTER);
        locationRow.getStyle().set("gap", "10px").set("margin-bottom", "10px");

        Button gpsButton = new Button("Use My Live GPS", VaadinIcon.CROSSHAIRS.create());
        gpsButton.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        gpsButton.addClickListener(e -> triggerClientLocationDetection());

        citySelector = new ComboBox<>();
        citySelector.setPlaceholder("Or Choose City / Region...");
        citySelector.setItems(
                "Delhi NCR",
                "Mumbai, Maharashtra",
                "Bengaluru, Karnataka",
                "Pune, Maharashtra",
                "Jaipur, Rajasthan",
                "Agra, Uttar Pradesh",
                "Indore, Madhya Pradesh",
                "Bhopal, Madhya Pradesh",
                "Hyderabad, Telangana",
                "Kolkata, West Bengal",
                "Chennai, Tamil Nadu",
                "Goa",
                "Kochi / Alleppey, Kerala",
                "Varanasi, Uttar Pradesh",
                "Lucknow, Uttar Pradesh",
                "Ahmedabad, Gujarat",
                "Amritsar, Punjab",
                "Shimla, Himachal",
                "Manali, Himachal",
                "Udaipur, Rajasthan",
                "Rishikesh, Uttarakhand",
                "Srinagar, Kashmir",
                "Leh, Ladakh"
        );
        citySelector.setWidth("60%");
        citySelector.addValueChangeListener(e -> {
            String selected = e.getValue();
            if (selected != null && CITY_COORDINATES.containsKey(selected)) {
                double[] coords = CITY_COORDINATES.get(selected);
                setUserCoordinates(coords[0], coords[1], selected);
                Notification.show("Updated location to " + selected, 2500, Notification.Position.TOP_CENTER);
            }
        });

        locationRow.add(gpsButton, citySelector);

        // Quick City Selector Pills Bar
        HorizontalLayout quickCitiesBar = new HorizontalLayout();
        quickCitiesBar.setWidthFull();
        quickCitiesBar.getStyle().set("gap", "6px").set("flex-wrap", "wrap").set("margin-bottom", "8px");

        String[] popularPills = {"Delhi NCR", "Jaipur", "Agra", "Mumbai", "Pune", "Bengaluru", "Goa", "Rishikesh", "Manali", "Udaipur", "Varanasi", "Kolkata", "Hyderabad"};
        for (String cityName : popularPills) {
            Button pill = new Button("📍 " + cityName);
            pill.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);
            pill.getStyle()
                    .set("background", "#eef5f1")
                    .set("color", "#244d3d")
                    .set("font-size", "12px")
                    .set("font-weight", "500")
                    .set("border-radius", "16px")
                    .set("padding", "3px 10px")
                    .set("cursor", "pointer")
                    .set("border", "1px solid #d4e5dc");
            pill.addClickListener(e -> {
                for (Map.Entry<String, double[]> entry : CITY_COORDINATES.entrySet()) {
                    if (entry.getKey().toLowerCase().contains(cityName.toLowerCase())) {
                        citySelector.setValue(entry.getKey());
                        setUserCoordinates(entry.getValue()[0], entry.getValue()[1], entry.getKey());
                        Notification.show("📍 Showing destinations around " + entry.getKey(), 2000, Notification.Position.TOP_CENTER);
                        break;
                    }
                }
            });
            quickCitiesBar.add(pill);
        }

        // Status Badge Row
        HorizontalLayout statusRow = new HorizontalLayout();
        statusRow.setAlignItems(FlexComponent.Alignment.CENTER);
        statusRow.getStyle().set("margin-bottom", "10px");
        locationStatusSpan.addClassName("distance-badge");
        locationStatusSpan.getStyle().set("font-size", "13px").set("padding", "5px 12px").set("background", "#edf2f7");
        statusRow.add(locationStatusSpan);

        // Dedicated Offbeat & Hidden Gems Filter Bar
        HorizontalLayout featureTogglesRow = new HorizontalLayout();
        featureTogglesRow.setWidthFull();
        featureTogglesRow.setAlignItems(FlexComponent.Alignment.CENTER);
        featureTogglesRow.getStyle().set("gap", "10px").set("margin-bottom", "12px");

        hiddenGemsToggleBtn = new Button("✨ Show Offbeat & Hidden Gems Only", VaadinIcon.DIAMOND.create());
        hiddenGemsToggleBtn.addClickListener(e -> {
            onlyHiddenGems = !onlyHiddenGems;
            updateHiddenGemsBtnStyle();
            refreshPlaces();
        });
        updateHiddenGemsBtnStyle();

        Button allPlacesBtn = new Button("View All Nearby", VaadinIcon.GLOBE.create(), e -> {
            onlyHiddenGems = false;
            currentCategory = "All";
            categoryFilter.setValue("All");
            updateHiddenGemsBtnStyle();
            refreshPlaces();
        });
        allPlacesBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);

        featureTogglesRow.add(hiddenGemsToggleBtn, allPlacesBtn);

        // Filter Controls Row
        HorizontalLayout filterRow = new HorizontalLayout();
        filterRow.setWidthFull();
        filterRow.setAlignItems(FlexComponent.Alignment.CENTER);
        filterRow.getStyle().set("gap", "10px").set("margin-bottom", "12px");

        searchField = new TextField();
        searchField.setPlaceholder("Search place or monument...");
        searchField.setPrefixComponent(VaadinIcon.SEARCH.create());
        searchField.setClearButtonVisible(true);
        searchField.setValueChangeMode(ValueChangeMode.LAZY);
        searchField.addValueChangeListener(e -> {
            currentSearch = e.getValue() != null ? e.getValue().trim() : "";
            refreshPlaces();
        });
        searchField.setWidth("38%");

        categoryFilter = new ComboBox<>();
        categoryFilter.setItems(
                "All",
                "✨ Hidden Gems & Offbeat",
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
        categoryFilter.addValueChangeListener(e -> {
            String val = e.getValue() != null ? e.getValue() : "All";
            if (val.contains("Hidden")) {
                onlyHiddenGems = true;
                currentCategory = "All";
            } else {
                onlyHiddenGems = false;
                currentCategory = val;
            }
            updateHiddenGemsBtnStyle();
            refreshPlaces();
        });
        categoryFilter.setWidth("35%");

        radiusFilter = new ComboBox<>();
        radiusFilter.setItems(
                "Within 10 km (Local Spots & Gems)",
                "Within 25 km (City & Suburbs)",
                "Within 50 km (Short Day Trip)",
                "Within 100 km (Regional)",
                "Within 250 km",
                "Any distance"
        );
        radiusFilter.setValue("Within 50 km (Short Day Trip)");
        currentRadiusKm = 50.0;
        radiusFilter.addValueChangeListener(e -> {
            String val = e.getValue();
            if (val == null || val.startsWith("Any")) {
                currentRadiusKm = 20000.0;
            } else if (val.contains("10 km")) {
                currentRadiusKm = 10.0;
            } else if (val.contains("25 km")) {
                currentRadiusKm = 25.0;
            } else if (val.contains("50 km")) {
                currentRadiusKm = 50.0;
            } else if (val.contains("100 km")) {
                currentRadiusKm = 100.0;
            } else if (val.contains("250 km")) {
                currentRadiusKm = 250.0;
            }
            refreshPlaces();
        });
        radiusFilter.setWidth("27%");

        filterRow.add(searchField, categoryFilter, radiusFilter);

        // Result Count Banner
        resultCountSpan.getStyle().set("font-size", "13px")
                .set("font-weight", "600")
                .set("color", "#4b6357")
                .set("margin-bottom", "10px");

        cardsContainer.setWidthFull();
        cardsContainer.setPadding(false);
        cardsContainer.setSpacing(true);

        listPane.add(heading, intro, locationRow, quickCitiesBar, statusRow, featureTogglesRow, filterRow, resultCountSpan, cardsContainer);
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

        if (params.containsKey("lat") && params.containsKey("lon")) {
            try {
                double lat = Double.parseDouble(params.get("lat").get(0));
                double lon = Double.parseDouble(params.get("lon").get(0));
                CloudPlaceService cloudService = SpringContextBridge.getBean(CloudPlaceService.class);
                String resolvedName = cloudService != null ? cloudService.reverseGeocode(lat, lon) : "Detected GPS";
                setUserCoordinates(lat, lon, resolvedName);
                return;
            } catch (Exception ignored) {}
        }

        if (currentUserLat == null) {
            currentAreaName = "Detecting your live location...";
            locationStatusSpan.setText("📍 Detecting your live location (GPS / Cloud IP)...");
            refreshPlaces();
            triggerClientLocationDetection();
        } else {
            refreshPlaces();
        }
    }

    private void updateHiddenGemsBtnStyle() {
        if (hiddenGemsToggleBtn == null) return;
        if (onlyHiddenGems) {
            hiddenGemsToggleBtn.removeThemeVariants(ButtonVariant.LUMO_TERTIARY);
            hiddenGemsToggleBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
            hiddenGemsToggleBtn.setText("💎 Showing Hidden Gems Only (Click to show all)");
            hiddenGemsToggleBtn.getStyle().set("background", "#2d6a4f").set("color", "#ffffff").set("font-weight", "600");
        } else {
            hiddenGemsToggleBtn.removeThemeVariants(ButtonVariant.LUMO_PRIMARY);
            hiddenGemsToggleBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
            hiddenGemsToggleBtn.setText("✨ Show Offbeat & Hidden Gems Only");
            hiddenGemsToggleBtn.getStyle().set("background", "#e8f5e9").set("color", "#1b5e20").set("font-weight", "600");
        }
    }

    /**
     * Seamless client-side JavaScript geolocation bridge with cached-location & server-side IP fallback.
     * Uses this component's DOM element directly so $server callbacks are 100% reliable.
     */
    private void triggerClientLocationDetection() {
        locationStatusSpan.setText("📍 Requesting GPS location from browser...");

        String js = """
            var elem = this;
            var radiusKm = $0 || 50;
            function saveCachedLocation(lat, lon, city) {
                try {
                    localStorage.setItem('travelsphere_last_location', JSON.stringify({
                        lat: lat, lon: lon, city: city, ts: Date.now()
                    }));
                } catch (e) {}
            }
            function tryCachedOrError(errMsg) {
                try {
                    var raw = localStorage.getItem('travelsphere_last_location');
                    if (raw) {
                        var parsed = JSON.parse(raw);
                        if (parsed && typeof parsed.lat === 'number' && typeof parsed.lon === 'number'
                            && (Date.now() - (parsed.ts || 0)) < 1800000) {
                            elem.$server.onClientLocationFound(parsed.lat, parsed.lon, (parsed.city || 'Cached Location') + ' (Cached)');
                            return;
                        }
                    }
                } catch (e) {}
                elem.$server.onClientLocationError(errMsg);
            }
            function fallbackToCloudIp(errMsg) {
                fetch('/api/v1/places/resolve-location?radius=' + encodeURIComponent(radiusKm))
                    .then(function(r) {
                        if (!r.ok) throw new Error('Server IP resolver unavailable');
                        return r.json();
                    })
                    .then(function(data) {
                        if (data && typeof data.latitude === 'number' && typeof data.longitude === 'number') {
                            var c = data.city || 'Detected Area';
                            saveCachedLocation(data.latitude, data.longitude, c);
                            elem.$server.onClientLocationFound(data.latitude, data.longitude, c);
                        } else {
                            throw new Error('Invalid location response');
                        }
                    })
                    .catch(function() {
                        fetch('https://get.geojs.io/v1/ip/geo.json')
                            .then(function(r) { return r.json(); })
                            .then(function(data) {
                                if (data && data.latitude && data.longitude) {
                                    var lat = parseFloat(data.latitude);
                                    var lon = parseFloat(data.longitude);
                                    var c = data.city ? (data.region ? data.city + ', ' + data.region : data.city) : 'Detected Area';
                                    saveCachedLocation(lat, lon, c);
                                    elem.$server.onClientLocationFound(lat, lon, c);
                                } else {
                                    tryCachedOrError(errMsg);
                                }
                            })
                            .catch(function() {
                                tryCachedOrError(errMsg);
                            });
                    });
            }
            function requestGps(highAccuracy, onFail) {
                navigator.geolocation.getCurrentPosition(
                    function(position) {
                        var lat = position.coords.latitude;
                        var lon = position.coords.longitude;
                        var acc = position.coords.accuracy ? Math.round(position.coords.accuracy) : 0;
                        var accTag = acc > 0 ? (' [GPS ±' + acc + 'm]') : ' [Live GPS]';
                        fetch('/api/v1/places/reverse-geocode?lat=' + encodeURIComponent(lat) + '&lon=' + encodeURIComponent(lon))
                            .then(function(res) { return res.json(); })
                            .then(function(data) {
                                var city = ((data && data.city) ? data.city : 'Live GPS Position') + accTag;
                                saveCachedLocation(lat, lon, city);
                                elem.$server.onClientLocationFound(lat, lon, city);
                            })
                            .catch(function() {
                                var city = 'Live GPS Position' + accTag;
                                saveCachedLocation(lat, lon, city);
                                elem.$server.onClientLocationFound(lat, lon, city);
                            });
                    },
                    onFail,
                    { enableHighAccuracy: highAccuracy, timeout: highAccuracy ? 15000 : 10000, maximumAge: 0 }
                );
            }
            if (navigator.geolocation) {
                requestGps(true, function(error) {
                    if (error && error.code === 1) {
                        // Permission denied -> go straight to IP fallback
                        fallbackToCloudIp('Permission denied');
                    } else {
                        // Timeout or position unavailable -> retry with Wi-Fi/network geolocation before IP fallback
                        console.warn('High-accuracy GPS failed, retrying network geolocation:', error.message);
                        requestGps(false, function(err2) {
                            fallbackToCloudIp((err2 && err2.message) || 'GPS unavailable');
                        });
                    }
                });
            } else {
                fallbackToCloudIp('Geolocation not supported by browser');
            }
        """;
        getElement().executeJs(js, currentRadiusKm);
    }

    @ClientCallable
    public void onClientLocationFound(double lat, double lon, String areaName) {
        setUserCoordinates(lat, lon, areaName);
        Notification notif = Notification.show("📍 Location detected: " + areaName, 3000, Notification.Position.TOP_CENTER);
        notif.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
    }

    @ClientCallable
    public void onClientLocationError(String errorMsg) {
        locationStatusSpan.setText("📍 Note: GPS unavailable (" + errorMsg + "). Quick-pick any city above!");
        Notification.show("Could not access live GPS. Please pick a city pill above or choose from the dropdown.", 4000, Notification.Position.TOP_CENTER);
    }

    public void setUserCoordinates(double lat, double lon, String areaName) {
        this.currentUserLat = lat;
        this.currentUserLon = lon;
        this.currentAreaName = areaName;
        this.locationStatusSpan.setText(String.format("📍 Active Location: %s (%.3f, %.3f)", areaName, lat, lon));
        refreshPlaces();
    }

    private void refreshPlaces() {
        CloudPlaceService cloudService = SpringContextBridge.getBean(CloudPlaceService.class);
        boolean hadCacheBefore = cloudService != null && currentUserLat != null && currentUserLon != null
                && cloudService.isRegionCached(currentUserLat, currentUserLon, currentRadiusKm);

        List<Place> places = (currentUserLat != null && currentUserLon != null)
                ? PlaceCatalog.findNearbyWithCloud(
                        currentUserLat,
                        currentUserLon,
                        currentRadiusKm,
                        currentCategory,
                        currentSearch,
                        cloudService)
                : PlaceCatalog.findNearby(
                        null,
                        null,
                        currentRadiusKm,
                        currentCategory,
                        currentSearch);

        if (onlyHiddenGems) {
            places = places.stream().filter(this::isScenicHiddenGem).toList();
        }

        long cloudCount = places.stream().filter(p -> p.id().startsWith("cloud-")).count();
        String cacheTag = cloudCount > 0 ? (hadCacheBefore ? " ⚡ Cloud Cached" : " ☁️ Cloud Deep Search") : "";

        cardsContainer.removeAll();
        if (onlyHiddenGems) {
            resultCountSpan.setText(String.format("💎 Showing %d Offbeat & Hidden Gems near %s%s", places.size(), currentAreaName, cacheTag));
        } else {
            resultCountSpan.setText(String.format("Showing %d tourist destinations near %s%s", places.size(), currentAreaName, cacheTag));
        }

        if (places.isEmpty()) {
            Div empty = new Div();
            empty.getStyle().set("padding", "32px")
                    .set("text-align", "center")
                    .set("color", "#66766f");
            empty.add(new H3("No " + (onlyHiddenGems ? "hidden gems" : "destinations") + " found within " + (int)currentRadiusKm + " km"));
            empty.add(new Paragraph("Try selecting 'Within 250 km' or 'Any distance', toggle all places, or click any city pill above."));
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
        topTags.getStyle().set("gap", "8px").set("margin-bottom", "4px").set("flex-wrap", "wrap");

        Span catBadge = new Span(place.category());
        catBadge.addClassName("category-badge-tag");
        topTags.add(catBadge);

        if (place.id() != null && place.id().startsWith("cloud-")) {
            Span cloudBadge = new Span("☁️ Cloud Discovered");
            cloudBadge.getStyle().set("background", "#e3f2fd")
                    .set("color", "#0d47a1")
                    .set("font-size", "11px")
                    .set("font-weight", "600")
                    .set("padding", "2px 8px")
                    .set("border-radius", "10px");
            topTags.add(cloudBadge);
        }

        if (isScenicHiddenGem(place)) {
            Span gemBadge = new Span("✨ Hidden Gem / Scenic Spot");
            gemBadge.getStyle().set("background", "#fff3cd")
                    .set("color", "#856404")
                    .set("font-size", "11px")
                    .set("font-weight", "600")
                    .set("padding", "2px 8px")
                    .set("border-radius", "10px");
            topTags.add(gemBadge);
        }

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

        Button favBtn = new Button("Save", VaadinIcon.HEART.create(), e -> {
            FavouriteService favService = SpringContextBridge.getBean(FavouriteService.class);
            if (favService != null) {
                UserDto currentUser = (UserDto) VaadinSession.getCurrent().getAttribute("currentUser");
                String email = currentUser != null ? currentUser.getEmail() : "tourist@travelsphere.com";
                favService.addFavourite(email, place.id());
                Notification.show("❤️ Saved " + place.name() + " to favourites!", 2500, Notification.Position.TOP_CENTER);
            }
        });
        favBtn.addThemeVariants(ButtonVariant.LUMO_SMALL, ButtonVariant.LUMO_TERTIARY);

        Anchor directionsLink = new Anchor(
                String.format("https://www.google.com/maps/dir/?api=1&destination=%f,%f", place.latitude(), place.longitude()),
                "Directions ↗"
        );
        directionsLink.setTarget("_blank");
        directionsLink.getStyle().set("font-size", "13px")
                .set("font-weight", "600")
                .set("color", "var(--travelsphere-green)")
                .set("text-decoration", "none");

        footer.add(rating, viewOnMapBtn, favBtn, directionsLink);

        details.add(topTags, title, loc, desc, footer);
        card.add(img, details);

        card.addClickListener(e -> focusMapOnPlace(place));
        return card;
    }

    private boolean isScenicHiddenGem(Place p) {
        String text = (p.name() + " " + p.category() + " " + p.description() + " " + p.location()).toLowerCase();
        return text.contains("hidden") || text.contains("secret") || text.contains("baoli")
                || text.contains("stepwell") || text.contains("waterfall") || text.contains("falls")
                || text.contains("caves") || text.contains("gorge") || text.contains("kund")
                || text.contains("valley") || text.contains("ridge") || text.contains("viewpoint")
                || text.contains("springs") || text.contains("sanctuary") || text.contains("lake")
                || text.contains("dam") || text.contains("ruins") || text.contains("cove")
                || text.contains("offbeat") || text.contains("secluded") || text.contains("peaceful")
                || text.contains("rock") || text.contains("trail") || text.contains("hill")
                || text.contains("monastery") || text.contains("pass") || text.contains("heritage");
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
        String areaNameEscaped = escapeJs(currentAreaName);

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
                    var areaName = '%s';
                    var places = %s;
                    
                    var defaultCenter = [22.5, 79.5];
                    var defaultZoom = 5;
                    
                    if (userLat !== null && userLon !== null) {
                        defaultCenter = [userLat, userLon];
                        defaultZoom = 11;
                    } else if (places.length > 0) {
                        defaultCenter = [places[0].lat, places[0].lon];
                        defaultZoom = 9;
                    }
                    
                    var map = L.map('travelsphere-map').setView(defaultCenter, defaultZoom);
                    window.travelsphereMap = map;
                    window.travelsphereMarkers = {};
                    
                    L.tileLayer('https://{s}.tile.openstreetmap.org/{z}/{x}/{y}.png', {
                        maxZoom: 19,
                        attribution: '© OpenStreetMap contributors | TravelSphere'
                    }).addTo(map);

                    // Allow clicking anywhere on OpenStreetMap to set exact location
                    var nearbyElem = document.querySelector('.nearby-view');
                    map.on('click', function(ev) {
                        if (!nearbyElem || !nearbyElem.$server) return;
                        var cLat = ev.latlng.lat;
                        var cLon = ev.latlng.lng;
                        fetch('/api/v1/places/reverse-geocode?lat=' + encodeURIComponent(cLat) + '&lon=' + encodeURIComponent(cLon))
                            .then(function(r) { return r.json(); })
                            .then(function(d) {
                                var label = ((d && d.city) ? d.city : 'Pinned Location') + ' [Map Pin]';
                                nearbyElem.$server.onClientLocationFound(cLat, cLon, label);
                            })
                            .catch(function() {
                                nearbyElem.$server.onClientLocationFound(cLat, cLon, 'Pinned Location [Map Pin]');
                            });
                    });
                    
                    // User Location Marker
                    if (userLat !== null && userLon !== null) {
                        var userIcon = L.divIcon({
                            className: 'user-pin-icon',
                            html: '<div style="width:24px;height:24px;border-radius:50%%;background:#1e88e5;border:3px solid white;box-shadow:0 0 15px rgba(30,136,229,0.9);display:flex;align-items:center;justify-content:center;color:white;font-size:12px;font-weight:bold;">📍</div>',
                            iconSize: [24, 24],
                            iconAnchor: [12, 12]
                        });
                        L.marker([userLat, userLon], { icon: userIcon })
                            .addTo(map)
                            .bindPopup('<b>📍 ' + areaName + '</b><br><span style="font-size:12px;color:#555;">Searching tourist attractions around here</span>')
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
                    
                    // Fit bounds to include user and nearby places
                    if (places.length > 0 && userLat !== null) {
                        var bounds = L.latLngBounds([ [userLat, userLon] ]);
                        places.slice(0, 8).forEach(function(p) {
                            bounds.extend([p.lat, p.lon]);
                        });
                        map.fitBounds(bounds.pad(0.2));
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
        """, userLatStr, userLonStr, areaNameEscaped, placesJsArray.toString());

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
