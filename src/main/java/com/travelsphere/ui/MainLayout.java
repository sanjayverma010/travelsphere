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
        dialog.setHeaderTitle("🔐 2-Step Verification: Log in");
        dialog.setWidth("450px");

        VerticalLayout layout = new VerticalLayout();
        layout.setPadding(false);
        layout.setSpacing(true);

        Div step1Container = new Div();
        step1Container.setWidthFull();

        Button googleLoginBtn = new Button("Continue with Google", VaadinIcon.GOOGLE_PLUS.create(), e -> {
            AuthService authService = SpringContextBridge.getBean(AuthService.class);
            if (authService != null) {
                UserDto googleUser = authService.loginOrRegisterGoogleUser("explorer.google@gmail.com", "Rahul", "Explorer");
                VaadinSession.getCurrent().setAttribute("currentUser", googleUser);
                VaadinSession.getCurrent().setAttribute("authToken", "google-oauth2-simulated-jwt-token");
                Notification notif = Notification.show("✅ Signed in via Google as " + googleUser.getFirstName() + " (" + googleUser.getEmail() + ")", 3500, Notification.Position.TOP_CENTER);
                notif.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
                dialog.close();
                refreshUserArea();
            }
        });
        googleLoginBtn.setWidthFull();
        googleLoginBtn.getStyle()
                .set("background", "#ffffff")
                .set("color", "#3c4043")
                .set("border", "1px solid #dadce0")
                .set("font-weight", "600")
                .set("box-shadow", "0 1px 3px rgba(0,0,0,0.08)")
                .set("margin-bottom", "14px");

        Div orDivider = new Div(new Span("or sign in with Email & 2-Step OTP"));
        orDivider.getStyle()
                .set("text-align", "center")
                .set("color", "#70757a")
                .set("font-size", "12px")
                .set("margin", "0 0 14px 0")
                .set("border-bottom", "1px solid #e0e0e0")
                .set("line-height", "0.1em");
        orDivider.getChildren().findFirst().ifPresent(s -> s.getStyle().set("background", "#ffffff").set("padding", "0 10px"));

        Paragraph step1Subtitle = new Paragraph("Step 1 of 2: Enter credentials to receive your 2-Step Verification OTP.");
        step1Subtitle.getStyle().set("color", "#66766f").set("font-size", "14px").set("margin", "0 0 10px 0");

        TextField emailField = new TextField("Email Address");
        emailField.setPlaceholder("e.g. tourist@travelsphere.com");
        emailField.setValue("tourist@travelsphere.com");
        emailField.setWidthFull();

        PasswordField passwordField = new PasswordField("Password");
        passwordField.setPlaceholder("Enter your password");
        passwordField.setValue("Tourist@123456");
        passwordField.setWidthFull();

        Paragraph hint = new Paragraph("Demo Credentials: tourist@travelsphere.com / Tourist@123456");
        hint.getStyle().set("font-size", "12px").set("color", "#52796f").set("background", "#f0f7f4")
                .set("padding", "6px 10px").set("border-radius", "6px").set("margin-top", "8px");

        step1Container.add(googleLoginBtn, orDivider, step1Subtitle, emailField, passwordField, hint);

        Div step2Container = new Div();
        step2Container.setWidthFull();
        step2Container.getStyle().set("display", "none");

        Paragraph step2Subtitle = new Paragraph("Step 2 of 2: Enter the 6-digit security code dispatched to your email / SMS.");
        step2Subtitle.getStyle().set("color", "#66766f").set("font-size", "14px").set("margin", "0 0 8px 0");

        Div codeBanner = new Div();
        codeBanner.getStyle().set("background", "#e8f2ec").set("color", "#172520").set("padding", "10px 14px")
                .set("border-radius", "8px").set("border-left", "4px solid #52796f").set("margin-bottom", "12px");

        TextField otpField = new TextField("6-Digit Verification Code (OTP)");
        otpField.setPlaceholder("e.g. 583921");
        otpField.setMaxLength(6);
        otpField.setWidthFull();

        Paragraph otpTimerHint = new Paragraph("⏰ Security code is valid for 5 minutes (max 5 verification attempts).");
        otpTimerHint.getStyle().set("font-size", "12px").set("color", "#718096").set("margin-top", "6px");

        step2Container.add(step2Subtitle, codeBanner, otpField, otpTimerHint);

        Span errorNotice = new Span();
        errorNotice.getStyle().set("color", "#d32f2f").set("font-size", "13px").set("display", "none");

        layout.add(step1Container, step2Container, errorNotice);
        dialog.add(layout);

        Button cancel = new Button("Cancel", e -> dialog.close());

        // Buttons for Step 1
        Button sendOtpBtn = new Button("Send 2FA Code", VaadinIcon.ENVELOPE_O.create());
        sendOtpBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        Button quickLoginBtn = new Button("Direct Login", e -> {
            String email = emailField.getValue();
            String pass = passwordField.getValue();
            AuthService authService = SpringContextBridge.getBean(AuthService.class);
            if (authService != null) {
                try {
                    AuthResponse res = authService.login(new LoginRequest(email.trim(), pass.trim()));
                    VaadinSession.getCurrent().setAttribute("currentUser", res.getUser());
                    VaadinSession.getCurrent().setAttribute("authToken", res.getAccessToken());
                    Notification.show("Welcome back, " + res.getUser().getFirstName() + "!", 3000, Notification.Position.TOP_CENTER)
                            .addThemeVariants(NotificationVariant.LUMO_SUCCESS);
                    dialog.close();
                    refreshUserArea();
                } catch (Exception ex) {
                    errorNotice.setText(ex.getMessage() != null ? ex.getMessage() : "Invalid credentials.");
                    errorNotice.getStyle().set("display", "block");
                }
            }
        });
        quickLoginBtn.addThemeVariants(ButtonVariant.LUMO_TERTIARY);

        // Buttons for Step 2
        Button verifyOtpBtn = new Button("Verify & Log In", VaadinIcon.KEY.create());
        verifyOtpBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        verifyOtpBtn.getStyle().set("display", "none");

        Button backToStep1Btn = new Button("Back", VaadinIcon.ARROW_LEFT.create(), e -> {
            step2Container.getStyle().set("display", "none");
            step1Container.getStyle().set("display", "block");
            sendOtpBtn.getStyle().set("display", "inline-flex");
            quickLoginBtn.getStyle().set("display", "inline-flex");
            verifyOtpBtn.getStyle().set("display", "none");
            errorNotice.getStyle().set("display", "none");
        });
        backToStep1Btn.getStyle().set("display", "none");

        sendOtpBtn.addClickListener(e -> {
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
                    String generatedOtp = authService.generateLoginOtp(email.trim(), pass.trim());
                    errorNotice.getStyle().set("display", "none");

                    // Show step 2
                    step1Container.getStyle().set("display", "none");
                    step2Container.getStyle().set("display", "block");
                    sendOtpBtn.getStyle().set("display", "none");
                    quickLoginBtn.getStyle().set("display", "none");
                    verifyOtpBtn.getStyle().set("display", "inline-flex");
                    backToStep1Btn.getStyle().set("display", "inline-flex");

                    codeBanner.getElement().setProperty("innerHTML", "<b>📩 2FA Code Sent!</b> Your code is: <span style='font-size:18px; font-weight:700; color:#2d6a4f; letter-spacing:2px;'>" + generatedOtp + "</span>");
                    otpField.setValue(generatedOtp);

                    Notification notif = Notification.show("📩 2FA Code dispatched to " + email + ": " + generatedOtp, 5000, Notification.Position.TOP_CENTER);
                    notif.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
                } catch (Exception ex) {
                    errorNotice.setText(ex.getMessage() != null ? ex.getMessage() : "Failed to verify credentials.");
                    errorNotice.getStyle().set("display", "block");
                }
            }
        });

        verifyOtpBtn.addClickListener(e -> {
            String email = emailField.getValue();
            String pass = passwordField.getValue();
            String otp = otpField.getValue();

            if (otp == null || otp.trim().isEmpty()) {
                errorNotice.setText("Please enter the 6-digit verification code.");
                errorNotice.getStyle().set("display", "block");
                return;
            }

            AuthService authService = SpringContextBridge.getBean(AuthService.class);
            if (authService != null) {
                try {
                    AuthResponse res = authService.loginWithOtp(email.trim(), pass.trim(), otp.trim());
                    VaadinSession.getCurrent().setAttribute("currentUser", res.getUser());
                    VaadinSession.getCurrent().setAttribute("authToken", res.getAccessToken());

                    Notification notif = Notification.show("✅ 2FA Verified! Welcome back, " + res.getUser().getFirstName() + "!", 3500, Notification.Position.TOP_CENTER);
                    notif.addThemeVariants(NotificationVariant.LUMO_SUCCESS);

                    dialog.close();
                    refreshUserArea();
                } catch (Exception ex) {
                    errorNotice.setText(ex.getMessage() != null ? ex.getMessage() : "Invalid or expired OTP code.");
                    errorNotice.getStyle().set("display", "block");
                }
            }
        });

        dialog.getFooter().add(cancel, backToStep1Btn, quickLoginBtn, sendOtpBtn, verifyOtpBtn);
        dialog.open();
    }

    private void openJoinDialog() {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle("🔐 2-Step Verification: Join TravelSphere");
        dialog.setWidth("460px");

        VerticalLayout layout = new VerticalLayout();
        layout.setPadding(false);
        layout.setSpacing(true);

        Div step1Container = new Div();
        step1Container.setWidthFull();

        Button googleJoinBtn = new Button("Sign up with Google (One-Click)", VaadinIcon.GOOGLE_PLUS.create(), e -> {
            AuthService authService = SpringContextBridge.getBean(AuthService.class);
            if (authService != null) {
                UserDto googleUser = authService.loginOrRegisterGoogleUser("explorer.google@gmail.com", "Rahul", "Explorer");
                VaadinSession.getCurrent().setAttribute("currentUser", googleUser);
                VaadinSession.getCurrent().setAttribute("authToken", "google-oauth2-simulated-jwt-token");
                Notification notif = Notification.show("🎉 Welcome to TravelSphere, " + googleUser.getFirstName() + "! (Signed up via Google)", 3500, Notification.Position.TOP_CENTER);
                notif.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
                dialog.close();
                refreshUserArea();
            }
        });
        googleJoinBtn.setWidthFull();
        googleJoinBtn.getStyle()
                .set("background", "#ffffff")
                .set("color", "#3c4043")
                .set("border", "1px solid #dadce0")
                .set("font-weight", "600")
                .set("box-shadow", "0 1px 3px rgba(0,0,0,0.08)")
                .set("margin-bottom", "14px");

        Div orJoinDivider = new Div(new Span("or register with Email & 2-Step OTP"));
        orJoinDivider.getStyle()
                .set("text-align", "center")
                .set("color", "#70757a")
                .set("font-size", "12px")
                .set("margin", "0 0 14px 0")
                .set("border-bottom", "1px solid #e0e0e0")
                .set("line-height", "0.1em");
        orJoinDivider.getChildren().findFirst().ifPresent(s -> s.getStyle().set("background", "#ffffff").set("padding", "0 10px"));

        Paragraph step1Subtitle = new Paragraph("Step 1 of 2: Enter your details. A 2-Step Verification Code will be sent to your email / phone.");
        step1Subtitle.getStyle().set("color", "#66766f").set("font-size", "14px").set("margin", "0 0 10px 0");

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

        TextField phoneField = new TextField("Mobile Number (for SMS OTP)");
        phoneField.setPlaceholder("e.g. +91 98765 43210");
        phoneField.setWidthFull();

        PasswordField passwordField = new PasswordField("Create Password");
        passwordField.setPlaceholder("At least 6 characters");
        passwordField.setWidthFull();

        step1Container.add(googleJoinBtn, orJoinDivider, step1Subtitle, namesRow, emailField, phoneField, passwordField);

        Div step2Container = new Div();
        step2Container.setWidthFull();
        step2Container.getStyle().set("display", "none");

        Paragraph step2Subtitle = new Paragraph("Step 2 of 2: Enter the 6-digit verification code to activate your account.");
        step2Subtitle.getStyle().set("color", "#66766f").set("font-size", "14px").set("margin", "0 0 8px 0");

        Div codeBanner = new Div();
        codeBanner.getStyle().set("background", "#e8f2ec").set("color", "#172520").set("padding", "10px 14px")
                .set("border-radius", "8px").set("border-left", "4px solid #52796f").set("margin-bottom", "12px");

        TextField otpField = new TextField("6-Digit Verification Code (OTP)");
        otpField.setPlaceholder("e.g. 748392");
        otpField.setMaxLength(6);
        otpField.setWidthFull();

        Paragraph otpTimerHint = new Paragraph("⏰ Security code is valid for 5 minutes. Verify to finish registration.");
        otpTimerHint.getStyle().set("font-size", "12px").set("color", "#718096").set("margin-top", "6px");

        step2Container.add(step2Subtitle, codeBanner, otpField, otpTimerHint);

        Span errorNotice = new Span();
        errorNotice.getStyle().set("color", "#d32f2f").set("font-size", "13px").set("display", "none");

        layout.add(step1Container, step2Container, errorNotice);
        dialog.add(layout);

        Button cancel = new Button("Cancel", e -> dialog.close());

        Button sendOtpBtn = new Button("Send 2FA Code", VaadinIcon.ENVELOPE_O.create());
        sendOtpBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        Button verifyOtpBtn = new Button("Verify & Create Account", VaadinIcon.USER_CHECK.create());
        verifyOtpBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        verifyOtpBtn.getStyle().set("display", "none");

        Button backToStep1Btn = new Button("Back", VaadinIcon.ARROW_LEFT.create(), e -> {
            step2Container.getStyle().set("display", "none");
            step1Container.getStyle().set("display", "block");
            sendOtpBtn.getStyle().set("display", "inline-flex");
            verifyOtpBtn.getStyle().set("display", "none");
            errorNotice.getStyle().set("display", "none");
        });
        backToStep1Btn.getStyle().set("display", "none");

        sendOtpBtn.addClickListener(e -> {
            String first = firstField.getValue();
            String last = lastField.getValue();
            String email = emailField.getValue();
            String pass = passwordField.getValue();

            if (first == null || first.trim().isEmpty() || last == null || last.trim().isEmpty()
                    || email == null || email.trim().isEmpty() || pass == null || pass.trim().isEmpty()) {
                errorNotice.setText("Please fill out all required fields.");
                errorNotice.getStyle().set("display", "block");
                return;
            }

            if (pass.trim().length() < 6) {
                errorNotice.setText("Password must be at least 6 characters.");
                errorNotice.getStyle().set("display", "block");
                return;
            }

            AuthService authService = SpringContextBridge.getBean(AuthService.class);
            if (authService != null) {
                try {
                    String generatedOtp = authService.generateRegisterOtp(email.trim());
                    errorNotice.getStyle().set("display", "none");

                    // Switch to Step 2
                    step1Container.getStyle().set("display", "none");
                    step2Container.getStyle().set("display", "block");
                    sendOtpBtn.getStyle().set("display", "none");
                    verifyOtpBtn.getStyle().set("display", "inline-flex");
                    backToStep1Btn.getStyle().set("display", "inline-flex");

                    codeBanner.getElement().setProperty("innerHTML", "<b>📩 2FA Verification Code Dispatched!</b> Code: <span style='font-size:18px; font-weight:700; color:#2d6a4f; letter-spacing:2px;'>" + generatedOtp + "</span>");
                    otpField.setValue(generatedOtp);

                    Notification notif = Notification.show("📩 2FA Code dispatched to " + email + ": " + generatedOtp, 5000, Notification.Position.TOP_CENTER);
                    notif.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
                } catch (Exception ex) {
                    errorNotice.setText(ex.getMessage() != null ? ex.getMessage() : "Registration failed.");
                    errorNotice.getStyle().set("display", "block");
                }
            }
        });

        verifyOtpBtn.addClickListener(e -> {
            String first = firstField.getValue();
            String last = lastField.getValue();
            String email = emailField.getValue();
            String pass = passwordField.getValue();
            String otp = otpField.getValue();

            if (otp == null || otp.trim().isEmpty()) {
                errorNotice.setText("Please enter the 6-digit verification code.");
                errorNotice.getStyle().set("display", "block");
                return;
            }

            AuthService authService = SpringContextBridge.getBean(AuthService.class);
            if (authService != null) {
                try {
                    RegisterRequest req = new RegisterRequest(first.trim(), last.trim(), email.trim(), pass.trim());
                    AuthResponse res = authService.registerWithOtp(req, otp.trim());
                    VaadinSession.getCurrent().setAttribute("currentUser", res.getUser());
                    VaadinSession.getCurrent().setAttribute("authToken", res.getAccessToken());

                    Notification notif = Notification.show("🎉 2FA Verified! Welcome to TravelSphere, " + res.getUser().getFirstName() + "!", 3500, Notification.Position.TOP_CENTER);
                    notif.addThemeVariants(NotificationVariant.LUMO_SUCCESS);

                    dialog.close();
                    refreshUserArea();
                } catch (Exception ex) {
                    errorNotice.setText(ex.getMessage() != null ? ex.getMessage() : "Invalid or expired OTP code.");
                    errorNotice.getStyle().set("display", "block");
                }
            }
        });

        dialog.getFooter().add(cancel, backToStep1Btn, sendOtpBtn, verifyOtpBtn);
        dialog.open();
    }

    private RouterLink navLink(String text, Class<? extends com.vaadin.flow.component.Component> view) {
        RouterLink link = new RouterLink(text, view);
        link.addClassName("nav-link");
        return link;
    }
}
