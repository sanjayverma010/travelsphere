package com.travelsphere.ui;

import com.travelsphere.places.Place;
import com.travelsphere.places.PlaceCatalog;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;

@Route(value = "", layout = MainLayout.class)
@PageTitle("TravelSphere | Discover your next journey")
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
        Paragraph intro = new Paragraph("Discover remarkable places, hidden gems, and unforgettable experiences around every corner.");
        intro.addClassName("hero-intro");

        HorizontalLayout searchRow = new HorizontalLayout();
        searchRow.addClassName("search-row");
        TextField search = new TextField();
        search.setPlaceholder("Search a city, landmark or experience");
        search.setPrefixComponent(VaadinIcon.SEARCH.create());
        search.setWidth("520px");
        search.addClassName("hero-search");
        Button explore = new Button("Explore", VaadinIcon.ARROW_RIGHT.create());
        explore.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        explore.addClassName("explore-button");
        searchRow.add(search, explore);

        HorizontalLayout location = new HorizontalLayout();
        location.addClassName("location-row");
        location.setAlignItems(Alignment.CENTER);
        location.add(VaadinIcon.LOCATION_ARROW.create(), new Span("Use my current location"));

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
                {"mountain", "Mountains"},
                {"temple", "Temples"},
                {"beach", "Beaches"},
                {"history", "Heritage"},
                {"waterfall", "Waterfalls"},
                {"park", "Nature"}
        };
        for (String[] item : items) {
            Div card = new Div();
            card.addClassName("category-card");
            card.add(new Span(categoryIcon(item[0])), new Span(item[1]));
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
        RouterLink viewAll = new RouterLink("View all", NearbyView.class);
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
        Paragraph rating = new Paragraph("★ " + place.rating());
        rating.addClassName("place-rating");
        body.add(category, name, location, rating);
        card.add(image, body);
        return card;
    }
}
