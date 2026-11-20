package com.travelsphere.ui;

import com.travelsphere.ui.security.SecurityService;
import com.travelsphere.ui.views.HomeView;
import com.travelsphere.ui.views.NearbyPlacesView;
import com.travelsphere.ui.views.MapView;
import com.travelsphere.ui.views.SearchResultsView;
import com.travelsphere.ui.views.user.FavouritesView;
import com.travelsphere.ui.views.trips.MyTripsView;
import com.travelsphere.ui.views.auth.LoginView;
import com.travelsphere.ui.views.user.ProfileView;
import com.travelsphere.ui.views.admin.AdminDashboardView;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.contextmenu.ContextMenu;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.sidenav.SideNav;
import com.vaadin.flow.component.sidenav.SideNavItem;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.flow.server.PWA;
import com.vaadin.flow.theme.lumo.LumoUtility;
import org.springframework.beans.factory.annotation.Autowired;

@PWA(name = "TravelSphere", shortName = "TravelSphere",
        description = "Tourism Discovery Platform",
        iconPath = "icons/travelsphere-icon.svg")
public class MainLayout extends AppLayout {

    private final SecurityService securityService;

    @Autowired
    public MainLayout(SecurityService securityService) {
        this.securityService = securityService;
        setPrimarySection(Section.DRAWER);
        addDrawerContent();
        addHeaderContent();
    }

    private void addHeaderContent() {
        DrawerToggle toggle = new DrawerToggle();
        toggle.setAriaLabel("Menu toggle");

        H1 appName = new H1("TravelSphere");
        appName.addClassNames(LumoUtility.FontSize.LARGE, LumoUtility.Margin.NONE);

        HorizontalLayout header = new HorizontalLayout(toggle, appName);
        header.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
        header.setWidthFull();
        header.addClassNames(LumoUtility.Padding.Vertical.NONE, LumoUtility.Padding.Horizontal.MEDIUM);
        header.expand(appName);

        // User menu on right side of header
        HorizontalLayout userArea = buildUserArea();
        header.add(userArea);

        addToNavbar(header);
    }

    private HorizontalLayout buildUserArea() {
        HorizontalLayout userArea = new HorizontalLayout();
        userArea.setAlignItems(FlexComponent.Alignment.CENTER);
        userArea.setSpacing(true);

        boolean loggedIn = securityService.isAuthenticated();

        if (loggedIn) {
            String username = securityService.getAuthenticatedUserName();
            Avatar avatar = new Avatar(username);
            avatar.getStyle().set("cursor", "pointer");

            Span nameSpan = new Span(username);
            nameSpan.addClassNames(LumoUtility.Display.HIDDEN, LumoUtility.Display.Breakpoint.Medium.INLINE);

            Button logoutBtn = new Button("Logout", VaadinIcon.SIGN_OUT.create());
            logoutBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);
            logoutBtn.addClickListener(e -> securityService.logout());

            userArea.add(avatar, nameSpan, logoutBtn);
        } else {
            Anchor loginLink = new Anchor("/login", "Login");
            loginLink.addClassNames(LumoUtility.FontWeight.SEMIBOLD);

            Button registerBtn = new Button("Register");
            registerBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_SMALL);
            registerBtn.addClickListener(e -> getUI().ifPresent(ui -> ui.navigate("register")));

            userArea.add(loginLink, registerBtn);
        }

        return userArea;
    }

    private void addDrawerContent() {
        // Logo area
        Div logoSection = new Div();
        logoSection.addClassNames(
                LumoUtility.Display.FLEX,
                LumoUtility.AlignItems.CENTER,
                LumoUtility.Gap.MEDIUM,
                LumoUtility.Padding.MEDIUM,
                LumoUtility.Background.BASE
        );

        Icon globeIcon = VaadinIcon.GLOBE.create();
        globeIcon.getStyle().set("color", "var(--lumo-primary-color)");
        globeIcon.setSize("32px");

        Span brandName = new Span("TravelSphere");
        brandName.addClassNames(LumoUtility.FontSize.XLARGE, LumoUtility.FontWeight.BOLD);
        brandName.getStyle().set("color", "var(--lumo-primary-color)");

        logoSection.add(globeIcon, brandName);

        SideNav nav = createNavigation();
        addToDrawer(logoSection, nav);
    }

    private SideNav createNavigation() {
        SideNav nav = new SideNav();
        nav.setWidthFull();

        SideNavItem discoverItem = new SideNavItem("Discover", HomeView.class, VaadinIcon.SEARCH.create());
        SideNavItem nearbyItem = new SideNavItem("Nearby Places", NearbyPlacesView.class, VaadinIcon.MAP_MARKER.create());
        SideNavItem mapItem = new SideNavItem("Map", MapView.class, VaadinIcon.MAP.create());
        SideNavItem searchItem = new SideNavItem("Search", SearchResultsView.class, VaadinIcon.SEARCH_PLUS.create());

        nav.addItem(discoverItem, nearbyItem, mapItem, searchItem);

        if (securityService.isAuthenticated()) {
            SideNavItem tripsItem = new SideNavItem("My Trips", MyTripsView.class, VaadinIcon.ROAD.create());
            SideNavItem favsItem = new SideNavItem("Favourites", FavouritesView.class, VaadinIcon.HEART.create());
            SideNavItem profileItem = new SideNavItem("Profile", ProfileView.class, VaadinIcon.USER.create());
            nav.addItem(tripsItem, favsItem, profileItem);

            if (securityService.isAdmin()) {
                SideNavItem adminItem = new SideNavItem("Admin Dashboard", AdminDashboardView.class, VaadinIcon.DASHBOARD.create());
                nav.addItem(adminItem);
            }
        }

        return nav;
    }
}
