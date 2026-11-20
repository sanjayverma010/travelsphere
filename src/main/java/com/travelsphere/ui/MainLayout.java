package com.travelsphere.ui;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.Layout;
import com.vaadin.flow.router.RouterLink;

@Layout
public class MainLayout extends AppLayout {
    public MainLayout() {
        addClassName("main-layout");

        HorizontalLayout header = new HorizontalLayout();
        header.setWidthFull();
        header.setAlignItems(FlexComponent.Alignment.CENTER);
        header.addClassName("topbar");

        RouterLink brand = new RouterLink("", HomeView.class);
        brand.addClassName("brand");
        Span mark = new Span("T");
        mark.addClassName("brand-mark");
        Span name = new Span("TravelSphere");
        name.addClassName("brand-name");
        brand.add(mark, name);

        HorizontalLayout nav = new HorizontalLayout();
        nav.addClassName("nav-links");
        nav.setAlignItems(FlexComponent.Alignment.CENTER);
        nav.add(
                navLink("Discover", HomeView.class),
                navLink("Nearby", NearbyView.class),
                navLink("Trips", HomeView.class)
        );

        Button login = new Button("Log in");
        login.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
        Button join = new Button("Join TravelSphere");
        join.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        join.addClassName("join-button");

        Div spacer = new Div();
        header.expand(spacer);
        header.add(brand, spacer, nav, login, join);
        addToNavbar(header);
    }

    private RouterLink navLink(String text, Class<? extends com.vaadin.flow.component.Component> view) {
        RouterLink link = new RouterLink(text, view);
        link.addClassName("nav-link");
        return link;
    }
}
