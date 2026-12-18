package com.travelsphere.ui;

import com.travelsphere.places.Place;
import com.travelsphere.places.PlaceCatalog;
import com.vaadin.flow.component.Key;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Route(value = "", layout = MainLayout.class)
@PageTitle("TravelSphere | Discover Tourist Attractions Near You")
public class HomeView extends VerticalLayout {

    public HomeView() {
        setPadding(false);
        setSpacing(false);
        setWidthFull();
        addClassName("home-view");

        add(hero());
        add(categorySection());
        add(featuredSection());
    }

    private Section hero() {
        Section hero = new Section();
        hero.addClassName("hero");

        Div glow = new Div();
        glow.addClassName("hero-glow");
        hero.add(glow);

        Div content = new Div();
        content.addClassName("hero-content");
        H1 title = new H1();
        title.add(new Span("Find wonder "), new Span("near you"));
        title.addClassName("hero-title");
        Paragraph intro = new Paragraph("Discover temples, waterfalls, monuments, hill stations, and heritage sites around your current location.");
        intro.addClassName("hero-intro");

        HorizontalLayout searchRow = new HorizontalLayout();
        searchRow.addClassName("search-row");
        TextField search = new TextField();
        search.setPlaceholder("Search a city, monument, temple or destination...");
        search.setPrefixComponent(VaadinIcon.SEARCH.create());
        search.setWidth("520px");
        search.addClassName("hero-search");

        Button explore = new Button("Explore", VaadinIcon.ARROW_RIGHT.create());
        explore.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        explore.addClassName("explore-button");

        Runnable performSearch = () -> {
            String val = search.getValue();
            if (val != null && !val.trim().isEmpty()) {
                String encoded = URLEncoder.encode(val.trim(), StandardCharsets.UTF_8);
                UI.getCurrent().getPage().setLocation("/nearby?q=" + encoded);
            } else {
                UI.getCurrent().getPage().setLocation("/nearby");
            }
        };

        explore.addClickListener(e -> performSearch.run());
        search.addKeyDownListener(Key.ENTER, e -> performSearch.run());

        searchRow.add(search, explore);

        HorizontalLayout location = new HorizontalLayout();
        location.addClassName("location-row");
        location.setAlignItems(Alignment.CENTER);
        location.getStyle().set("cursor", "pointer").set("user-select", "none");

        Span locText = new Span("Use my current GPS location");
        locText.getStyle().set("text-decoration", "underline").set("font-weight", "600");
        location.add(VaadinIcon.LOCATION_ARROW.create(), locText);

        location.addClickListener(e -> {
            Notification.show("Requesting GPS coordinates to find destinations near you...", 3000, Notification.Position.TOP_CENTER);
            String js = """
                function fallbackIp() {
                    fetch('/api/v1/places/resolve-location?radius=50')
                        .then(function(r) { return r.ok ? r.json() : Promise.reject(); })
                        .then(function(data) {
                            if (data && typeof data.latitude === 'number' && typeof data.longitude === 'number') {
                                window.location.href = '/nearby?lat=' + data.latitude + '&lon=' + data.longitude;
                            } else {
                                window.location.href = '/nearby';
                            }
                        })
                        .catch(function() {
                            fetch('https://get.geojs.io/v1/ip/geo.json')
                                .then(function(r) { return r.json(); })
                                .then(function(data) {
                                    if (data && data.latitude && data.longitude) {
                                        window.location.href = '/nearby?lat=' + data.latitude + '&lon=' + data.longitude;
                                    } else {
                                        window.location.href = '/nearby';
                                    }
                                })
                                .catch(function() {
                                    window.location.href = '/nearby';
                                });
                        });
                }
                if (navigator.geolocation) {
                    navigator.geolocation.getCurrentPosition(
                        function(pos) {
                            window.location.href = '/nearby?lat=' + pos.coords.latitude + '&lon=' + pos.coords.longitude;
                        },
                        function(err) {
                            fallbackIp();
                        },
                        { enableHighAccuracy: true, timeout: 7000 }
                    );
                } else {
                    fallbackIp();
                }
            """;
            UI.getCurrent().getPage().executeJs(js);
        });

        content.add(title, intro, searchRow, location);
        hero.add(content);
        return hero;
    }

    private Section categorySection() {
        Section section = new Section();
        section.addClassName("category-section");
        H2 heading = new H2("Explore by interest");
        heading.addClassName("section-heading");

        HorizontalLayout categories = new HorizontalLayout();
        categories.addClassName("category-row");
        categories.setWidthFull();
        String[][] items = {
                {"mountain", "Mountains", "Mountains"},
                {"temple", "Temples", "Temples"},
                {"beach", "Beaches", "Beaches"},
                {"history", "Heritage", "Forts & Heritage"},
                {"waterfall", "Waterfalls", "Waterfalls"},
                {"park", "Lakes & Rivers", "Lakes & Rivers"}
        };
        for (String[] item : items) {
            Div card = new Div();
            card.addClassName("category-card");
            card.getStyle().set("cursor", "pointer");
            card.add(new Span(categoryIcon(item[0])), new Span(item[1]));

            final String catTarget = item[2];
            card.addClickListener(e -> {
                String encoded = URLEncoder.encode(catTarget, StandardCharsets.UTF_8);
                UI.getCurrent().getPage().setLocation("/nearby?category=" + encoded);
            });

            categories.add(card);
        }
        section.add(heading, categories);
        return section;
    }

    private Span categoryIcon(String category) {
        Span icon = new Span(switch (category) {
            case "mountain" -> "⌂";
            case "temple" -> "◈";
            case "beach" -> "≈";
            case "history" -> "♜";
            case "waterfall" -> "↧";
            default -> "❋";
        });
        icon.addClassName("category-icon");
        return icon;
    }

    private Section featuredSection() {
        Section section = new Section();
        section.addClassName("featured-section");
        HorizontalLayout titleRow = new HorizontalLayout();
        titleRow.setWidthFull();
        titleRow.setJustifyContentMode(JustifyContentMode.BETWEEN);
        titleRow.setAlignItems(Alignment.CENTER);
        H2 heading = new H2("Popular destinations");
        heading.addClassName("section-heading");
        RouterLink viewAll = new RouterLink("View all on map →", NearbyView.class);
        viewAll.addClassName("view-all");
        titleRow.add(heading, viewAll);

        HorizontalLayout cards = new HorizontalLayout();
        cards.addClassName("place-grid");
        cards.setWidthFull();
        for (Place place : PlaceCatalog.featured()) {
            cards.add(placeCard(place));
        }
        section.add(titleRow, cards);
        return section;
    }

    private Div placeCard(Place place) {
        Div card = new Div();
        card.addClassName("place-card");
        card.getStyle().set("cursor", "pointer");

        Image image = new Image(place.image(), place.name());
        image.addClassName("place-image");
        Div body = new Div();
        body.addClassName("place-body");
        Span category = new Span(place.category());
        category.addClassName("place-category");
        H3 name = new H3(place.name());
        name.addClassName("place-name");
        Paragraph location = new Paragraph(place.location());
        location.addClassName("place-location");
        Paragraph rating = new Paragraph("★ " + (place.rating() != null ? place.rating() : "4.8"));
        rating.addClassName("place-rating");
        body.add(category, name, location, rating);
        card.add(image, body);

        card.addClickListener(e -> {
            String encoded = URLEncoder.encode(place.name(), StandardCharsets.UTF_8);
            UI.getCurrent().getPage().setLocation("/nearby?q=" + encoded);
        });

        return card;
    }
}
