package com.travelsphere.places;

import java.util.ArrayList;
import java.util.List;

public final class PlaceCatalog {
    private PlaceCatalog() {}

    private static final List<Place> ALL_PLACES = new java.util.concurrent.CopyOnWriteArrayList<>(List.of(
            // ==================== DELHI NCR ====================
            new Place("india-gate", "India Gate", "Monument",
                    "Iconic 42-metre war memorial arch standing on the ceremonial axis of Kartavya Path.",
                    "Central Delhi, Delhi",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    28.6129, 77.2295, 4.7),

            new Place("red-fort", "Red Fort (Lal Qila)", "Monument",
                    "Historic fortified palace that served as the seat of the Mughal emperors for nearly 200 years.",
                    "Old Delhi, Delhi",
                    "https://images.unsplash.com/photo-1585135497273-1a86b09fe70e?auto=format&fit=crop&w=1200&q=85",
                    28.6562, 77.2410, 4.6),

            new Place("qutub-minar", "Qutub Minar", "Monument",
                    "A 72.5-metre soaring victory tower of red sandstone, a UNESCO World Heritage Site.",
                    "Mehrauli, New Delhi",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    28.5244, 77.1855, 4.7),

            new Place("humayuns-tomb", "Humayun's Tomb", "Monument",
                    "Splendid 16th-century Mughal garden tomb that inspired the architectural design of the Taj Mahal.",
                    "Nizamuddin, New Delhi",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    28.5933, 77.2507, 4.8),

            new Place("lotus-temple", "Lotus Temple", "Temples",
                    "Remarkable Baháʼí House of Worship designed in the shape of a blooming white lotus flower.",
                    "Kalkaji, New Delhi",
                    "https://images.unsplash.com/photo-1565035010268-a3816f98589a?auto=format&fit=crop&w=1200&q=85",
                    28.5535, 77.2588, 4.6),

            new Place("akshardham", "Swaminarayan Akshardham", "Temples",
                    "Magnificent temple complex showcasing 10,000 years of traditional Indian culture, art and spirituality.",
                    "Noida Mor, East Delhi",
                    "https://images.unsplash.com/photo-1620802051782-725fa33db162?auto=format&fit=crop&w=1200&q=85",
                    28.6127, 77.2773, 4.8),

            new Place("lodhi-garden", "Lodhi Garden", "Wildlife",
                    "90 acres of landscaped historical city park with 15th-century Sayyid and Lodi dynastic tombs.",
                    "Lodhi Road, New Delhi",
                    "https://images.unsplash.com/photo-1608670150997-2a4c6a6f1d1b?auto=format&fit=crop&w=1200&q=85",
                    28.5931, 77.2197, 4.7),

            // ==================== MUMBAI & MAHARASHTRA ====================
            new Place("gateway-of-india", "Gateway of India", "Monument",
                    "Majestic 20th-century basalt arch monument overlooking the Arabian Sea in Mumbai harbor.",
                    "Colaba, Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1570168007204-dfb528c6958f?auto=format&fit=crop&w=1200&q=85",
                    18.9220, 72.8347, 4.6),

            new Place("marine-drive", "Marine Drive & Queen's Necklace", "Beaches",
                    "3.6-kilometre arc of promenade along the coast with twinkling streetlights curving around the bay.",
                    "South Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1567157577867-05ccb1388e66?auto=format&fit=crop&w=1200&q=85",
                    18.9432, 72.8230, 4.8),

            new Place("elephanta-caves", "Elephanta Caves", "Forts & Heritage",
                    "UNESCO World Heritage rock-cut cave temples dedicated to Shiva on Gharapuri island in Mumbai harbor.",
                    "Elephanta Island, Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1600100397608-f010f4438317?auto=format&fit=crop&w=1200&q=85",
                    18.9633, 72.9315, 4.6),

            new Place("siddhivinayak", "Siddhivinayak Temple", "Temples",
                    "One of the richest and most revered temples dedicated to Lord Ganesha, dating back to 1801.",
                    "Prabhadevi, Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1609766857041-ed402ea8069a?auto=format&fit=crop&w=1200&q=85",
                    19.0169, 72.8304, 4.8),

            new Place("shaniwar-wada", "Shaniwar Wada", "Forts & Heritage",
                    "Historical fortified seat of the Peshwa rulers of the Maratha Empire built in 1732.",
                    "Shaniwar Peth, Pune, Maharashtra",
                    "https://images.unsplash.com/photo-1599661046289-e31897846e41?auto=format&fit=crop&w=1200&q=85",
                    18.5196, 73.8553, 4.5),

            new Place("sinhagad-fort", "Sinhagad Fort", "Forts & Heritage",
                    "Ancient mountain fortress perched on a cliff 1,312 meters above sea level with sweeping Western Ghats views.",
                    "Sinhagad, Pune, Maharashtra",
                    "https://images.unsplash.com/photo-1603228254119-e6aef3c99378?auto=format&fit=crop&w=1200&q=85",
                    18.3663, 73.7559, 4.7),

            new Place("aga-khan-palace", "Aga Khan Palace", "Monument",
                    "Historic palace with Italian arches, spacious lawns, and deep significance in India's freedom movement.",
                    "Kalyani Nagar, Pune, Maharashtra",
                    "https://images.unsplash.com/photo-1585135497273-1a86b09fe70e?auto=format&fit=crop&w=1200&q=85",
                    18.5529, 73.9015, 4.6),

            new Place("lonavala-tiger-point", "Tiger's Leap & Bhushi Dam", "Mountains",
                    "Dramatic cliff-top viewpoint with a sheer drop of over 650 metres overlooking verdant valleys.",
                    "Lonavala, Maharashtra",
                    "https://images.unsplash.com/photo-1596176530529-78163a4f7af2?auto=format&fit=crop&w=1200&q=85",
                    18.7546, 73.4062, 4.7),

            new Place("ellora-caves", "Ellora Caves & Kailasa Temple", "Forts & Heritage",
                    "World's largest monolithic rock excavation carved out of a single volcanic basalt cliff.",
                    "Aurangabad, Maharashtra",
                    "https://images.unsplash.com/photo-1626785774573-4b799315345d?auto=format&fit=crop&w=1200&q=85",
                    20.0268, 75.1780, 4.9),

            // ==================== BENGALURU & KARNATAKA ====================
            new Place("lalbagh", "Lalbagh Botanical Garden", "Wildlife",
                    "Historical 240-acre garden with a famous 19th-century Glass House inspired by London's Crystal Palace.",
                    "Mavalli, Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1586348943529-beaae6c28db9?auto=format&fit=crop&w=1200&q=85",
                    12.9507, 77.5848, 4.7),

            new Place("bangalore-palace", "Bangalore Palace", "Forts & Heritage",
                    "Tudor-style royal estate inspired by Windsor Castle with fortified towers and woodcarvings.",
                    "Vasanth Nagar, Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1603228254119-e6aef3c99378?auto=format&fit=crop&w=1200&q=85",
                    12.9988, 77.5921, 4.6),

            new Place("cubbon-park", "Cubbon Park & Vidhana Soudha", "Wildlife",
                    "Sprawling green heart of Bengaluru adjacent to the neo-Dravidian legislative palace.",
                    "Kasturba Road, Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1608670150997-2a4c6a6f1d1b?auto=format&fit=crop&w=1200&q=85",
                    12.9763, 77.5929, 4.7),

            new Place("bannerghatta", "Bannerghatta Biological Park", "Wildlife",
                    "Wildlife sanctuary with tiger, lion and bear safari, zoo and India's first butterfly park.",
                    "Bannerghatta, Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1561731216-c3a4d99437d5?auto=format&fit=crop&w=1200&q=85",
                    12.8009, 77.5777, 4.5),

            new Place("nandi-hills", "Nandi Hills", "Mountains",
                    "Ancient hill fortress offering breathtaking sunrise views above the cloud line.",
                    "Chikkaballapur, Karnataka",
                    "https://images.unsplash.com/photo-1506197603052-3cc9c3a201bd?auto=format&fit=crop&w=1200&q=85",
                    13.3702, 77.6835, 4.6),

            new Place("mysore-palace", "Mysore Palace (Amba Vilas)", "Forts & Heritage",
                    "Stunning Indo-Saracenic royal palace glowing with 100,000 light bulbs on festive evenings.",
                    "Mysuru, Karnataka",
                    "https://images.unsplash.com/photo-1600100397608-f010f4438317?auto=format&fit=crop&w=1200&q=85",
                    12.3052, 76.6552, 4.9),

            new Place("hampi-ruins", "Hampi Vijayanagara Ruins", "Forts & Heritage",
                    "Surreal boulder-strewn landscape sheltering the majestic ruins of the 14th-century Vijayanagara Empire.",
                    "Hampi, Ballari, Karnataka",
                    "https://images.unsplash.com/photo-1626785774573-4b799315345d?auto=format&fit=crop&w=1200&q=85",
                    15.3350, 76.4600, 4.9),

            new Place("jog-falls", "Jog Falls", "Waterfalls",
                    "Spectacular segmented plunge waterfall dropping 253 metres on the Sharavathi River.",
                    "Shimoga, Karnataka",
                    "https://images.unsplash.com/photo-1586348943529-beaae6c28db9?auto=format&fit=crop&w=1200&q=85",
                    14.2285, 74.8125, 4.6),

            // ==================== JAIPUR & RAJASTHAN ====================
            new Place("hawa-mahal", "Hawa Mahal", "Forts & Heritage",
                    "The iconic five-story rose-colored Palace of Winds with 953 intricately carved jharokhas.",
                    "Badi Choupad, Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1599661046289-e31897846e41?auto=format&fit=crop&w=1200&q=85",
                    26.9239, 75.8267, 4.7),

            new Place("amer-fort", "Amer Fort", "Forts & Heritage",
                    "Opulent red sandstone and marble fort perched on Cheel ka Teela above Maota Lake with the Sheesh Mahal.",
                    "Amer, Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1603228254119-e6aef3c99378?auto=format&fit=crop&w=1200&q=85",
                    26.9855, 75.8513, 4.8),

            new Place("jal-mahal", "Jal Mahal", "Lakes & Rivers",
                    "Floating Water Palace situated in the center of the Man Sagar Lake in Jaipur.",
                    "Amer Road, Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1615836245337-f5b9b2303f10?auto=format&fit=crop&w=1200&q=85",
                    26.9535, 75.8462, 4.7),

            new Place("city-palace-jaipur", "City Palace Jaipur", "Forts & Heritage",
                    "Magnificent palace complex featuring Chandra Mahal, Mubarak Mahal and courtyards.",
                    "Jaleb Chowk, Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1600100397608-f010f4438317?auto=format&fit=crop&w=1200&q=85",
                    26.9258, 75.8237, 4.7),

            new Place("city-palace-udaipur", "City Palace Udaipur", "Forts & Heritage",
                    "Rajasthan's largest royal palace complex with balconies and towers overlooking Lake Pichola.",
                    "Udaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1615836245337-f5b9b2303f10?auto=format&fit=crop&w=1200&q=85",
                    24.5764, 73.6835, 4.8),

            new Place("lake-pichola", "Lake Pichola & Lake Palace", "Lakes & Rivers",
                    "Enchanting freshwater lake with the shimmering marble Lake Palace floating at its center.",
                    "Udaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1615836245337-f5b9b2303f10?auto=format&fit=crop&w=1200&q=85",
                    24.5760, 73.6800, 4.8),

            new Place("mehrangarh-fort", "Mehrangarh Fort", "Forts & Heritage",
                    "Towering formidable citadel perched 122 metres above the blue city of Jodhpur.",
                    "Jodhpur, Rajasthan",
                    "https://images.unsplash.com/photo-1603228254119-e6aef3c99378?auto=format&fit=crop&w=1200&q=85",
                    26.2978, 73.0185, 4.9),

            // ==================== AGRA & UTTAR PRADESH ====================
            new Place("taj-mahal", "Taj Mahal", "Monument",
                    "An enduring masterpiece of Mughal marble architecture on the banks of the Yamuna River.",
                    "Dharmapuri, Agra, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    27.1751, 78.0421, 4.9),

            new Place("agra-fort", "Agra Fort", "Forts & Heritage",
                    "Vast 16th-century Mughal red sandstone fortress that served as the imperial city of the Mughal emperors.",
                    "Agra, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1585135497273-1a86b09fe70e?auto=format&fit=crop&w=1200&q=85",
                    27.1795, 78.0211, 4.7),

            new Place("fatehpur-sikri", "Fatehpur Sikri & Buland Darwaza", "Monument",
                    "Emperor Akbar's fortified ancient city with the 54-meter-high Gate of Magnificence.",
                    "Fatehpur Sikri, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    27.0945, 77.6679, 4.7),

            new Place("kashi-vishwanath", "Kashi Vishwanath Temple", "Temples",
                    "One of the twelve revered Jyotirlingas of Lord Shiva standing on the western bank of the holy Ganges.",
                    "Varanasi, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1609766857041-ed402ea8069a?auto=format&fit=crop&w=1200&q=85",
                    25.3109, 83.0107, 4.9),

            new Place("dashashwamedh-ghat", "Dashashwamedh Ghat & Ganga Aarti", "Lakes & Rivers",
                    "The main, most vibrant ghat in Varanasi renowned for its evening choreographed spiritual Ganga Aarti.",
                    "Ganges Riverbank, Varanasi, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1567157577867-05ccb1388e66?auto=format&fit=crop&w=1200&q=85",
                    25.3075, 83.0105, 4.8),

            new Place("bara-imambara", "Bara Imambara & Bhulbhulaiya", "Monument",
                    "Monumental architectural marvel built in 1784 featuring the world-famous intricate labyrinth.",
                    "Husainabad, Lucknow, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1585135497273-1a86b09fe70e?auto=format&fit=crop&w=1200&q=85",
                    26.8690, 80.9129, 4.7),

            // ==================== MADHYA PRADESH (INDORE, BHOPAL, GWALIOR) ====================
            new Place("rajwada-palace", "Rajwada Palace", "Forts & Heritage",
                    "Seven-storey historical palace of the Holkar dynasty blending Maratha, Mughal and French architecture.",
                    "MG Road, Indore, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1599661046289-e31897846e41?auto=format&fit=crop&w=1200&q=85",
                    22.7187, 75.8550, 4.6),

            new Place("lal-bagh-palace", "Lal Bagh Palace", "Monument",
                    "European-style grand palace of the Holkar rulers set amidst 28 acres of rose gardens.",
                    "Nai Duniya, Indore, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1585135497273-1a86b09fe70e?auto=format&fit=crop&w=1200&q=85",
                    22.6974, 75.8459, 4.7),

            new Place("patalpani-falls", "Patalpani Waterfall", "Waterfalls",
                    "Scenic 300-foot cascading waterfall surrounded by dense forests and misty hills in the Malwa region.",
                    "Mhow, Indore District, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1544735716-392fe2489ffa?auto=format&fit=crop&w=1200&q=85",
                    22.4975, 75.7876, 4.6),

            new Place("mahakaleshwar-temple", "Mahakaleshwar Jyotirlinga", "Temples",
                    "Ancient sacred shrine on the banks of Shipra river, famous for the daily early morning Bhasma Aarti.",
                    "Jaisinghpura, Ujjain, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1605649487212-47bdab064df8?auto=format&fit=crop&w=1200&q=85",
                    23.1827, 75.7682, 4.9),

            new Place("upper-lake-bhopal", "Upper Lake (Bhojtal) & Van Vihar", "Lakes & Rivers",
                    "Asia's largest artificial lake created in the 11th century by Paramara King Bhoja, with national park shores.",
                    "Bhopal, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1602216056096-3b40cc0c9944?auto=format&fit=crop&w=1200&q=85",
                    23.2383, 77.3756, 4.7),

            new Place("sanchi-stupa", "Great Stupa at Sanchi", "Monument",
                    "Oldest stone structure in India commissioned by Emperor Ashoka in the 3rd century BCE, UNESCO site.",
                    "Sanchi, Raisen, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    23.4794, 77.7397, 4.8),

            new Place("bhedaghat", "Bhedaghat Marble Rocks & Dhuandhar Falls", "Waterfalls",
                    "Majestic 100-foot white marble gorge carved by the Narmada river with the roaring Smoky Falls.",
                    "Jabalpur, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1598971861713-54ad16a7e72e?auto=format&fit=crop&w=1200&q=85",
                    23.1311, 79.8008, 4.8),

            // ==================== HYDERABAD & TELANGANA ====================
            new Place("charminar", "Charminar", "Monument",
                    "Landmark 16th-century mosque with four 56-metre grand minarets in the heart of Hyderabad's old city.",
                    "Old City, Hyderabad, Telangana",
                    "https://images.unsplash.com/photo-1585135497273-1a86b09fe70e?auto=format&fit=crop&w=1200&q=85",
                    17.3616, 78.4747, 4.7),

            new Place("golconda-fort", "Golconda Fort", "Forts & Heritage",
                    "Massive medieval citadel known for its diamond vaults, acoustic marvels and Fateh Darwaza clap echo.",
                    "Golconda, Hyderabad, Telangana",
                    "https://images.unsplash.com/photo-1603228254119-e6aef3c99378?auto=format&fit=crop&w=1200&q=85",
                    17.3833, 78.4011, 4.8),

            new Place("hussain-sagar", "Hussain Sagar & Monolithic Buddha", "Lakes & Rivers",
                    "Heart-shaped lake holding the world's tallest monolithic stone statue of Gautama Buddha at its center.",
                    "Necklace Road, Hyderabad, Telangana",
                    "https://images.unsplash.com/photo-1602216056096-3b40cc0c9944?auto=format&fit=crop&w=1200&q=85",
                    17.4239, 78.4738, 4.6),

            // ==================== KOLKATA & WEST BENGAL ====================
            new Place("victoria-memorial", "Victoria Memorial", "Monument",
                    "Opulent white Makrana marble palace surrounded by 64 acres of gardens on the Maidan.",
                    "Queens Way, Kolkata, West Bengal",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    22.5448, 88.3426, 4.8),

            new Place("howrah-bridge", "Howrah Bridge (Rabindra Setu)", "Monument",
                    "Iconic balanced cantilever bridge spanning the Hooghly River, carrying over 100,000 vehicles daily.",
                    "Howrah, Kolkata, West Bengal",
                    "https://images.unsplash.com/photo-1570168007204-dfb528c6958f?auto=format&fit=crop&w=1200&q=85",
                    22.5851, 88.3468, 4.7),

            new Place("dakshineswar-temple", "Dakshineswar Kali Temple", "Temples",
                    "Navaratna-style sacred temple on the eastern bank of the Hooghly where Ramakrishna Paramahamsa resided.",
                    "Dakshineswar, Kolkata, West Bengal",
                    "https://images.unsplash.com/photo-1609766857041-ed402ea8069a?auto=format&fit=crop&w=1200&q=85",
                    22.6550, 88.3576, 4.8),

            // ==================== CHENNAI & TAMIL NADU ====================
            new Place("marina-beach", "Marina Beach", "Beaches",
                    "World's second longest natural urban beach stretching 13 km along the Coromandel Coast.",
                    "Triplicane, Chennai, Tamil Nadu",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    13.0500, 80.2824, 4.6),

            new Place("kapaleeshwarar", "Kapaleeshwarar Temple", "Temples",
                    "Classic 7th-century Dravidian temple adorned with a colourful 37-metre gopuram in Mylapore.",
                    "Mylapore, Chennai, Tamil Nadu",
                    "https://images.unsplash.com/photo-1609766857041-ed402ea8069a?auto=format&fit=crop&w=1200&q=85",
                    13.0336, 80.2699, 4.8),

            new Place("mahabalipuram", "Mahabalipuram Shore Temple & Rathas", "Forts & Heritage",
                    "7th-century coastal rock-cut sanctuaries and bas-reliefs sculpted by the Pallava dynasty.",
                    "Mamallapuram, Tamil Nadu",
                    "https://images.unsplash.com/photo-1626785774573-4b799315345d?auto=format&fit=crop&w=1200&q=85",
                    12.6167, 80.1983, 4.8),

            new Place("meenakshi-temple", "Meenakshi Amman Temple", "Temples",
                    "Ancient Dravidian architectural marvel with 14 towering gopurams covered in thousands of colorful sculptures.",
                    "Madurai, Tamil Nadu",
                    "https://images.unsplash.com/photo-1609766857041-ed402ea8069a?auto=format&fit=crop&w=1200&q=85",
                    9.9195, 78.1193, 4.9),

            new Place("ooty-hills", "Ooty Nilgiri Hills & Toy Train", "Mountains",
                    "Queen of Hill Stations set among blue eucalyptus-clad mountains with the historic UNESCO toy train.",
                    "Ooty, Nilgiris, Tamil Nadu",
                    "https://images.unsplash.com/photo-1596176530529-78163a4f7af2?auto=format&fit=crop&w=1200&q=85",
                    11.4138, 76.7118, 4.7),

            // ==================== GOA ====================
            new Place("baga-beach", "Baga & Calangute Beach", "Beaches",
                    "Vibrant golden sands with beach shacks, water sports and lively nightlife in North Goa.",
                    "Baga, North Goa",
                    "https://images.unsplash.com/photo-1512343879784-a960bf40e7f2?auto=format&fit=crop&w=1200&q=85",
                    15.5553, 73.7517, 4.6),

            new Place("fort-aguada", "Fort Aguada & Lighthouse", "Forts & Heritage",
                    "Well-preserved 17th-century Portuguese fortress overlooking Sinquerim beach and the Arabian Sea.",
                    "Candolim, Goa",
                    "https://images.unsplash.com/photo-1599661046289-e31897846e41?auto=format&fit=crop&w=1200&q=85",
                    15.4925, 73.7736, 4.7),

            new Place("dudhsagar-falls", "Dudhsagar Falls", "Waterfalls",
                    "A spectacular four-tiered 'Sea of Milk' cascading down 310 metres through the Western Ghats jungle.",
                    "Sanguem, Goa",
                    "https://images.unsplash.com/photo-1544735716-392fe2489ffa?auto=format&fit=crop&w=1200&q=85",
                    15.3144, 74.3143, 4.8),

            // ==================== KERALA ====================
            new Place("alleppey", "Alleppey Backwaters", "Lakes & Rivers",
                    "Serene labyrinth of palm-fringed canals, lagoons, and traditional luxury houseboats.",
                    "Alappuzha, Kerala",
                    "https://images.unsplash.com/photo-1602216056096-3b40cc0c9944?auto=format&fit=crop&w=1200&q=85",
                    9.4981, 76.3388, 4.9),

            new Place("munnar", "Munnar Tea Hills", "Mountains",
                    "Endless emerald-green carpeted tea plantations rolling over misty Western Ghats peaks.",
                    "Idukki, Kerala",
                    "https://images.unsplash.com/photo-1596176530529-78163a4f7af2?auto=format&fit=crop&w=1200&q=85",
                    10.0889, 77.0595, 4.8),

            new Place("athirappilly-falls", "Athirappilly Waterfalls", "Waterfalls",
                    "Known as the 'Niagara of South India', an 80-foot wide curtain of rushing white water surrounded by rainforest.",
                    "Thrissur, Kerala",
                    "https://images.unsplash.com/photo-1598971861713-54ad16a7e72e?auto=format&fit=crop&w=1200&q=85",
                    10.2851, 76.5698, 4.8),

            new Place("fort-kochi", "Fort Kochi & Chinese Fishing Nets", "Forts & Heritage",
                    "Historic coastal settlement with giant cantilevered 14th-century Chinese fishing nets and colonial streets.",
                    "Kochi, Kerala",
                    "https://images.unsplash.com/photo-1570168007204-dfb528c6958f?auto=format&fit=crop&w=1200&q=85",
                    9.9658, 76.2421, 4.7),

            // ==================== GUJARAT ====================
            new Place("statue-of-unity", "Statue of Unity", "Monument",
                    "World's tallest statue standing 182 metres tall on the Narmada river facing Sardar Sarovar Dam.",
                    "Kevadia, Narmada, Gujarat",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    21.8380, 73.7191, 4.8),

            new Place("sabarmati-ashram", "Sabarmati Gandhi Ashram", "Monument",
                    "Tranquil headquarters from where Mahatma Gandhi launched the historic 1930 Dandi Salt March.",
                    "Ahmedabad, Gujarat",
                    "https://images.unsplash.com/photo-1585135497273-1a86b09fe70e?auto=format&fit=crop&w=1200&q=85",
                    23.0605, 72.5801, 4.7),

            // ==================== PUNJAB ====================
            new Place("golden-temple", "Harmandir Sahib (Golden Temple)", "Temples",
                    "The holiest gurdwara of Sikhism covered in gilded gold leaf surrounded by the sacred Amrit Sarovar pool.",
                    "Amritsar, Punjab",
                    "https://images.unsplash.com/photo-1584551246679-0daf3d275d0f?auto=format&fit=crop&w=1200&q=85",
                    31.6200, 74.8765, 4.9),

            // ==================== HIMACHAL & UTTARAKHAND ====================
            new Place("shimla-ridge", "Shimla Ridge & Mall Road", "Mountains",
                    "Colonial summer capital set along scenic mountain ridges with Victorian architecture and pine forests.",
                    "Shimla, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1626621341517-bbf3d9990a23?auto=format&fit=crop&w=1200&q=85",
                    31.1048, 77.1734, 4.6),

            new Place("solang-valley", "Solang Valley & Rohtang", "Adventure",
                    "Snow paradise offering skiing, paragliding, zorbing, and majestic views of Pir Panjal peaks.",
                    "Manali, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1506197603052-3cc9c3a201bd?auto=format&fit=crop&w=1200&q=85",
                    32.3166, 77.1583, 4.8),

            new Place("rishikesh-rafting", "Rishikesh White Water & Ghats", "Adventure",
                    "The world yoga capital and adventure epicenter with Grade IV rapids on the holy Ganges and Himalayan views.",
                    "Rishikesh, Uttarakhand",
                    "https://images.unsplash.com/photo-1518495973542-4542c06a5843?auto=format&fit=crop&w=1200&q=85",
                    30.0869, 78.2676, 4.8),

            new Place("kedarnath-temple", "Kedarnath Temple", "Temples",
                    "One of the twelve sacred Jyotirlingas nestled in the snow-capped Garhwal Himalayas near the Mandakini river.",
                    "Rudraprayag, Uttarakhand",
                    "https://images.unsplash.com/photo-1605649487212-47bdab064df8?auto=format&fit=crop&w=1200&q=85",
                    30.7352, 79.0669, 4.9),

            new Place("dal-lake", "Dal Lake & Shikara Rides", "Lakes & Rivers",
                    "The jewel of Srinagar featuring ornate wooden houseboats, vibrant floating flower markets and mountain vistas.",
                    "Srinagar, Jammu & Kashmir",
                    "https://images.unsplash.com/photo-1595815771614-ade9d652a65d?auto=format&fit=crop&w=1200&q=85",
                    34.1130, 74.8700, 4.8),

            new Place("leh", "Leh Valley & Pangong Lake", "Mountains",
                    "High-altitude stark moonscapes, ancient Buddhist gompas, and turquoise alpine lakes.",
                    "Leh, Ladakh",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    34.1526, 77.5771, 4.8)
    ));

    public static List<Place> all() {
        return ALL_PLACES;
    }

    public static List<Place> featured() {
        return ALL_PLACES.stream().limit(6).toList();
    }

    /**
     * Finds tourist places sorted strictly by proximity to user's location.
     * Guarantees that the nearest places to the user's city/coordinates appear first!
     */
    public static List<Place> findNearby(Double userLat, Double userLon, double radiusKm, String category, String search) {
        // Step 1: Filter by category and search keyword
        List<Place> filtered = ALL_PLACES.stream()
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
                .toList();

        // Step 2: If user coordinates provided, sort strictly by distance
        if (userLat != null && userLon != null) {
            List<Place> sortedByDistance = new ArrayList<>(filtered);
            sortedByDistance.sort((a, b) -> {
                double da = a.distanceKm() != null ? a.distanceKm() : Double.MAX_VALUE;
                double db = b.distanceKm() != null ? b.distanceKm() : Double.MAX_VALUE;
                return Double.compare(da, db);
            });

            // Filter by radius if requested
            if (radiusKm > 0 && radiusKm < 20000.0) {
                List<Place> inRadius = sortedByDistance.stream()
                        .filter(p -> p.distanceKm() != null && p.distanceKm() <= radiusKm)
                        .toList();

                // If places found within selected radius, return them
                if (!inRadius.isEmpty()) {
                    return inRadius;
                }
                // Fallback: If no places within narrow radius, show the 6 closest destinations!
                return sortedByDistance.stream().limit(6).toList();
            }

            return sortedByDistance;
        }

        // Default sorting when no user location: by rating
        return filtered.stream()
                .sorted((a, b) -> Double.compare(
                        b.rating() != null ? b.rating() : 0,
                        a.rating() != null ? a.rating() : 0
                ))
                .toList();
    }

    public static Place addPlace(Place place) {
        ALL_PLACES.removeIf(p -> p.id().equalsIgnoreCase(place.id()));
        ALL_PLACES.add(place);
        return place;
    }

    public static Place updatePlace(String id, Place updated) {
        boolean removed = ALL_PLACES.removeIf(p -> p.id().equalsIgnoreCase(id));
        ALL_PLACES.add(updated);
        return updated;
    }

    public static boolean deletePlace(String id) {
        return ALL_PLACES.removeIf(p -> p.id().equalsIgnoreCase(id));
    }
}
