package com.travelsphere.ui;

import com.travelsphere.auth.AuthService;
import com.travelsphere.auth.dto.AuthResponse;
import com.travelsphere.auth.dto.LoginRequest;
import com.travelsphere.auth.dto.RegisterRequest;
import com.travelsphere.config.SpringContextBridge;
import com.travelsphere.user.dto.UserDto;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.PasswordField;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Layout;
import com.vaadin.flow.router.RouterLink;
import com.vaadin.flow.server.VaadinSession;

@Layout
public class MainLayout extends AppLayout {

    private final HorizontalLayout userActionArea = new HorizontalLayout();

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
                navLink("Nearby Places", NearbyView.class),
                navLink("My Trips", TripsView.class)
        );

        userActionArea.setAlignItems(FlexComponent.Alignment.CENTER);
        userActionArea.getStyle().set("gap", "10px");
        refreshUserArea();

        Div spacer = new Div();
        header.expand(spacer);
        header.add(brand, spacer, nav, userActionArea);
        addToNavbar(header);
    }

    private void refreshUserArea() {
        userActionArea.removeAll();
        UserDto currentUser = (UserDto) VaadinSession.getCurrent().getAttribute("currentUser");

        if (currentUser != null) {
            // Logged in UI
            Span userBadge = new Span("👤 " + currentUser.getFirstName() + " " + currentUser.getLastName());
            userBadge.getStyle().set("font-weight", "600")
                    .set("color", "#172520")
                    .set("background", "#e8f2ec")
                    .set("padding", "6px 14px")
                    .set("border-radius", "20px")
                    .set("font-size", "13px");

            Button logoutBtn = new Button("Log out", VaadinIcon.SIGN_OUT.create(), e -> {
                VaadinSession.getCurrent().setAttribute("currentUser", null);
                VaadinSession.getCurrent().setAttribute("authToken", null);
                Notification.show("Logged out successfully.", 2500, Notification.Position.TOP_CENTER);
                refreshUserArea();
            });
            logoutBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);

            userActionArea.add(userBadge, logoutBtn);
        } else {
            // Guest UI: Log in and Join buttons
            Button login = new Button("Log in");
            login.addThemeVariants(ButtonVariant.LUMO_TERTIARY);
            login.addClickListener(e -> openLoginDialog());

            Button join = new Button("Join TravelSphere");
            join.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
            join.addClassName("join-button");
            join.addClickListener(e -> openJoinDialog());

            userActionArea.add(login, join);
        }
    }

    private void openLoginDialog() {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle("Log in to TravelSphere");
        dialog.setWidth("420px");

        VerticalLayout layout = new VerticalLayout();
        layout.setPadding(false);
        layout.setSpacing(true);

        Paragraph subtitle = new Paragraph("Access your saved favourites, custom itineraries, and reviews.");
        subtitle.getStyle().set("color", "#66766f").set("font-size", "14px").set("margin", "0 0 10px 0");

        TextField emailField = new TextField("Email Address");
        emailField.setPlaceholder("e.g. tourist@travelsphere.com");
        emailField.setValue("tourist@travelsphere.com"); // friendly default
        emailField.setWidthFull();

        PasswordField passwordField = new PasswordField("Password");
        passwordField.setPlaceholder("Enter your password");
        passwordField.setValue("Tourist@123456"); // friendly default
        passwordField.setWidthFull();

        Span errorNotice = new Span();
        errorNotice.getStyle().set("color", "#d32f2f").set("font-size", "13px").set("display", "none");

        Paragraph hint = new Paragraph("Demo Credentials: tourist@travelsphere.com / Tourist@123456");
        hint.getStyle().set("font-size", "12px").set("color", "#52796f").set("background", "#f0f7f4")
                .set("padding", "6px 10px").set("border-radius", "6px").set("margin-top", "8px");

        layout.add(subtitle, emailField, passwordField, errorNotice, hint);
        dialog.add(layout);

        Button loginSubmit = new Button("Log In", VaadinIcon.SIGN_IN.create(), e -> {
            String email = emailField.getValue();
            String pass = passwordField.getValue();

            if (email == null || email.trim().isEmpty() || pass == null || pass.trim().isEmpty()) {
                errorNotice.setText("Please enter both email and password.");
                errorNotice.getStyle().set("display", "block");
                return;
            }

            AuthService authService = SpringContextBridge.getBean(AuthService.class);
            if (authService != null) {
                try {
                    AuthResponse res = authService.login(new LoginRequest(email.trim(), pass.trim()));
                    VaadinSession.getCurrent().setAttribute("currentUser", res.getUser());
                    VaadinSession.getCurrent().setAttribute("authToken", res.getAccessToken());

                    Notification notif = Notification.show("Welcome back, " + res.getUser().getFirstName() + "!", 3000, Notification.Position.TOP_CENTER);
                    notif.addThemeVariants(NotificationVariant.LUMO_SUCCESS);

                    dialog.close();
                    refreshUserArea();
                } catch (Exception ex) {
                    errorNotice.setText(ex.getMessage() != null ? ex.getMessage() : "Invalid email or password.");
                    errorNotice.getStyle().set("display", "block");
                }
            }
        });
        loginSubmit.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        Button cancel = new Button("Cancel", e -> dialog.close());
        dialog.getFooter().add(cancel, loginSubmit);

        dialog.open();
    }

    private void openJoinDialog() {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle("Join TravelSphere");
        dialog.setWidth("440px");

        VerticalLayout layout = new VerticalLayout();
        layout.setPadding(false);
        layout.setSpacing(true);

        Paragraph subtitle = new Paragraph("Create your account to discover tourist destinations and plan trips.");
        subtitle.getStyle().set("color", "#66766f").set("font-size", "14px").set("margin", "0 0 10px 0");

        HorizontalLayout namesRow = new HorizontalLayout();
        namesRow.setWidthFull();
        TextField firstField = new TextField("First Name");
        firstField.setPlaceholder("e.g. Aarav");
        firstField.setWidth("50%");

        TextField lastField = new TextField("Last Name");
        lastField.setPlaceholder("e.g. Sharma");
        lastField.setWidth("50%");
        namesRow.add(firstField, lastField);

        TextField emailField = new TextField("Email Address");
        emailField.setPlaceholder("e.g. explorer@travelsphere.com");
        emailField.setWidthFull();

        PasswordField passwordField = new PasswordField("Create Password");
        passwordField.setPlaceholder("At least 6 characters");
        passwordField.setWidthFull();

        Span errorNotice = new Span();
        errorNotice.getStyle().set("color", "#d32f2f").set("font-size", "13px").set("display", "none");

        layout.add(subtitle, namesRow, emailField, passwordField, errorNotice);
        dialog.add(layout);

        Button joinSubmit = new Button("Create Account", VaadinIcon.USER_CHECK.create(), e -> {
            String first = firstField.getValue();
            String last = lastField.getValue();
            String email = emailField.getValue();
            String pass = passwordField.getValue();

            if (first == null || first.trim().isEmpty() || last == null || last.trim().isEmpty()
                    || email == null || email.trim().isEmpty() || pass == null || pass.trim().isEmpty()) {
                errorNotice.setText("Please fill out all fields.");
                errorNotice.getStyle().set("display", "block");
                return;
            }

            AuthService authService = SpringContextBridge.getBean(AuthService.class);
            if (authService != null) {
                try {
                    AuthResponse res = authService.register(new RegisterRequest(first.trim(), last.trim(), email.trim(), pass.trim()));
                    VaadinSession.getCurrent().setAttribute("currentUser", res.getUser());
                    VaadinSession.getCurrent().setAttribute("authToken", res.getAccessToken());

                    Notification notif = Notification.show("🎉 Account created! Welcome to TravelSphere, " + res.getUser().getFirstName() + "!", 3500, Notification.Position.TOP_CENTER);
                    notif.addThemeVariants(NotificationVariant.LUMO_SUCCESS);

                    dialog.close();
                    refreshUserArea();
                } catch (Exception ex) {
                    errorNotice.setText(ex.getMessage() != null ? ex.getMessage() : "Registration failed.");
                    errorNotice.getStyle().set("display", "block");
                }
            }
        });
        joinSubmit.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        Button cancel = new Button("Cancel", e -> dialog.close());
        dialog.getFooter().add(cancel, joinSubmit);

        dialog.open();
    }

    private RouterLink navLink(String text, Class<? extends com.vaadin.flow.component.Component> view) {
        RouterLink link = new RouterLink(text, view);
        link.addClassName("nav-link");
        return link;
    }
}
