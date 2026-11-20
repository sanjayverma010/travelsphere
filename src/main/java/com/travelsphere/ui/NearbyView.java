package com.travelsphere.ui;

import com.travelsphere.places.PlaceCatalog;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "nearby", layout = MainLayout.class)
@PageTitle("Nearby places | TravelSphere")
public class NearbyView extends HorizontalLayout {
    public NearbyView() {
        setWidthFull();
        setHeightFull();
        addClassName("nearby-view");

        VerticalLayout list = new VerticalLayout();
        list.setWidth("44%");
        list.setPadding(false);
        list.addClassName("nearby-list");
        H1 heading = new H1("Places near you");
        heading.addClassName("nearby-heading");
        Paragraph intro = new Paragraph("Explore remarkable destinations around any location.");
        list.add(heading, intro);
        PlaceCatalog.featured().forEach(place -> {
            HorizontalLayout card = new HorizontalLayout();
            card.addClassName("nearby-card");
            Image image = new Image(place.image(), place.name());
            image.setWidth("150px");
            image.setHeight("110px");
            image.addClassName("nearby-card-image");
            VerticalLayout details = new VerticalLayout();
            details.setPadding(false);
            details.setSpacing(false);
            details.add(new Span(place.category()), new H3(place.name()), new Paragraph(place.location()));
            card.add(image, details);
            list.add(card);
        });

        Div map = new Div();
        map.setId("travelsphere-map");
        map.setWidthFull();
        map.addClassName("nearby-map");
        add(list, map);
    }
}
