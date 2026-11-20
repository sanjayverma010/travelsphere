package com.travelsphere.places;

import java.util.List;

public final class PlaceCatalog {
    private PlaceCatalog() {}

    private static final List<Place> ALL_PLACES = List.of(
            // Monuments & Heritage
            new Place("taj-mahal", "Taj Mahal", "Monument",
                    "An enduring masterpiece of Mughal marble architecture on the banks of the Yamuna River.",
                    "Agra, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    27.1751, 78.0421, 4.9),

            new Place("hawa-mahal", "Hawa Mahal", "Forts & Heritage",
                    "The iconic five-story rose-colored Palace of Winds with 953 intricately carved jharokhas.",
                    "Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1599661046289-e31897846e41?auto=format&fit=crop&w=1200&q=85",
                    26.9239, 75.8267, 4.7),

            new Place("amer-fort", "Amer Fort", "Forts & Heritage",
                    "Opulent red sandstone and marble fort perched on Cheel ka Teela above Maota Lake.",
                    "Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1603228254119-e6aef3c99378?auto=format&fit=crop&w=1200&q=85",
                    26.9855, 75.8513, 4.8),

            new Place("red-fort", "Red Fort (Lal Qila)", "Monument",
                    "Historic fortified palace that served as the main residence of the Mughal emperors for nearly 200 years.",
                    "Old Delhi, Delhi",
                    "https://images.unsplash.com/photo-1585135497273-1a86b09fe70e?auto=format&fit=crop&w=1200&q=85",
                    28.6562, 77.2410, 4.6),

            new Place("qutub-minar", "Qutub Minar", "Monument",
                    "A 72.5-metre soaring victory tower of red sandstone, a UNESCO World Heritage Site.",
                    "New Delhi, Delhi",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    28.5244, 77.1855, 4.7),

            new Place("gateway-of-india", "Gateway of India", "Monument",
                    "Majestic 20th-century arch monument overlooking the Arabian Sea in Mumbai harbor.",
                    "Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1570168007204-dfb528c6958f?auto=format&fit=crop&w=1200&q=85",
                    18.9220, 72.8347, 4.6),

            // Temples & Religious Places
            new Place("golden-temple", "Harmandir Sahib (Golden Temple)", "Temples",
                    "The holiest gurdwara of Sikhism surrounded by the sacred Amrit Sarovar pool.",
                    "Amritsar, Punjab",
                    "https://images.unsplash.com/photo-1584551246679-0daf3d275d0f?auto=format&fit=crop&w=1200&q=85",
                    31.6200, 74.8765, 4.9),

            new Place("meenakshi-temple", "Meenakshi Amman Temple", "Temples",
                    "Ancient Dravidian architectural marvel with 14 towering gopurams covered in thousands of colorful sculptures.",
                    "Madurai, Tamil Nadu",
                    "https://images.unsplash.com/photo-1609766857041-ed402ea8069a?auto=format&fit=crop&w=1200&q=85",
                    9.9195, 78.1193, 4.8),

            new Place("kedarnath-temple", "Kedarnath Temple", "Temples",
                    "One of the twelve sacred Jyotirlingas nestled in the snow-capped Garhwal Himalayas near the Mandakini river.",
                    "Rudraprayag, Uttarakhand",
                    "https://images.unsplash.com/photo-1605649487212-47bdab064df8?auto=format&fit=crop&w=1200&q=85",
                    30.7352, 79.0669, 4.9),

            new Place("konark-sun-temple", "Konark Sun Temple", "Temples",
                    "13th-century CE Sun Temple shaped like a gigantic stone chariot with 24 elaborately carved wheels.",
                    "Konark, Odisha",
                    "https://images.unsplash.com/photo-1626785774573-4b799315345d?auto=format&fit=crop&w=1200&q=85",
                    19.8876, 86.0945, 4.7),

            // Waterfalls
            new Place("dudhsagar-falls", "Dudhsagar Falls", "Waterfalls",
                    "A spectacular four-tiered 'Sea of Milk' cascading down 310 metres through the Western Ghats jungle.",
                    "Sanguem, Goa",
                    "https://images.unsplash.com/photo-1544735716-392fe2489ffa?auto=format&fit=crop&w=1200&q=85",
                    15.3144, 74.3143, 4.8),

            new Place("jog-falls", "Jog Falls", "Waterfalls",
                    "Magnificent segmented plunge waterfall dropping 253 metres on the Sharavathi River.",
                    "Shimoga, Karnataka",
                    "https://images.unsplash.com/photo-1586348943529-beaae6c28db9?auto=format&fit=crop&w=1200&q=85",
                    14.2285, 74.8125, 4.6),

            new Place("athirappilly-falls", "Athirappilly Waterfalls", "Waterfalls",
                    "Known as the 'Niagara of South India', an 80-foot wide curtain of rushing white water surrounded by rainforest.",
                    "Thrissur, Kerala",
                    "https://images.unsplash.com/photo-1598971861713-54ad16a7e72e?auto=format&fit=crop&w=1200&q=85",
                    10.2851, 76.5698, 4.8),

            // Lakes & Rivers
            new Place("alleppey", "Alleppey Backwaters", "Lakes & Rivers",
                    "Serene labyrinth of palm-fringed canals, lagoons, and traditional luxury houseboats.",
                    "Alappuzha, Kerala",
                    "https://images.unsplash.com/photo-1602216056096-3b40cc0c9944?auto=format&fit=crop&w=1200&q=85",
                    9.4981, 76.3388, 4.9),

            new Place("dal-lake", "Dal Lake", "Lakes & Rivers",
                    "The jewel of Srinagar featuring ornate wooden houseboats, vibrant floating flower markets and shikaras.",
                    "Srinagar, Jammu & Kashmir",
                    "https://images.unsplash.com/photo-1595815771614-ade9d652a65d?auto=format&fit=crop&w=1200&q=85",
                    34.1130, 74.8700, 4.8),

            new Place("lake-pichola", "Lake Pichola", "Lakes & Rivers",
                    "Enchanting freshwater lake with the shimmering marble Lake Palace floating at its center.",
                    "Udaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1615836245337-f5b9b2303f10?auto=format&fit=crop&w=1200&q=85",
                    24.5760, 73.6800, 4.8),

            new Place("pangong-tso", "Pangong Tso Lake", "Lakes & Rivers",
                    "Breathtaking endorheic lake at 4,225m altitude that changes color from deep blue to emerald turquoise.",
                    "Leh, Ladakh",
                    "https://images.unsplash.com/photo-1506197603052-3cc9c3a201bd?auto=format&fit=crop&w=1200&q=85",
                    33.7595, 78.6674, 4.9),

            // Mountains & Hill Stations
            new Place("leh", "Leh Valley", "Mountains",
                    "High-altitude stark moonscapes, ancient Buddhist gompas, and dramatic Himalayan mountain passes.",
                    "Leh, Ladakh",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    34.1526, 77.5771, 4.8),

            new Place("munnar", "Munnar Tea Hills", "Mountains",
                    "Endless emerald-green carpeted tea plantations rolling over misty Western Ghats peaks.",
                    "Idukki, Kerala",
                    "https://images.unsplash.com/photo-1596176530529-78163a4f7af2?auto=format&fit=crop&w=1200&q=85",
                    10.0889, 77.0595, 4.8),

            new Place("shimla", "Shimla Ridge & Mall Road", "Mountains",
                    "Colonial summer capital set along scenic mountain ridges with Victorian architecture and pine forests.",
                    "Shimla, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1626621341517-bbf3d9990a23?auto=format&fit=crop&w=1200&q=85",
                    31.1048, 77.1734, 4.6),

            // Beaches & Coastal
            new Place("radhanagar-beach", "Radhanagar Beach (Havelock)", "Beaches",
                    "Crowned one of Asia's best beaches with powdery white sand and crystal clear aquamarine waves.",
                    "Havelock Island, Andaman",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    11.9842, 92.9515, 4.9),

            new Place("palolem-beach", "Palolem Beach", "Beaches",
                    "Gentle crescent bay fringed with leaning coconut palms and colorful wooden beach shacks.",
                    "Canacona, South Goa",
                    "https://images.unsplash.com/photo-1512343879784-a960bf40e7f2?auto=format&fit=crop&w=1200&q=85",
                    15.0100, 74.0232, 4.7),

            // Wildlife & National Parks
            new Place("kaziranga-park", "Kaziranga National Park", "Wildlife",
                    "World Heritage wilderness sanctuary home to two-thirds of the world's great one-horned rhinoceroses.",
                    "Golaghat, Assam",
                    "https://images.unsplash.com/photo-1534567153574-2b12153a87f0?auto=format&fit=crop&w=1200&q=85",
                    26.5775, 93.1711, 4.8),

            new Place("jim-corbett", "Jim Corbett National Park", "Wildlife",
                    "India's oldest national park nestled in Himalayan foothills, renowned for Bengal tigers and wild elephants.",
                    "Nainital, Uttarakhand",
                    "https://images.unsplash.com/photo-1561731216-c3a4d99437d5?auto=format&fit=crop&w=1200&q=85",
                    29.5300, 78.7747, 4.7),

            // Adventure
            new Place("rishikesh-rafting", "Rishikesh White Water & Ghats", "Adventure",
                    "The world yoga capital and adventure epicenter with Grade IV rapids on the holy Ganges and Himalayan views.",
                    "Rishikesh, Uttarakhand",
                    "https://images.unsplash.com/photo-1518495973542-4542c06a5843?auto=format&fit=crop&w=1200&q=85",
                    30.0869, 78.2676, 4.8)
    );

    public static List<Place> all() {
        return ALL_PLACES;
    }

    public static List<Place> featured() {
        return ALL_PLACES.stream().limit(6).toList();
    }

    public static List<Place> findNearby(Double userLat, Double userLon, double radiusKm, String category, String search) {
        return ALL_PLACES.stream()
                .filter(p -> {
                    if (category != null && !category.isBlank() && !category.equalsIgnoreCase("All")) {
                        if (!p.category().equalsIgnoreCase(category)) {
                            return false;
                        }
                    }
                    if (search != null && !search.isBlank()) {
                        String q = search.toLowerCase();
                        boolean matchName = p.name().toLowerCase().contains(q);
                        boolean matchLoc = p.location().toLowerCase().contains(q);
                        boolean matchDesc = p.description().toLowerCase().contains(q);
                        boolean matchCat = p.category().toLowerCase().contains(q);
                        if (!matchName && !matchLoc && !matchDesc && !matchCat) {
                            return false;
                        }
                    }
                    return true;
                })
                .map(p -> userLat != null && userLon != null ? p.withDistance(userLat, userLon) : p)
                .filter(p -> {
                    if (userLat != null && userLon != null && radiusKm > 0) {
                        return p.distanceKm() != null && p.distanceKm() <= radiusKm;
                    }
                    return true;
                })
                .sorted((a, b) -> {
                    if (a.distanceKm() != null && b.distanceKm() != null) {
                        return Double.compare(a.distanceKm(), b.distanceKm());
                    }
                    return Double.compare(b.rating() != null ? b.rating() : 0, a.rating() != null ? a.rating() : 0);
                })
                .toList();
    }
}
