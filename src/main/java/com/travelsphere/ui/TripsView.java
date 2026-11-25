package com.travelsphere.ui;

import com.travelsphere.config.SpringContextBridge;
import com.travelsphere.places.Place;
import com.travelsphere.places.PlaceCatalog;
import com.travelsphere.trips.TripService;
import com.travelsphere.trips.dto.CreateTripRequest;
import com.travelsphere.trips.dto.TripDto;
import com.travelsphere.trips.dto.TripStopDto;
import com.travelsphere.user.dto.UserDto;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.combobox.MultiSelectComboBox;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;

import java.util.ArrayList;
import java.util.List;

@Route(value = "trips", layout = MainLayout.class)
@PageTitle("My Trips & Itineraries | TravelSphere")
public class TripsView extends VerticalLayout {

    private final VerticalLayout tripsContainer = new VerticalLayout();
    private final Span emptyNotice = new Span();

    public TripsView() {
        setPadding(true);
        setSpacing(true);
        setWidthFull();
        getStyle().set("max-width", "1100px").set("margin", "0 auto").set("padding", "32px 16px");

        H1 heading = new H1("My Travel Itineraries");
        heading.getStyle().set("margin-bottom", "4px").set("font-size", "28px");

        Paragraph intro = new Paragraph("Plan customized multi-stop tourist journeys, calculate route distances, and organize your stops.");
        intro.getStyle().set("color", "#66766f").set("margin-bottom", "20px");

        Button createTripBtn = new Button("Create New Itinerary", VaadinIcon.PLUS.create());
        createTripBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);
        createTripBtn.addClickListener(e -> openCreateTripDialog());

        HorizontalLayout headerRow = new HorizontalLayout(
                new VerticalLayout(heading, intro),
                createTripBtn
        );
        headerRow.setWidthFull();
        headerRow.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);
        headerRow.setAlignItems(FlexComponent.Alignment.CENTER);

        tripsContainer.setWidthFull();
        tripsContainer.setPadding(false);
        tripsContainer.setSpacing(true);

        add(headerRow, tripsContainer);

        loadTrips();
    }

    private void loadTrips() {
        tripsContainer.removeAll();
        TripService tripService = SpringContextBridge.getBean(TripService.class);
        if (tripService == null) {
            tripsContainer.add(new Paragraph("Trip service unavailable."));
            return;
        }

        String email = "tourist@travelsphere.com";
        UserDto currentUser = (UserDto) VaadinSession.getCurrent().getAttribute("currentUser");
        if (currentUser != null && currentUser.getEmail() != null) {
            email = currentUser.getEmail();
        }

        List<TripDto> trips = tripService.getUserTrips(email);
        if (trips == null || trips.isEmpty()) {
            Div emptyBox = new Div();
            emptyBox.getStyle().set("text-align", "center")
                    .set("padding", "48px 24px")
                    .set("background", "#f4f7f5")
                    .set("border-radius", "16px")
                    .set("width", "100%");
            emptyBox.add(new H3("No itineraries created yet"));
            emptyBox.add(new Paragraph("Click 'Create New Itinerary' above to craft your first travel adventure!"));
            tripsContainer.add(emptyBox);
        } else {
            for (TripDto trip : trips) {
                tripsContainer.add(createTripCard(trip));
            }
        }
    }

    private Div createTripCard(TripDto trip) {
        Div card = new Div();
        card.getStyle().set("background", "#ffffff")
                .set("border", "1px solid #e1e7e4")
                .set("border-radius", "16px")
                .set("padding", "24px")
                .set("width", "100%")
                .set("box-shadow", "0 4px 14px rgba(0,0,0,0.04)")
                .set("margin-bottom", "18px");

        HorizontalLayout top = new HorizontalLayout();
        top.setWidthFull();
        top.setJustifyContentMode(FlexComponent.JustifyContentMode.BETWEEN);
        top.setAlignItems(FlexComponent.Alignment.START);

        VerticalLayout titleBox = new VerticalLayout();
        titleBox.setPadding(false);
        titleBox.setSpacing(false);

        H3 name = new H3(trip.getName());
        name.getStyle().set("margin", "0 0 4px 0").set("color", "#172520");

        Paragraph desc = new Paragraph(trip.getDescription() != null ? trip.getDescription() : "Custom curated itinerary.");
        desc.getStyle().set("margin", "0 0 10px 0").set("color", "#66766f").set("font-size", "14px");

        HorizontalLayout metaRow = new HorizontalLayout();
        metaRow.setAlignItems(FlexComponent.Alignment.CENTER);
        metaRow.getStyle().set("gap", "12px");

        if (trip.getTotalDistanceKm() > 0) {
            Span dist = new Span("🛣️ " + String.format("%.1f", trip.getTotalDistanceKm()) + " km");
            dist.getStyle().set("font-weight", "600").set("font-size", "13px").set("color", "#317457");
            metaRow.add(dist);
        }

        if (trip.getEstimatedDurationMinutes() > 0) {
            int hrs = trip.getEstimatedDurationMinutes() / 60;
            int mins = trip.getEstimatedDurationMinutes() % 60;
            Span dur = new Span("⏱️ " + (hrs > 0 ? hrs + "h " : "") + mins + "m");
            dur.getStyle().set("font-weight", "600").set("font-size", "13px").set("color", "#55665f");
            metaRow.add(dur);
        }

        Span stopsCount = new Span("📍 " + (trip.getStops() != null ? trip.getStops().size() : 0) + " Tourist Stops");
        stopsCount.getStyle().set("font-size", "13px").set("color", "#55665f");
        metaRow.add(stopsCount);

        titleBox.add(name, desc, metaRow);

        Button deleteBtn = new Button(VaadinIcon.TRASH.create(), e -> {
            TripService ts = SpringContextBridge.getBean(TripService.class);
            if (ts != null) {
                ts.deleteTrip(trip.getId(), "tourist@travelsphere.com");
                Notification.show("Trip deleted", 2000, Notification.Position.TOP_CENTER);
                loadTrips();
            }
        });
        deleteBtn.addThemeVariants(ButtonVariant.LUMO_ERROR, ButtonVariant.LUMO_TERTIARY, ButtonVariant.LUMO_SMALL);

        top.add(titleBox, deleteBtn);
        card.add(top);

        // Stops Timeline
        if (trip.getStops() != null && !trip.getStops().isEmpty()) {
            H4 timelineTitle = new H4("Itinerary Stops & Highlights");
            timelineTitle.getStyle().set("margin", "18px 0 10px 0").set("font-size", "15px").set("color", "#2d3f37");
            card.add(timelineTitle);

            VerticalLayout timeline = new VerticalLayout();
            timeline.setPadding(false);
            timeline.setSpacing(true);

            for (TripStopDto stop : trip.getStops()) {
                HorizontalLayout stopRow = new HorizontalLayout();
                stopRow.setWidthFull();
                stopRow.setAlignItems(FlexComponent.Alignment.CENTER);
                stopRow.getStyle().set("background", "#f9fbfa")
                        .set("padding", "10px 14px")
                        .set("border-radius", "10px")
                        .set("border-left", "4px solid #317457");

                Span stopNum = new Span(String.valueOf(stop.getStopOrder()));
                stopNum.getStyle().set("font-weight", "bold")
                        .set("background", "#e3ede7")
                        .set("color", "#317457")
                        .set("border-radius", "50%")
                        .set("width", "26px")
                        .set("height", "26px")
                        .set("display", "inline-flex")
                        .set("align-items", "center")
                        .set("justify-content", "center")
                        .set("font-size", "13px");

                VerticalLayout stopDetails = new VerticalLayout();
                stopDetails.setPadding(false);
                stopDetails.setSpacing(false);

                String pName = stop.getPlace() != null ? stop.getPlace().name() : "Destination";
                String pLoc = stop.getPlace() != null ? stop.getPlace().location() : "";
                String pCat = stop.getPlace() != null ? stop.getPlace().category() : "";

                Span stopTitle = new Span(pName + " (" + pCat + ")");
                stopTitle.getStyle().set("font-weight", "600").set("color", "#172520").set("font-size", "14px");

                Span stopSub = new Span(pLoc);
                stopSub.getStyle().set("color", "#74857e").set("font-size", "12px");

                stopDetails.add(stopTitle, stopSub);
                stopRow.add(stopNum, stopDetails);

                if (stop.getPlace() != null) {
                    Anchor dir = new Anchor(
                            String.format("https://www.google.com/maps/dir/?api=1&destination=%f,%f",
                                    stop.getPlace().latitude(), stop.getPlace().longitude()),
                            "Directions ↗"
                    );
                    dir.setTarget("_blank");
                    dir.getStyle().set("font-size", "12px").set("color", "#317457").set("font-weight", "600");
                    stopRow.add(dir);
                }

                timeline.add(stopRow);
            }
            card.add(timeline);
        }

        return card;
    }

    private void openCreateTripDialog() {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle("Plan a New Travel Itinerary");
        dialog.setWidth("540px");

        VerticalLayout layout = new VerticalLayout();
        layout.setPadding(false);
        layout.setSpacing(true);

        TextField nameField = new TextField("Trip Name");
        nameField.setPlaceholder("e.g. Golden Triangle Explorer or Malwa Heritage Trail");
        nameField.setWidthFull();

        TextArea descField = new TextArea("Description");
        descField.setPlaceholder("Notes, travel companions, highlights...");
        descField.setWidthFull();

        MultiSelectComboBox<Place> placesCombo = new MultiSelectComboBox<>("Select Tourist Destinations");
        placesCombo.setItemLabelGenerator(p -> p.name() + " (" + p.category() + ", " + p.location() + ")");
        placesCombo.setItems(PlaceCatalog.all());
        placesCombo.setWidthFull();
        placesCombo.setPlaceholder("Choose 2 or more stops...");

        layout.add(nameField, descField, placesCombo);
        dialog.add(layout);

        Button saveBtn = new Button("Save Itinerary", e -> {
            String nameVal = nameField.getValue();
            if (nameVal == null || nameVal.trim().isEmpty()) {
                Notification.show("Please enter a trip name", 2500, Notification.Position.TOP_CENTER);
                return;
            }

            List<String> selectedIds = new ArrayList<>();
            for (Place p : placesCombo.getSelectedItems()) {
                selectedIds.add(p.id());
            }

            if (selectedIds.size() < 1) {
                Notification.show("Please select at least 1 destination stop", 2500, Notification.Position.TOP_CENTER);
                return;
            }

            TripService ts = SpringContextBridge.getBean(TripService.class);
            if (ts != null) {
                String email = "tourist@travelsphere.com";
                UserDto currentUser = (UserDto) VaadinSession.getCurrent().getAttribute("currentUser");
                if (currentUser != null && currentUser.getEmail() != null) {
                    email = currentUser.getEmail();
                }

                ts.createTrip(email, new CreateTripRequest(
                        nameVal.trim(),
                        descField.getValue() != null ? descField.getValue().trim() : "",
                        "2026-12-01",
                        "2026-12-10",
                        selectedIds
                ));

                Notification.show("🎉 Itinerary created successfully!", 3000, Notification.Position.TOP_CENTER);
                dialog.close();
                loadTrips();
            }
        });
        saveBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        Button cancelBtn = new Button("Cancel", e -> dialog.close());
        dialog.getFooter().add(cancelBtn, saveBtn);

        dialog.open();
    }
}
