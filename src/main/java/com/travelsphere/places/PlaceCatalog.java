package com.travelsphere.places;

import java.util.List;

public final class PlaceCatalog {
    private PlaceCatalog() {}

    public static List<Place> featured() {
        return List.of(
            new Place("taj-mahal", "Taj Mahal", "Monument", "An enduring masterpiece of Mughal architecture on the banks of the Yamuna.", "Agra, Uttar Pradesh",
                "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85", 27.1751, 78.0421, 4.8),
            new Place("hawa-mahal", "Hawa Mahal", "Heritage", "A rose-colored palace of wind-facing windows in the heart of Jaipur.", "Jaipur, Rajasthan",
                "https://images.unsplash.com/photo-1599661046289-e31897846e41?auto=format&fit=crop&w=1200&q=85", 26.9239, 75.8267, 4.7),
            new Place("alleppey", "Alleppey Backwaters", "Nature", "Serene canals, palm-lined villages and calm waters in Kerala.", "Alappuzha, Kerala",
                "https://images.unsplash.com/photo-1602216056096-3b40cc0c9944?auto=format&fit=crop&w=1200&q=85", 9.4981, 76.3388, 4.9),
            new Place("leh", "Leh Valley", "Mountain", "High-altitude landscapes, monasteries and dramatic Himalayan roads.", "Leh, Ladakh",
                "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85", 34.1526, 77.5771, 4.8)
        );
    }
}
