package com.travelsphere.ui.components;

import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.theme.lumo.LumoUtility;

/**
 * Displays a star rating (0–5) using filled/empty star icons.
 */
public class StarRating extends Div {

    private static final int MAX_STARS = 5;

    public StarRating(double rating) {
        addClassNames(LumoUtility.Display.FLEX, LumoUtility.AlignItems.CENTER, LumoUtility.Gap.XSMALL);
        renderStars(rating);

        Span ratingText = new Span(String.format("%.1f", rating));
        ratingText.addClassNames(LumoUtility.FontSize.SMALL, LumoUtility.TextColor.SECONDARY);
        ratingText.getStyle().set("margin-left", "4px");
        add(ratingText);
    }

    private void renderStars(double rating) {
        for (int i = 1; i <= MAX_STARS; i++) {
            Icon star;
            if (i <= Math.floor(rating)) {
                star = VaadinIcon.STAR.create();
                star.getStyle().set("color", "#F59E0B"); // amber
            } else if (i - 0.5 <= rating) {
                star = VaadinIcon.STAR_HALF_LEFT.create();
                star.getStyle().set("color", "#F59E0B");
            } else {
                star = VaadinIcon.STAR_O.create();
                star.getStyle().set("color", "#D1D5DB");
            }
            star.setSize("14px");
            add(star);
        }
    }
}
