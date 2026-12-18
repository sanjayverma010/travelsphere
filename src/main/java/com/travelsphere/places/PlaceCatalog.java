package com.travelsphere.places;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.HashSet;
import java.util.concurrent.CopyOnWriteArrayList;

public class PlaceCatalog {
    private static final List<Place> ALL_PLACES = new CopyOnWriteArrayList<>(List.of(
            new Place("red-fort", "Red Fort (Lal Qila)", "Monument",
                    "Mughal red sandstone fortress palace and UNESCO World Heritage Site commissioned by Shah Jahan in 1638.",
                    "Old Delhi, Delhi",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    28.6562, 77.241, 4.7),

            new Place("qutub-minar", "Qutub Minar & Iron Pillar", "Monument",
                    "73-meter victory tower built in 1193 by Qutb-ud-din Aibak, featuring ancient 4th-century rust-resistant Iron Pillar.",
                    "Mehrauli, New Delhi",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    28.5244, 77.1855, 4.8),

            new Place("india-gate", "India Gate & Kartavya Path", "Monument",
                    "Historic 42-meter triumphal arch war memorial designed by Sir Edwin Lutyens, flanked by fountains and gardens.",
                    "Rajpath, New Delhi",
                    "https://images.unsplash.com/photo-1585136917130-10f76906a208?auto=format&fit=crop&w=1200&q=85",
                    28.6129, 77.2295, 4.8),

            new Place("humayuns-tomb", "Humayun's Tomb", "Monument",
                    "UNESCO World Heritage red sandstone mausoleum set within quadrilateral Charbagh Persian gardens.",
                    "Nizamuddin East, New Delhi",
                    "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?auto=format&fit=crop&w=1200&q=85",
                    28.5933, 77.2507, 4.8),

            new Place("lotus-temple", "Lotus Temple", "Temples",
                    "Baháʼí House of Worship renowned for its petal-shaped pure white marble architecture and tranquil reflection pools.",
                    "Kalkaji, New Delhi",
                    "https://images.unsplash.com/photo-1597040663342-45b6af3d91a5?auto=format&fit=crop&w=1200&q=85",
                    28.5535, 77.2588, 4.7),

            new Place("akshardham", "Akshardham Temple Complex", "Temples",
                    "Sprawling spiritual campus showcasing 10,000 years of Indian art, stone mandapams, musical fountain, and boat ride.",
                    "Noida Mor, Pandav Nagar, New Delhi",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    28.6127, 77.2773, 4.9),

            new Place("agrasen-ki-baoli", "Agrasen ki Baoli", "Forts & Heritage",
                    "Ancient 14th-century deep stepwell with 108 stone steps, ornate arched alcoves, and quiet mysterious ambiance.",
                    "Hailey Road, Near Connaught Place, New Delhi",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    28.626, 77.225, 4.6),

            new Place("hauz-khas-fort", "Hauz Khas Fort & Deer Park Lake", "Lakes & Rivers",
                    "Medieval 13th-century madrasa ruins, stone pavilions, and scenic deer park surrounding a historic water reservoir.",
                    "Hauz Khas Village, New Delhi",
                    "https://images.unsplash.com/photo-1578328819058-b69f3a3b0f6b?auto=format&fit=crop&w=1200&q=85",
                    28.5529, 77.1945, 4.6),

            new Place("lodhi-garden", "Lodhi Garden & Sikandar Lodi Tomb", "Lakes & Rivers",
                    "90-acre heritage urban park containing 15th-century tombs of the Sayyid and Lodi dynasties surrounded by gardens.",
                    "Lodhi Road, New Delhi",
                    "https://images.unsplash.com/photo-1596178065887-1198b6148b2b?auto=format&fit=crop&w=1200&q=85",
                    28.5931, 77.2197, 4.8),

            new Place("mehrauli-park", "Mehrauli Archaeological Park & Rajon ki Baoli", "Forts & Heritage",
                    "Over 100 historical monuments spanning 1,000 years, including Jamali Kamali Mosque and deep stepwells.",
                    "Anuvrat Marg, Mehrauli, New Delhi",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    28.5195, 77.1868, 4.6),

            new Place("sunder-nursery", "Sunder Nursery Heritage Park", "Lakes & Rivers",
                    "90-acre heritage eco-park boasting restored 16th-century Mughal monuments, Persian water fountains, and arboretum.",
                    "Nizamuddin, New Delhi",
                    "https://images.unsplash.com/photo-1584551246679-0daf3d275d0f?auto=format&fit=crop&w=1200&q=85",
                    28.5962, 77.2458, 4.9),

            new Place("mirza-ghalib-haveli", "Mirza Ghalib Haveli", "Forts & Heritage",
                    "Mughal-era arched haveli of legendary Urdu poet Mirza Ghalib, displaying his poetry manuscripts and portrait gallery.",
                    "Gali Qasim Jan, Ballimaran, Chandni Chowk, Delhi",
                    "https://images.unsplash.com/photo-1524492412937-b28074a5d7da?auto=format&fit=crop&w=1200&q=85",
                    28.6528, 77.2285, 4.4),

            new Place("tughlaqabad-fort", "Tughlaqabad Fort Ruins", "Forts & Heritage",
                    "Gigantic ruined stone fortress with massive battlements and underground passages built by Ghiyas-ud-din Tughlaq.",
                    "Tughlaqabad, New Delhi",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    28.5142, 77.26, 4.5),

            new Place("sanjay-van", "Sanjay Van Wilderness Trail", "Wildlife",
                    "Dense protected green ridge forest with tranquil walking trails, historic ruins, Neela Hauz lake, and peacocks.",
                    "Vasant Kunj - Mehrauli Ridge, New Delhi",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    28.5305, 77.169, 4.5),

            new Place("garden-five-senses", "Garden of Five Senses", "Lakes & Rivers",
                    "Artistic leisure park featuring spiral walkways, solar energy park, bamboo court, and stone bell sculptures.",
                    "Said-ul-Ajaib, Near Saket, New Delhi",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    28.5134, 77.1982, 4.4),

            new Place("chhatarpur-temple", "Chhatarpur Temple (Katyayani Mandir)", "Temples",
                    "Grand 70-acre white marble Hindu temple complex dedicated to Goddess Katyayani with an immense golden statue of Hanuman.",
                    "Main Chhatarpur Road, New Delhi",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    28.502, 77.181, 4.7),

            new Place("jahaz-mahal-delhi", "Jahaz Mahal & Hauz-e-Shamsi", "Forts & Heritage",
                    "15th-century Lodi period 'Ship Palace' built on the shores of an expansive medieval reservoir in Mehrauli.",
                    "Mehrauli, New Delhi",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    28.516, 77.1795, 4.3),

            new Place("national-crafts-museum", "National Crafts Museum & Village", "Monument",
                    "Living ethnographic museum recreating traditional rural village courtyards, tribal textiles, and terracotta art.",
                    "Bhairon Marg, Pragati Maidan, New Delhi",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    28.6148, 77.2415, 4.6),

            new Place("rajghat", "Rajghat & Gandhi Smriti Memorial", "Monument",
                    "Solemn black marble platform marking the spot of Mahatma Gandhi's cremation, set amidst verdant manicured lawns.",
                    "Ring Road, Delhi",
                    "https://images.unsplash.com/photo-1585136917130-10f76906a208?auto=format&fit=crop&w=1200&q=85",
                    28.6415, 77.2486, 4.7),

            new Place("surajkund", "Surajkund Ancient Sun Reservoir", "Lakes & Rivers",
                    "10th-century semi-circular amphitheater-shaped ancient stepped stone water tank built by Tomar king Suraj Pal.",
                    "Surajkund, Faridabad, Haryana",
                    "https://images.unsplash.com/photo-1578328819058-b69f3a3b0f6b?auto=format&fit=crop&w=1200&q=85",
                    28.4867, 77.2831, 4.4),

            new Place("asola-bhatti", "Asola Bhatti Sanctuary & Blue Waters", "Adventure",
                    "Pristine Aravalli forest sanctuary housing turquoise water-filled open mine lakes, hiking trails, and leopard habitat.",
                    "Asola, Tughlakabad, New Delhi",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    28.472, 77.249, 4.5),

            new Place("taj-mahal", "Taj Mahal", "Monument",
                    "An enduring masterpiece of Mughal marble architecture on the banks of the Yamuna River, commissioned in 1632.",
                    "Dharmapuri, Agra, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    27.1751, 78.0421, 4.9),

            new Place("agra-fort", "Agra Fort", "Forts & Heritage",
                    "Colossal red sandstone imperial city and fortress of the Mughal emperors, containing Jahangiri Mahal and Khas Mahal.",
                    "Agra, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    27.1795, 78.0211, 4.7),

            new Place("fatehpur-sikri", "Fatehpur Sikri & Buland Darwaza", "Monument",
                    "Akbar's 16th-century ghost capital of red sandstone palaces, Jama Masjid, and the 54-meter Buland Darwaza gateway.",
                    "Fatehpur Sikri, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    27.0945, 77.6679, 4.7),

            new Place("mehtab-bagh", "Mehtab Bagh (Moonlight Garden)", "Lakes & Rivers",
                    "Charbagh complex aligned perfectly across the Yamuna River offering tranquil, unobstructed sunset views of Taj Mahal.",
                    "Nagla Devjit, Agra, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    27.18, 78.0423, 4.6),

            new Place("itmad-ud-daulah", "Tomb of I'timad-ud-Daulah (Baby Taj)", "Monument",
                    "Exquisite jewel-box tomb built by Nur Jahan; first Mughal structure made entirely of white marble with pietra dura inlay.",
                    "Moti Bagh, Agra, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    27.1928, 78.0311, 4.6),

            new Place("sikandra", "Akbar's Tomb, Sikandra", "Monument",
                    "Magnificent red sandstone and white marble mausoleum combining Hindu, Buddhist, Islamic and Jain motifs.",
                    "Sikandra, Agra, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    27.2206, 77.9505, 4.6),

            new Place("keetham-lake", "Keetham Lake & Sur Sarovar Bird Sanctuary", "Wildlife",
                    "Scenic pentagonal freshwater lake harboring over 160 species of migratory birds and an adjacent sloth bear sanctuary.",
                    "NH-19, Keetham, Agra, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    27.251, 77.842, 4.4),

            new Place("chini-ka-rauza", "Chini Ka Rauza", "Forts & Heritage",
                    "1635 funerary monument famous for its brilliant turquoise and yellow Persian glazed earthenware porcelain tiles.",
                    "Ram Bagh, Agra, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    27.2005, 78.0375, 4.3),

            new Place("mariam-tomb", "Mariam-uz-Zamani Tomb", "Forts & Heritage",
                    "Baradari tomb of Emperor Akbar's Hindu Rajput queen and mother of Jahangir, surrounded by quiet gardens.",
                    "Sikandra, Agra, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    27.2155, 77.94, 4.3),

            new Place("bateshwar-temples", "Bateshwar 101 Shiva Temples", "Temples",
                    "Spiritual temple complex of 101 curved white shrines strung along the crescent bank of the sacred Chambal River.",
                    "Bateshwar, Bah, Agra, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    26.936, 78.535, 4.6),

            new Place("chambal-sanctuary", "National Chambal River Sanctuary", "Wildlife",
                    "Protected tranquil river safari haven for critically endangered Indian gharials, Gangetic river dolphins, and skimmers.",
                    "Pinahat, Chambal River, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    26.883, 78.384, 4.7),

            new Place("korai-village", "Korai Tribal Village Heritage", "Adventure",
                    "Traditional mud-hut village of the indigenous Kalandar tribe near Fatehpur Sikri, offering authentic cultural insight.",
                    "Near Fatehpur Sikri, Agra, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    27.112, 77.725, 4.4),

            new Place("rajwada-indore", "Rajwada Palace", "Monument",
                    "Seven-story historic Maratha palace blending French, Mughal, and Maratha architectural styles, built by the Holkars in 1766.",
                    "Indore, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    22.718, 75.854, 4.6),

            new Place("lal-bagh-palace", "Lal Bagh Palace & Rose Gardens", "Monument",
                    "European-style royal residence built between 1886 and 1921, featuring Buckingham Palace replica gates and Italian marble.",
                    "Indore, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    22.7011, 75.845, 4.6),

            new Place("chhatris-indore", "Chhatris of Krishnabai Holkar", "Forts & Heritage",
                    "Ornate Maratha stone cenotaphs with domed canopies, fluted pillars, and mythological carvings along the Khan river.",
                    "Chhatribagh, Indore, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    22.714, 75.8505, 4.5),

            new Place("gulawat-lotus-valley", "Gulawat Lotus Valley & Bamboo Walk", "Lakes & Rivers",
                    "Hidden backwaters of Yashwant Sagar lake covered in thousands of pink lotus blossoms, crossed via picturesque bamboo bridges.",
                    "Gulawat, Near Hatod, Indore, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    22.7885, 75.698, 4.8),

            new Place("ralamandal", "Ralamandal Wildlife Sanctuary & Fort", "Wildlife",
                    "Oldest wildlife sanctuary in MP with blackbucks, leopards, and a historic 1905 hilltop Holkar hunting palace trek.",
                    "Mirjapur, Indore, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    22.658, 75.926, 4.6),

            new Place("jam-gate", "Jam Gate Mountain Pass", "Mountains",
                    "Historic 18th-century stone gateway perched at the precipice of the Vindhyachal range with sweeping valley vistas.",
                    "Mhow-Mandleshwar Road, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    22.3685, 75.759, 4.7),

            new Place("choral-dam", "Choral Dam & Eco Resort", "Lakes & Rivers",
                    "Peaceful reservoir fed by the clear waters of River Narmada, surrounded by lush green hills, boating, and misty sunsets.",
                    "Choral, Near Mhow, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    22.421, 75.892, 4.6),

            new Place("patalpani", "Patalpani Waterfall", "Waterfalls",
                    "Cascading 300-foot waterfall roaring into a deep mythical gorge on the Choral River, surrounded by dense forests.",
                    "Mhow, Indore, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    22.502, 75.795, 4.5),

            new Place("tincha-falls", "Tincha Falls & Valley View", "Waterfalls",
                    "Magnificent seasonal waterfall dropping 300 feet into an amphitheater gorge, forming natural wading rock pools.",
                    "Tincha Village, Indore, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    22.576, 75.986, 4.5),

            new Place("bamniya-kund", "Bamniya Kund Forest Waterfall", "Waterfalls",
                    "Untouched, secluded forest waterfall and emerald bathing pool reached via a 4 km wilderness trek near Badgonda.",
                    "Mhow Tehsil, Indore, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    22.458, 75.748, 4.7),

            new Place("sitlamata-falls", "Sitlamata Falls & Cave Shrines", "Waterfalls",
                    "Beautiful twin waterfalls tumbling next to ancient rock-cut hillside caves where local villagers worship.",
                    "Manpur, Near Mhow, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    22.418, 75.642, 4.5),

            new Place("mohadi-falls", "Mohadi Falls & Meadow Gorge", "Waterfalls",
                    "Scenic waterfall plunging into a deep green rock valley surrounded by pastoral grazing plateaus and hiking trails.",
                    "Berchha, Indore, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    22.569, 75.952, 4.6),

            new Place("janapav-kuti", "Janapav Kuti (Parshuram Birthplace)", "Mountains",
                    "Highest peak in the Malwa plateau at 881m, birthplace of sage Parshuram and geographic source of 12 sacred rivers.",
                    "Janapav, Near Manpur, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    22.463, 75.688, 4.8),

            new Place("kajligarh-fort", "Kajligarh Hill Fort & River Gorge", "Forts & Heritage",
                    "Crumbling 700-year-old fort ruins perched on a narrow ridge overlooking a rushing mountain stream near Simrol.",
                    "Simrol, Indore, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    22.548, 75.908, 4.4),

            new Place("gomatgiri", "Gomatgiri Jain Hill Monolith", "Temples",
                    "Quiet hilltop sanctuary featuring a 21-foot monolithic statue of Lord Bahubali and 24 white marble tirthankara temples.",
                    "Near Airport, Nainod, Indore, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    22.752, 75.765, 4.6),

            new Place("sirpur-lake", "Sirpur Lake Bird Wetland", "Wildlife",
                    "Ramsar designated urban wetland lake attracting over 130 species of migratory birds including ruddy shelducks and painted storks.",
                    "Dhar Road, Indore, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    22.709, 75.815, 4.5),

            new Place("bilawali-lake", "Bilawali Lake & Sunset Promenade", "Lakes & Rivers",
                    "Expansive freshwater reservoir constructed in 1904, popular for birdwatching, tranquil walks, and lakeside breezes.",
                    "Khandwa Road, Indore, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    22.671, 75.874, 4.4),

            new Place("mandu-jahaz-mahal", "Jahaz Mahal & Hindola Mahal", "Monument",
                    "15th-century Afghan pleasure palace floating between two artificial lakes, Munja and Kapur Talao, in Mandu.",
                    "Mandu, Dhar District, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    22.366, 75.324, 4.8),

            new Place("roopmati-pavilion", "Rani Roopmati Pavilion & Baz Bahadur Palace", "Forts & Heritage",
                    "Poetic romantic sandstone watchtower perched on the edge of a cliff offering views of the Narmada River 300m below.",
                    "Mandu, Dhar District, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    22.336, 75.334, 4.8),

            new Place("mahakaleshwar", "Mahakaleshwar Jyotirlinga Temple", "Temples",
                    "One of the 12 sacred Jyotirlingas, famous for its pre-dawn Bhasma Aarti performed with sacred ash on the Shipra banks.",
                    "Ujjain, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    23.1827, 75.7682, 4.9),

            new Place("ram-ghat-ujjain", "Ram Ghat & Shipra Riverwalk", "Temples",
                    "Oldest bathing ghat of Ujjain where millions gather during Simhastha Kumbh; mesmerizing evening brass lamp Maha Aarti.",
                    "Jaisinghpura, Ujjain, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    23.178, 75.762, 4.7),

            new Place("omkareshwar", "Omkareshwar Island Jyotirlinga", "Temples",
                    "Island temple in the shape of the sacred Hindu symbol 'Om' formed by the sacred Narmada River, with ancient shikhara.",
                    "Mandhata Island, Khandwa, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    22.2464, 76.1504, 4.8),

            new Place("maheshwar-fort", "Maheshwar Fort & Narmada Ghats", "Monument",
                    "Majestic riverside fort and ghats built by Rajmata Ahilyabai Holkar with stone chhatris, weavers, and river boating.",
                    "Maheshwar, Khargone, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    22.1764, 75.5833, 4.8),

            new Place("sahastradhara-narmada", "Sahastradhara Narmada Rapids", "Waterfalls",
                    "The mighty Narmada River splits into a thousand churning white streams cascading over volcanic rock formations.",
                    "Maheshwar, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    22.164, 75.62, 4.6),

            new Place("sanchi-stupa", "Great Stupa at Sanchi", "Monument",
                    "Oldest stone structure in India built by Emperor Ashoka in 3rd century BC with intricately carved Buddhist Toranas.",
                    "Sanchi, Raisen, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    23.4794, 77.7397, 4.8),

            new Place("upper-lake-bhopal", "Upper Lake (Bhojtal) & VIP Road", "Lakes & Rivers",
                    "Sprawling 11th-century lake created by Raja Bhoj, featuring water sports, solar boats, and Raja Bhoj statue.",
                    "VIP Road, Bhopal, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    23.245, 77.382, 4.7),

            new Place("van-vihar-bhopal", "Van Vihar National Park", "Wildlife",
                    "Open safari sanctuary along the upper lake where tigers, leopards, and nilgai roam in natural fenced habitats.",
                    "Lake Road, Bhopal, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    23.227, 77.375, 4.7),

            new Place("bhojpur-temple", "Bhojpur Shiva Temple (Bhojeshwar)", "Temples",
                    "Magnificent unfinished 11th-century temple housing a colossal 7.5-ft monolithic Shiva lingam and architectural sketches.",
                    "Bhojpur, Raisen, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    23.1005, 77.5855, 4.7),

            new Place("bhimbetka-caves", "Bhimbetka Prehistoric Rock Shelters", "Monument",
                    "UNESCO World Heritage site with over 750 rock shelters showcasing 30,000-year-old Paleolithic cave art.",
                    "Bhimbetka, Raisen, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    22.9372, 77.6128, 4.8),

            new Place("tribal-museum-bhopal", "Madhya Pradesh Tribal Museum", "Monument",
                    "Stunning immersive museum with life-sized tribal dwellings, cosmic mythical art, and indigenous craftsmanship.",
                    "Shyamala Hills, Bhopal, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    23.238, 77.391, 4.9),

            new Place("kerwa-dam", "Kerwa Dam & Nature Eco Trails", "Adventure",
                    "Picturesque eco-tourism hub surrounded by forested hills, featuring nature walks and India's longest zip-line.",
                    "Mendon, Near Bhopal, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    23.158, 77.362, 4.6),

            new Place("kaliyasot-dam", "Kaliyasot Dam & Sunset Rocks", "Lakes & Rivers",
                    "Picturesque reservoir with jagged rocky outcrops, frequented by birdwatchers, morning runners, and sunset gazers.",
                    "Nehru Nagar, Bhopal, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    23.189, 77.408, 4.5),

            new Place("manuabhan-tekri", "Manuabhan Tekri Hilltop Temple", "Mountains",
                    "Hilltop Jain pilgrimage shrine accessible by ropeway, offering breathtaking 360-degree aerial views of Bhopal city.",
                    "Sun City, Lalghati, Bhopal, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    23.298, 77.368, 4.6),

            new Place("islamnagar-fort", "Islamnagar Fort & Chaman Mahal", "Forts & Heritage",
                    "18th-century garden fortress blending Rajput and Islamic architecture with Charbagh pools and intricate jali windows.",
                    "Islamnagar, Bhopal, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    23.355, 77.418, 4.5),

            new Place("taj-ul-masajid", "Taj-ul-Masajid", "Monument",
                    "One of Asia's largest mosques featuring a pink facade, three marble domes, and two 18-story high minarets.",
                    "Kohefiza, Bhopal, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    23.2625, 77.393, 4.7),

            new Place("shaukat-mahal", "Shaukat Mahal & Sadar Manzil", "Forts & Heritage",
                    "Unique architectural anomaly mixing European Gothic, French Rococo, and Islamic elements in the historic old city.",
                    "Sultania Road, Bhopal, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    23.255, 77.401, 4.3),

            new Place("ratapani-sanctuary", "Ratapani Tiger Reserve & Ginnorgarh Fort", "Wildlife",
                    "Teak-dense tiger reserve with rugged gorges, wild sloth bears, and 13th-century Gond hilltop fortress ruins.",
                    "Obedullaganj, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    22.952, 77.525, 4.7),

            new Place("lower-lake-bhopal", "Lower Lake (Chhoti Jheel) & Pul Pukhta", "Lakes & Rivers",
                    "Historic lake separated from Upper Lake by the Kamla Park overbridge, lined by quiet old-world ghats and boating.",
                    "Jahangirabad, Bhopal, Madhya Pradesh",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    23.242, 77.41, 4.4),

            new Place("gateway-of-india", "Gateway of India", "Monument",
                    "26-meter basalt arch built in 1924 overlooking the Arabian Sea, blending Indo-Saracenic and Muslim styles.",
                    "Colaba, Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1570168007204-dfb528c6958f?auto=format&fit=crop&w=1200&q=85",
                    18.922, 72.8347, 4.7),

            new Place("marine-drive", "Marine Drive (Queen's Necklace)", "Lakes & Rivers",
                    "3.6-kilometer C-shaped coastal boulevard along the Arabian Sea, illuminated at night like a string of pearls.",
                    "South Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1567157577867-05ccb1388e66?auto=format&fit=crop&w=1200&q=85",
                    18.943, 72.823, 4.8),

            new Place("elephanta-caves", "Elephanta Caves", "Forts & Heritage",
                    "Rock-cut cave temples dating from 5th to 7th centuries dedicated to Shiva, featuring the famous 20-ft Trimurti sculpture.",
                    "Gharapuri Island, Mumbai Harbour, Maharashtra",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    18.9633, 72.9315, 4.6),

            new Place("siddhivinayak", "Siddhivinayak Temple", "Temples",
                    "Two-century-old temple dedicated to Lord Ganesha with a gold-plated inner sanctum and centuries of royal patronage.",
                    "Prabhadevi, Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    19.0168, 72.8304, 4.8),

            new Place("kanheri-caves", "Kanheri Caves in Borivali Forest", "Forts & Heritage",
                    "109 Buddhist rock-cut monuments, water cisterns, and prayer halls carved into a basalt ravine from 1st century BC.",
                    "Sanjay Gandhi National Park, Borivali, Mumbai",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    19.2058, 72.9064, 4.7),

            new Place("banganga-tank", "Banganga Ancient Freshwater Tank", "Temples",
                    "Sacred rectangular water tank and temple complex dating back to the 1127 AD Silhara dynasty in Malabar Hill.",
                    "Walkeshwar, Malabar Hill, Mumbai",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    18.945, 72.793, 4.6),

            new Place("sanjay-gandhi-np", "Sanjay Gandhi National Park Safari", "Wildlife",
                    "103 sq km tropical wilderness within Mumbai limits with wild leopards, deer, toy train, and lion safaris.",
                    "Borivali East, Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    19.224, 72.914, 4.6),

            new Place("powai-lake", "Powai Lake Promenade & Birding", "Lakes & Rivers",
                    "Artificial lake built in 1799 nestled between Hiranandani towers and green hills, harboring kingfishers and crocodiles.",
                    "Powai, Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    19.126, 72.905, 4.4),

            new Place("bandra-fort", "Bandra Fort (Castella de Aguada)", "Forts & Heritage",
                    "1640 Portuguese cliffside watchtower overlooking the crashing waves of the Arabian Sea and Bandra-Worli Sea Link.",
                    "Bandstand, Bandra West, Mumbai",
                    "https://images.unsplash.com/photo-1567157577867-05ccb1388e66?auto=format&fit=crop&w=1200&q=85",
                    19.0415, 72.8188, 4.6),

            new Place("gilbert-hill", "Gilbert Hill 66-Million-Year Monolith", "Mountains",
                    "200-foot sheer vertical basalt column monolith formed from molten volcanic lava during the Mesozoic era.",
                    "Andheri West, Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    19.121, 72.839, 4.5),

            new Place("mount-mary", "Mount Mary Basilica", "Monument",
                    "Neo-Gothic Roman Catholic minor basilica perched atop a hillock overlooking the Arabian Sea, founded in 1570.",
                    "Bandra West, Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    19.0468, 72.8228, 4.7),

            new Place("sewri-fort", "Sewri Fort & Flamingo Mudflats", "Wildlife",
                    "1680 British coastal redoubt overlooking mudflats where over 20,000 migratory pink lesser flamingos congregate.",
                    "Sewri, Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    19.0, 72.86, 4.4),

            new Place("karnala-fort", "Karnala Bird Sanctuary & Funnel Hill", "Wildlife",
                    "Sanctuary of 222 bird species surrounding a 12th-century hill fortress crowned with a sheer basalt chimney.",
                    "Panvel, Navi Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    18.889, 73.119, 4.6),

            new Place("global-pagoda", "Global Vipassana Pagoda", "Monument",
                    "Colossal golden dome monument containing the world's largest stone dome built without supporting pillars.",
                    "Gorai, Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    19.2285, 72.8055, 4.8),

            new Place("worli-fort", "Worli Fort & Koliwada Village", "Forts & Heritage",
                    "1675 British sea fort overlooking the Arabian Sea, standing sentinel next to an ancient traditional fishing hamlet.",
                    "Worli Koliwada, Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1567157577867-05ccb1388e66?auto=format&fit=crop&w=1200&q=85",
                    19.023, 72.817, 4.3),

            new Place("aksa-beach", "Aksa & Dana Pani Beach", "Beaches",
                    "Secluded golden sand beach lined with casuarina trees, offering an uncrowded coastal escape in northern Mumbai.",
                    "Malad West, Mumbai, Maharashtra",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    19.176, 72.795, 4.3),

            new Place("shaniwar-wada", "Shaniwar Wada", "Forts & Heritage",
                    "Formidable seven-story fortified palace built in 1732 as the seat of the Peshwa rulers of the Maratha Empire.",
                    "Pune, Maharashtra",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    18.5196, 73.8553, 4.6),

            new Place("aga-khan-palace", "Aga Khan Palace", "Monument",
                    "Majestic Italian-arched palace built in 1892, where Mahatma Gandhi was interned during the Quit India Movement.",
                    "Kalyani Nagar, Pune, Maharashtra",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    18.5524, 73.9015, 4.6),

            new Place("sinhagad-fort", "Sinhagad Fort", "Forts & Heritage",
                    "Steep cliff-girt fortress situated atop a 1,312-meter Sahyadri ridge, famed for Tanaji Malusare's heroic 1670 battle.",
                    "Haveli, Pune, Maharashtra",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    18.3663, 73.7558, 4.8),

            new Place("khadakwasla-dam", "Khadakwasla Dam & Lakeside", "Lakes & Rivers",
                    "Scenic reservoir at the foothills of Sinhagad Fort, famous for fresh corn, pakoras, and cool mountain lake breezes.",
                    "Khadakwasla, Pune, Maharashtra",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    18.435, 73.762, 4.5),

            new Place("parvati-hill", "Parvati Hill & Peshwa Shrines", "Temples",
                    "103 stone steps leading to ancient Peshwa-era temples and a heritage museum with panoramic 360-degree views of Pune.",
                    "Parvati, Pune, Maharashtra",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    18.496, 73.847, 4.6),

            new Place("shinde-chhatri", "Shinde Chhatri Memorial", "Forts & Heritage",
                    "Exquisite 18th-century Anglo-Rajasthani stone cenotaph with intricate orange carvings honoring commander Mahadji Shinde.",
                    "Wanowrie, Pune, Maharashtra",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    18.493, 73.896, 4.5),

            new Place("mulshi-dam", "Mulshi Dam & Tamhini Waterfalls", "Waterfalls",
                    "Emerald dam nestled in the Sahyadri mountains where the road winds through dozens of roaring monsoon waterfalls.",
                    "Mulshi, Pune District, Maharashtra",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    18.52, 73.48, 4.7),

            new Place("panshet-dam", "Panshet Dam & Water Sports", "Adventure",
                    "Scenic lake surrounded by green mountain crests offering kayaking, speed boating, and peaceful camping grounds.",
                    "Velhe, Pune District, Maharashtra",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    18.375, 73.61, 4.5),

            new Place("vetal-tekdi", "Vetal Tekdi Hilltop & ARAI Forest", "Mountains",
                    "Highest natural point in Pune city (2,600 ft) covered with scrub forests, peacocks, quarry lake, and sunrise trails.",
                    "Kothrud / Senapati Bapat Road, Pune",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    18.528, 73.818, 4.7),

            new Place("rajgad-fort", "Rajgad Fort (King of Forts)", "Forts & Heritage",
                    "Legendary capital of Shivaji Maharaj for 26 years featuring the famous zigzagging Suvela Machi and Padmavati Lake.",
                    "Gunjavane, Pune District, Maharashtra",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    18.258, 73.682, 4.9),

            new Place("lohagad-fort", "Lohagad Fort & Vinchukata Spur", "Forts & Heritage",
                    "Formidable 'Iron Fort' perched at 3,389 ft with a scorpion's-tail ridge cliff overlooking Pawna Lake.",
                    "Lonavala, Pune District, Maharashtra",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    18.7, 73.479, 4.7),

            new Place("karla-bhaja-caves", "Karla & Bhaja Rock-Cut Buddhist Caves", "Forts & Heritage",
                    "2nd-century BC Buddhist rock architecture featuring the world's largest vaulted timber-ribbed chaitya hall.",
                    "Malavali, Near Lonavala, Maharashtra",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    18.782, 73.471, 4.7),

            new Place("bedse-caves", "Bedse Caves Secret Monasteries", "Forts & Heritage",
                    "Quiet, peaceful 1st-century Buddhist rock monasteries carved high into steep mountain cliffs, free from crowds.",
                    "Bedse Village, Maval, Pune, Maharashtra",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    18.711, 73.535, 4.5),

            new Place("kasarsai-dam", "Kasarsai Dam & Sunset Boating", "Lakes & Rivers",
                    "Quiet, picturesque lake reservoir tucked behind Hinjawadi hills, offering serene motorboating and sunset vistas.",
                    "Kasarsai, Near Hinjawadi, Pune",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    18.665, 73.695, 4.4),

            new Place("katraj-snake-park", "Rajiv Gandhi Zoological Park & Lake", "Wildlife",
                    "130-acre zoological park featuring a specialized snake park, white tigers, leopard enclosures, and Katraj lake.",
                    "Katraj, Pune, Maharashtra",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    18.452, 73.858, 4.4),

            new Place("pawna-lake", "Pawna Lake & Lakeside Camping", "Lakes & Rivers",
                    "Expansive artificial reservoir surrounded by Lohagad, Visapur, and Tikona forts, renowned for starry night camping.",
                    "Maval, Pune District, Maharashtra",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    18.675, 73.49, 4.6),

            new Place("amber-fort", "Amber Fort & Palace", "Forts & Heritage",
                    "Stunning Rajput-Mughal fort-palace of yellow sandstone and marble perched on Cheel ka Teela above Maota Lake.",
                    "Amer, Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    26.9855, 75.8513, 4.8),

            new Place("hawa-mahal", "Hawa Mahal (Palace of Winds)", "Monument",
                    "Iconic 1799 pink sandstone five-story facade with 953 jharokha honeycomb windows designed for royal women.",
                    "Badi Choupad, Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    26.9239, 75.8267, 4.7),

            new Place("city-palace-jaipur", "City Palace Jaipur", "Monument",
                    "Royal complex of courtyards, gardens, and palaces including Chandra Mahal and Mubarak Mahal, built in 1727.",
                    "Jaleb Chowk, Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    26.9258, 75.8236, 4.7),

            new Place("jal-mahal", "Jal Mahal (Water Palace)", "Lakes & Rivers",
                    "18th-century Rajput red sandstone palace standing serenely in the middle of Man Sagar Lake.",
                    "Amer Road, Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    26.9534, 75.8462, 4.6),

            new Place("panna-meena-kund", "Panna Meena ka Kund Stepwell", "Forts & Heritage",
                    "16th-century architectural marvel with symmetrical criss-cross stone steps, recessed doorways, and octagonal pavilions.",
                    "Amer, Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    26.988, 75.856, 4.7),

            new Place("nahargarh-fort", "Nahargarh Fort & Sunset Point", "Mountains",
                    "Historic fort standing on the edge of the Aravalli hills with legendary sunset views over the entire Pink City.",
                    "Aravalli Hills, Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    26.937, 75.8155, 4.8),

            new Place("jaigarh-fort", "Jaigarh Fort & Jaivana Cannon", "Forts & Heritage",
                    "Mighty hill fortress connected to Amer Fort by subterranean tunnels, housing the world's largest wheeled cannon.",
                    "Amer, Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    26.979, 75.845, 4.6),

            new Place("galta-ji", "Galta Ji (Monkey Temple & Kunds)", "Temples",
                    "Ancient Hindu pilgrimage site in a narrow mountain pass with sacred natural springs filling multi-tiered stone tanks.",
                    "Galtaji, Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    26.916, 75.86, 4.6),

            new Place("albert-hall", "Albert Hall Museum", "Monument",
                    "Oldest museum of Rajasthan, an Indo-Saracenic masterpiece with illuminated domes, Egyptian mummy, and miniature paintings.",
                    "Ram Niwas Garden, Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    26.911, 75.819, 4.7),

            new Place("sisodia-rani-garden", "Sisodia Rani Palace & Garden", "Forts & Heritage",
                    "Tiered terraced Mughal-style garden with painted pavilions depicting Krishna legends, water channels, and fountains.",
                    "Ghat Ki Guni, Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1584551246679-0daf3d275d0f?auto=format&fit=crop&w=1200&q=85",
                    26.885, 75.858, 4.5),

            new Place("chandlai-lake", "Chandlai Lake & Flamingo Habitat", "Wildlife",
                    "Serene freshwater lake 30km from Jaipur, home to thousands of winter migratory flamingos, avocets, and pelicans.",
                    "Chandlai, Tonk Road, Rajasthan",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    26.702, 75.86, 4.6),

            new Place("sambhar-salt-lake", "Sambhar Salt Lake & White Flats", "Lakes & Rivers",
                    "India's largest inland salt lake stretching to the horizon with brilliant white crusts, heritage train, and flamingos.",
                    "Sambhar, Jaipur District, Rajasthan",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    26.905, 75.195, 4.7),

            new Place("chand-baori", "Chand Baori Stepwell, Abhaneri", "Forts & Heritage",
                    "One of the world's deepest and largest stepwells, with 3,500 narrow steps over 13 stories, built in 9th century.",
                    "Abhaneri, Dausa, Rajasthan",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    27.007, 76.606, 4.9),

            new Place("bhangarh-fort", "Bhangarh Fort Ruins", "Adventure",
                    "Fabled 17th-century ruined desert city nestled against Aravalli hills, famous for medieval streets and temple carvings.",
                    "Bhangarh, Alwar, Rajasthan",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    27.0965, 76.2865, 4.6),

            new Place("gaitore-chhatriyan", "Gaitore Ki Chhatriyan", "Forts & Heritage",
                    "Serene valley cenotaphs of the Kachwaha Maharajas carved in pure white marble with delicate domes in Aravalli foothills.",
                    "Kishanpole, Jaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    26.942, 75.828, 4.6),

            new Place("kashi-vishwanath", "Kashi Vishwanath Golden Temple", "Temples",
                    "One of the twelve holiest Jyotirlingas, situated on the sacred Ganga with towering gold-plated spires.",
                    "Varanasi, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    25.3109, 83.0107, 4.9),

            new Place("dashashwamedh-ghat", "Dashashwamedh Ghat Ganga Aarti", "Temples",
                    "The main and most vibrant ghat where priests perform the synchronized choreographed Ganga Aarti with brass lamps.",
                    "Varanasi, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1567157577867-05ccb1388e66?auto=format&fit=crop&w=1200&q=85",
                    25.307, 83.01, 4.8),

            new Place("assi-ghat", "Assi Ghat & Subah-e-Banaras", "Temples",
                    "Southernmost ghat of Varanasi where the river Assi meets the Ganga; famed for sunrise classical music, yoga, and boat rides.",
                    "Assi, Varanasi, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    25.289, 83.006, 4.8),

            new Place("manikarnika-ghat", "Manikarnika Ghat", "Forts & Heritage",
                    "Sacred cremation ghat where sacred fires have burned continuously for thousands of years, granting Moksha.",
                    "Varanasi, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    25.311, 83.014, 4.7),

            new Place("sarnath", "Sarnath Dhamek Stupa & Deer Park", "Monument",
                    "Sacred Buddhist site where Gautama Buddha delivered his first sermon; features the magnificent 5th-century Dhamek Stupa.",
                    "Sarnath, Varanasi, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    25.3811, 83.0242, 4.8),

            new Place("ramnagar-fort", "Ramnagar Fort & Royal Museum", "Forts & Heritage",
                    "18th-century cream-colored sandstone fort on the eastern bank of the Ganga, housing antique vintage cars and weapons.",
                    "Ramnagar, Varanasi, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    25.2678, 83.0253, 4.5),

            new Place("chunar-fort", "Chunar Fort on the Ganga Clifftop", "Forts & Heritage",
                    "Ancient fortress dating back to 56 BC on a rocky spur overlooking the Ganga, steeped in legends of King Vikramaditya.",
                    "Chunar, Mirzapur, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    25.127, 82.876, 4.6),

            new Place("chandraprabha", "Chandra Prabha Wildlife Sanctuary", "Wildlife",
                    "Dense dry deciduous forest sanctuary with picnic gorges, deer trails, and diverse natural wildlife.",
                    "Chandauli, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    24.9667, 83.1833, 4.5),

            new Place("rajdari-devdari", "Rajdari & Devdari Step Waterfalls", "Waterfalls",
                    "Twin forest waterfalls tumbling down huge stepped rock ledges into a pristine natural canyon in Chandraprabha.",
                    "Chandauli District, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    24.992, 83.275, 4.7),

            new Place("bharat-kala-bhavan", "Bharat Kala Bhavan Museum", "Monument",
                    "Renowned archaeological and art museum inside BHU campus, housing ancient terracottas, sculptures, and Mughal miniatures.",
                    "Banaras Hindu University, Varanasi",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    25.267, 82.992, 4.6),

            new Place("tulsi-manas", "Tulsi Manas Temple", "Temples",
                    "White marble temple where poet-saint Goswami Tulsidas wrote the Ramcharitmanas, with walls engraved with verses.",
                    "Durgakund, Varanasi, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    25.295, 83.0005, 4.6),

            new Place("alamgir-mosque", "Alamgir Mosque (Beni Madhav Ka Darera)", "Monument",
                    "17th-century Mughal riverfront mosque built by Aurangzeb, towering high above Panchganga Ghat.",
                    "Panchganga Ghat, Varanasi, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    25.314, 83.018, 4.5),

            new Place("cubbon-park", "Cubbon Park", "Lakes & Rivers",
                    "300-acre lush lung of Bangalore established in 1870, with shaded avenues, bamboo groves, and heritage library.",
                    "Kasturba Road, Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1596178065887-1198b6148b2b?auto=format&fit=crop&w=1200&q=85",
                    12.9763, 77.5929, 4.7),

            new Place("lalbagh", "Lalbagh Botanical Garden", "Lakes & Rivers",
                    "240-acre garden commissioned by Hyder Ali in 1760, famous for its London Crystal Palace glass house and ancient rock.",
                    "Mavalli, Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1584551246679-0daf3d275d0f?auto=format&fit=crop&w=1200&q=85",
                    12.9507, 77.5848, 4.7),

            new Place("bangalore-palace", "Bangalore Palace", "Monument",
                    "Tudor-style royal palace inspired by Windsor Castle with fortified towers, stained glass, and wood carvings.",
                    "Vasanth Nagar, Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    12.9988, 77.5921, 4.6),

            new Place("bannerghatta", "Bannerghatta National Park & Zoo", "Wildlife",
                    "Protected wildlife haven featuring tiger and lion safaris, butterfly park, and rescued elephant corridor.",
                    "Bannerghatta, Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    12.8009, 77.5777, 4.6),

            new Place("nandi-hills", "Nandi Hills Sunrise & Tipu's Drop", "Mountains",
                    "Ancient hill fortress rising 1,478m above sea level with misty cloud-sea sunrises and 1,000-year-old temples.",
                    "Chikkaballapur, Near Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    13.3702, 77.6835, 4.8),

            new Place("turahalli-forest", "Turahalli Forest & Bouldering Park", "Adventure",
                    "Bangalore's last surviving natural wilderness forest with huge granite boulders, peacocks, and cycling tracks.",
                    "Kanakapura Road, Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    12.885, 77.525, 4.5),

            new Place("tk-falls", "Thottikallu (TK) Falls (Swarna Mukhi)", "Waterfalls",
                    "Lush jungle waterfall cascading down steep rocks hidden behind Kanakapura road, ideal for short monsoon hikes.",
                    "Kanakapura Road, Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    12.802, 77.545, 4.4),

            new Place("hesaraghatta-lake", "Hesaraghatta Lake & Grasslands", "Lakes & Rivers",
                    "Sprawling fresh water reservoir surrounded by open savannah grasslands, famed for bird photography and cycling.",
                    "Hesaraghatta, Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    13.148, 77.489, 4.5),

            new Place("manchanabele", "Manchanabele Dam & Savandurga Monolith", "Mountains",
                    "Quiet backwaters of Arkavathi river flanked by Savandurga, one of the largest single-rock monoliths in Asia.",
                    "Magadi, Near Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    12.879, 77.332, 4.6),

            new Place("grover-zampa", "Grover Zampa Foothill Vineyards", "Lakes & Rivers",
                    "Scenic 410-acre wine estate nestled beneath the Nandi Hills, offering guided cellar tours and wine tastings.",
                    "Doddaballapur, Near Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    13.345, 77.542, 4.6),

            new Place("tipu-summer-palace", "Tipu Sultan's Summer Palace", "Forts & Heritage",
                    "Teakwood royal palace completed in 1791 with elaborately carved pillars, cusped arches, and historical museum.",
                    "Chamrajpet, Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    12.959, 77.574, 4.5),

            new Place("sankey-tank", "Sankey Tank Forest Promenade", "Lakes & Rivers",
                    "Man-made lake constructed in 1882 in Malleshwaram with landscaped gardens, peaceful walking trails, and boat club.",
                    "Sadashivanagar, Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    13.008, 77.573, 4.5),

            new Place("devanahalli-fort", "Devanahalli Stone Fort", "Forts & Heritage",
                    "Sprawling 20-acre stone fortress built in 1501, birthplace of Tipu Sultan with preserved ramparts and temples.",
                    "Devanahalli, Near Bengaluru Airport, Karnataka",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    13.248, 77.712, 4.4),

            new Place("ulsoor-lake", "Ulsoor Lake & Islands", "Lakes & Rivers",
                    "Historic lake dotted with green islands created by Kempe Gowda II, popular for evening strolls and boating.",
                    "Ulsoor, Bengaluru, Karnataka",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    12.983, 77.622, 4.4),

            new Place("dudhsagar", "Dudhsagar Waterfalls", "Waterfalls",
                    "Four-tiered 310-meter white water cascade plunging through the Western Ghats jungle on the Mandovi River.",
                    "Sonaulim, Goa",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    15.3144, 74.3143, 4.8),

            new Place("palolem-beach", "Palolem Beach & Crescent Bay", "Beaches",
                    "Scenic semi-circular bay lined with swaying coconut palms, calm turquoise waters, and colorful beach shacks.",
                    "Canacona, South Goa",
                    "https://images.unsplash.com/photo-1512343879784-a960bf40e7f2?auto=format&fit=crop&w=1200&q=85",
                    15.01, 74.0232, 4.8),

            new Place("bom-jesus", "Basilica of Bom Jesus", "Monument",
                    "1605 UNESCO World Heritage baroque church holding the sacred mortal remains of Saint Francis Xavier.",
                    "Old Goa, Goa",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    15.5009, 73.9116, 4.7),

            new Place("fort-aguada", "Fort Aguada & 1864 Lighthouse", "Forts & Heritage",
                    "17th-century Portuguese fortress and four-story lighthouse guarding the confluence of the Mandovi River and sea.",
                    "Sinquerim, Candolim, Goa",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    15.4925, 73.7736, 4.6),

            new Place("chapora-fort", "Chapora Fort & Vagator Bluff", "Forts & Heritage",
                    "Iconic red laterite cliff fort offering sweeping vistas over the Arabian Sea, Ozran cove, and Chapora river mouth.",
                    "Vagator, North Goa",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    15.6058, 73.736, 4.7),

            new Place("cabo-de-rama", "Cabo de Rama Cliff Fort", "Forts & Heritage",
                    "Ancient secluded fortress perched atop a steep coastal cliff in South Goa with breathtaking ocean vistas.",
                    "Canaguinim, South Goa",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    15.088, 73.921, 4.7),

            new Place("fontainhas", "Fontainhas Latin Heritage Quarter", "Forts & Heritage",
                    "Charming historic quarter in Panaji with narrow cobblestone lanes, pastel-colored colonial villas, and art cafes.",
                    "Panaji, Goa",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    15.498, 73.832, 4.7),

            new Place("harvalem-falls", "Harvalem Waterfalls & Arvalem Caves", "Waterfalls",
                    "Picturesque 50-meter waterfall roaring into a green pool next to ancient 6th-century rock-cut Buddhist caves.",
                    "Sanquelim, North Goa",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    15.552, 74.025, 4.5),

            new Place("netravali-lake", "Netravali Bubbling Lake & Sanctuary", "Lakes & Rivers",
                    "Mysterious sacred natural pond where concentric bubbles rise from the clean emerald water upon clapping.",
                    "Netravali, Sanguem, South Goa",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    15.092, 74.215, 4.6),

            new Place("chorla-ghats", "Chorla Ghats Mist Mountain Pass", "Mountains",
                    "Scenic Western Ghats mountain pass on the Goa-Karnataka border loaded with trek routes and wild biodiversity.",
                    "Chorla, Goa-Karnataka Border",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    15.632, 74.225, 4.7),

            new Place("salim-ali-bird", "Salim Ali Bird Sanctuary (Chorão Island)", "Wildlife",
                    "Mangrove estuarine sanctuary accessed by river ferry, home to kingfishers, mudskippers, and flying foxes.",
                    "Chorão Island, Mandovi River, Goa",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    15.512, 73.875, 4.5),

            new Place("butterfly-beach", "Butterfly Beach Secret Lagoon", "Beaches",
                    "Hidden cove in South Goa surrounded by semi-circular hills, reachable only by boat or forest trek.",
                    "Near Palolem, Canacona, South Goa",
                    "https://images.unsplash.com/photo-1512343879784-a960bf40e7f2?auto=format&fit=crop&w=1200&q=85",
                    15.025, 74.008, 4.8),

            new Place("divar-island", "Divar Island Baroque Village", "Forts & Heritage",
                    "Tranquil time-capsule island in the Mandovi River with baroque churches, paddy fields, and heritage Goan homes.",
                    "Divar Island, Mandovi River, Goa",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    15.518, 73.918, 4.6),

            new Place("arambol-lake", "Arambol Sweet Water Lake & Banyan Tree", "Beaches",
                    "Freshwater lagoon fed by natural hot springs located just meters from the ocean waves, beneath cliffside trails.",
                    "Arambol Beach, North Goa",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    15.698, 73.702, 4.7),

            new Place("lake-pichola", "Lake Pichola & Jag Mandir", "Lakes & Rivers",
                    "14th-century artificial freshwater lake with romantic island palaces including Jag Niwas and Jag Mandir.",
                    "Udaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1595815771614-ade9d652a65d?auto=format&fit=crop&w=1200&q=85",
                    24.5764, 73.68, 4.9),

            new Place("city-palace-udaipur", "City Palace Udaipur", "Monument",
                    "Rajasthan's largest royal palace complex overlooking Lake Pichola, built over 400 years with marble courtyards.",
                    "Old City, Udaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    24.5762, 73.6835, 4.8),

            new Place("monsoon-palace", "Sajjangarh (Monsoon Palace)", "Mountains",
                    "High hilltop palatial fort perched atop Bansdara mountain offering legendary sunset views over lakes and Aravalli ranges.",
                    "Sajjangarh, Udaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    24.59, 73.636, 4.7),

            new Place("saheliyon-ki-bari", "Saheliyon-ki-Bari (Courtyard of Maidens)", "Lakes & Rivers",
                    "Historic royal garden designed with lotus pools, marble pavilions, carved elephants, and gravity-powered fountains.",
                    "Saheli Marg, Udaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1584551246679-0daf3d275d0f?auto=format&fit=crop&w=1200&q=85",
                    24.604, 73.686, 4.6),

            new Place("bahubali-hills", "Bahubali Hills & Badi Lake", "Mountains",
                    "Untouched lake surrounded by scenic rocky ridges with a dramatic cliff viewpoint resembling European fiords.",
                    "Badi, Udaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    24.622, 73.618, 4.8),

            new Place("bagore-ki-haveli", "Bagore Ki Haveli & Gangaur Ghat", "Forts & Heritage",
                    "18th-century lakefront mansion with 138 rooms, royal costume museum, and evening Dharohar folk dances.",
                    "Gangaur Ghat Marg, Udaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    24.5795, 73.682, 4.7),

            new Place("dudh-talai", "Dudh Talai Musical Garden & Ropeway", "Lakes & Rivers",
                    "Rock garden and ropeway station offering sunset vistas over Lake Pichola, Jag Mandir, and City Palace.",
                    "Pichola, Udaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    24.568, 73.682, 4.5),

            new Place("shilpgram-udaipur", "Shilpgram Rural Arts Complex", "Monument",
                    "Rural arts and crafts complex depicting traditional tribal mud huts and artisan workshops in the Aravalli foothills.",
                    "Shilpgram, Udaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    24.615, 73.655, 4.6),

            new Place("jaisamand-lake", "Jaisamand (Dhebar) Lake", "Lakes & Rivers",
                    "Second largest artificial freshwater lake in Asia with marble cenotaphs, island sanctuaries, and scenic dam.",
                    "Salumbar Road, Udaipur District, Rajasthan",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    24.242, 73.985, 4.7),

            new Place("kumbhalgarh-fort", "Kumbhalgarh Fort & 36km Great Wall", "Forts & Heritage",
                    "Mighty Mewar fortress boasting the second-longest continuous wall in the world stretching 36 km, birthplace of Maharana Pratap.",
                    "Kumbhalgarh, Rajsamand, Rajasthan",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    25.1528, 73.5872, 4.9),

            new Place("ambrai-ghat", "Ambrai Ghat Promenade", "Lakes & Rivers",
                    "Iconic waterfront ghat directly facing City Palace and Lake Palace, prime spot for romantic night illumination views.",
                    "Chandpole, Udaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1595815771614-ade9d652a65d?auto=format&fit=crop&w=1200&q=85",
                    24.5775, 73.679, 4.8),

            new Place("fateh-sagar", "Fateh Sagar Lake & Nehru Park", "Lakes & Rivers",
                    "Scenic pear-shaped lake with three islands, offering speedboat rides and a solar observatory in the calm blue water.",
                    "Fateh Sagar, Udaipur, Rajasthan",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    24.602, 73.674, 4.7),

            new Place("victoria-memorial", "Victoria Memorial", "Monument",
                    "Large white marble monument built between 1906 and 1921, surrounded by 64 acres of gardens on the Maidan.",
                    "Kolkata, West Bengal",
                    "https://images.unsplash.com/photo-1558431382-27e303142255?auto=format&fit=crop&w=1200&q=85",
                    22.5448, 88.3426, 4.8),

            new Place("howrah-bridge", "Howrah Bridge (Rabindra Setu)", "Monument",
                    "Iconic balanced cantilever bridge over the Hooghly River, constructed in 1943 without a single nut or bolt.",
                    "Howrah, Kolkata, West Bengal",
                    "https://images.unsplash.com/photo-1558431382-27e303142255?auto=format&fit=crop&w=1200&q=85",
                    22.5851, 88.3468, 4.7),

            new Place("dakshineswar", "Dakshineswar Kali Temple", "Temples",
                    "Navaratna-style Hindu temple on the Hooghly River founded in 1855 by Rani Rashmoni, associated with Ramakrishna.",
                    "Dakshineswar, Kolkata, West Bengal",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    22.6531, 88.3576, 4.8),

            new Place("princep-ghat", "Princep Ghat & River Promenade", "Monument",
                    "1843 Greek-Palladian style monument and promenade along the Hooghly river with romantic wooden boat rides.",
                    "Strand Road, Kolkata, West Bengal",
                    "https://images.unsplash.com/photo-1558431382-27e303142255?auto=format&fit=crop&w=1200&q=85",
                    22.556, 88.332, 4.7),

            new Place("marble-palace", "Marble Palace Mansion", "Forts & Heritage",
                    "1835 neoclassical palatial mansion with Victorian statues, Rubens paintings, and private courtyard zoo.",
                    "Muktaram Babu Street, Kolkata, West Bengal",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    22.582, 88.358, 4.6),

            new Place("st-pauls-cathedral", "St. Paul's Cathedral", "Monument",
                    "Gothic revival cathedral with stained glass windows, flying buttresses, and Florentine frescoes, consecrated in 1847.",
                    "Cathedral Road, Kolkata, West Bengal",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    22.544, 88.346, 4.7),

            new Place("botanical-garden", "Botanical Garden & Great Banyan Tree", "Wildlife",
                    "Sprawling 270-acre garden home to the 250-year-old Great Banyan Tree with over 3,300 aerial roots.",
                    "Shibpur, Howrah, West Bengal",
                    "https://images.unsplash.com/photo-1596178065887-1198b6148b2b?auto=format&fit=crop&w=1200&q=85",
                    22.558, 88.295, 4.6),

            new Place("belur-math", "Belur Math", "Temples",
                    "Headquarters of Ramakrishna Math unifying Hindu, Islamic, and Christian architectural motifs on the Hooghly river.",
                    "Belur, Howrah, West Bengal",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    22.632, 88.356, 4.8),

            new Place("kumartuli", "Kumartuli Artisan Potter's District", "Forts & Heritage",
                    "Centuries-old artisanal quarter where master sculptors handcraft clay idols of Goddess Durga for Durga Puja.",
                    "Kumartuli, North Kolkata, West Bengal",
                    "https://images.unsplash.com/photo-1524492412937-b28074a5d7da?auto=format&fit=crop&w=1200&q=85",
                    22.599, 88.368, 4.7),

            new Place("eco-park", "Eco Park (Prakriti Tirtha)", "Lakes & Rivers",
                    "Enormous 480-acre urban park with a 104-acre waterbody lake, replica seven wonders, and kayak boating.",
                    "New Town, Kolkata, West Bengal",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    22.604, 88.468, 4.7),

            new Place("alipore-zoo", "Alipore Zoological Gardens", "Wildlife",
                    "India's oldest formal zoological park established in 1876, home to royal Bengal tigers, rhinos, and giant aldabra tortoises.",
                    "Alipore, Kolkata, West Bengal",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    22.536, 88.332, 4.5),

            new Place("indian-museum", "Indian Museum (Jadu Ghar)", "Monument",
                    "Oldest and largest multipurpose museum in the Asia-Pacific region, founded in 1814 with rare fossils and antiques.",
                    "Jawaharlal Nehru Road, Kolkata, West Bengal",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    22.558, 88.351, 4.6),

            new Place("charminar", "Charminar & Laad Bazaar", "Monument",
                    "1591 square monumental mosque with four 56-meter stucco minarets overlooking historic bangle and pearl bazaars.",
                    "Old City, Hyderabad, Telangana",
                    "https://images.unsplash.com/photo-1572445271230-a78b5944a659?auto=format&fit=crop&w=1200&q=85",
                    17.3616, 78.4747, 4.7),

            new Place("golconda-fort", "Golconda Fort", "Forts & Heritage",
                    "Mighty medieval fortress capital of the Qutb Shahi kingdom with legendary acoustic engineering and diamond mines.",
                    "Ibrahim Bagh, Hyderabad, Telangana",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    17.3833, 78.4011, 4.7),

            new Place("qutb-shahi-tombs", "Qutb Shahi Tombs & Gardens", "Monument",
                    "Grand domed mausoleums set in landscaped gardens honoring the seven rulers of the Qutb Shahi dynasty.",
                    "Ibrahim Bagh, Hyderabad, Telangana",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    17.394, 78.397, 4.6),

            new Place("hussain-sagar", "Hussain Sagar Lake & Monolithic Buddha", "Lakes & Rivers",
                    "Heart-shaped lake built in 1563 featuring a 350-ton, 18-meter tall monolithic white granite Buddha statue on an island.",
                    "Tank Bund Road, Hyderabad, Telangana",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    17.4239, 78.4738, 4.6),

            new Place("chowmahalla-palace", "Chowmahalla Palace", "Forts & Heritage",
                    "18th-century grand palace of the Nizams with opulent Khilwat Durbar Hall, crystal chandeliers, and vintage car collection.",
                    "Motigalli, Hyderabad, Telangana",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    17.358, 78.471, 4.7),

            new Place("durgam-cheruvu", "Durgam Cheruvu Secret Lake & Cable Bridge", "Lakes & Rivers",
                    "Hidden freshwater lake between granite rocks in Hitec City, featuring illuminated cable-stayed suspension bridge.",
                    "Madhapur, Hyderabad, Telangana",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    17.432, 78.385, 4.7),

            new Place("osman-sagar", "Osman Sagar (Gandipet Lake)", "Lakes & Rivers",
                    "Sprawling reservoir constructed in 1920 across River Musi, surrounded by leafy picnic gardens and sunset viewpoints.",
                    "Gandipet, Hyderabad, Telangana",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    17.378, 78.295, 4.5),

            new Place("salar-jung", "Salar Jung Museum", "Monument",
                    "One of the largest individual art collections in the world featuring the Veiled Rebecca and 19th-century musical clock.",
                    "Darulshifa, Hyderabad, Telangana",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    17.371, 78.48, 4.7),

            new Place("kbr-park", "Kasu Brahmananda Reddy (KBR) National Park", "Wildlife",
                    "Dense 390-acre natural jungle oasis in Jubilee Hills with hundreds of peacocks, pangolins, and Chiran Palace.",
                    "Jubilee Hills, Hyderabad, Telangana",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    17.425, 78.423, 4.6),

            new Place("moula-ali-hill", "Moula Ali Hill & Dargah Viewpoint", "Mountains",
                    "Dome-shaped sheer granite hill with 500 stone steps leading to a historic shrine with panoramic aerial city views.",
                    "Moula Ali, Secunderabad, Telangana",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    17.472, 78.568, 4.6),

            new Place("birla-mandir-hyd", "Birla Mandir Hyderabad", "Temples",
                    "Magnificent temple built of 2,000 tons of white Rajasthani marble perched on the 280-ft Naubat Pahad hill overlooking the lake.",
                    "Naubat Pahad, Hyderabad, Telangana",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    17.406, 78.469, 4.8),

            new Place("nehru-zoo-hyd", "Nehru Zoological Park", "Wildlife",
                    "380-acre natural wildlife park with nocturnal animal house, open safari, and Mir Alam Lake migratory bird habitats.",
                    "Bahadurpura, Hyderabad, Telangana",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    17.35, 78.452, 4.5),

            new Place("mahabalipuram", "Mahabalipuram Shore Temple & Rathas", "Monument",
                    "7th-century Pallava coastal monuments including Pancha Rathas and Arjuna's Penance rock bas-reliefs.",
                    "Mahabalipuram, Tamil Nadu",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    12.6269, 80.1927, 4.8),

            new Place("marina-beach", "Marina Beach & Lighthouse", "Beaches",
                    "World's second longest natural urban beach stretching 13 km along the Bay of Bengal with sea-viewing lighthouse.",
                    "Triplicane, Chennai, Tamil Nadu",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    13.05, 80.2824, 4.6),

            new Place("kapaleeshwarar", "Kapaleeshwarar Temple", "Temples",
                    "Dravidian-style temple of Lord Shiva in Mylapore, celebrated for its rainbow-colored 120-ft towering Gopuram.",
                    "Mylapore, Chennai, Tamil Nadu",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    13.0334, 80.2699, 4.8),

            new Place("guindy-national-park", "Guindy National Park & Snake Park", "Wildlife",
                    "Rare national park situated within a metropolitan city, sheltering blackbucks, spotted deer, and jackals in tropical dry evergreen forest.",
                    "Guindy, Chennai, Tamil Nadu",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    13.006, 80.221, 4.5),

            new Place("semmozhi-poonga", "Semmozhi Poonga Botanical Garden", "Lakes & Rivers",
                    "20-acre landscaped botanical garden with over 500 species of rare plants, artificial duck pond, and bonsai court.",
                    "Cathedral Road, Teynampet, Chennai",
                    "https://images.unsplash.com/photo-1584551246679-0daf3d275d0f?auto=format&fit=crop&w=1200&q=85",
                    13.049, 80.251, 4.5),

            new Place("pulicat-lake", "Pulicat Lake Bird Sanctuary", "Wildlife",
                    "Second largest brackish water lagoon in India, home to over 15,000 greater flamingos and painted storks.",
                    "Pulicat, Thiruvallur, Tamil Nadu",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    13.418, 80.32, 4.6),

            new Place("dakshinachitra", "DakshinaChitra Heritage Living Museum", "Forts & Heritage",
                    "Living-history museum with authentic 18th-century transplanted traditional South Indian heritage homes and crafts.",
                    "Muttukadu, ECR, Chennai, Tamil Nadu",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    12.825, 80.242, 4.7),

            new Place("muttukadu-boating", "Muttukadu Backwaters Boat House", "Adventure",
                    "Scenic coastal backwater lake with rowing, speed boating, windsurfing, and water skiing on the East Coast Road.",
                    "Muttukadu, ECR, Chennai, Tamil Nadu",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    12.819, 80.241, 4.4),

            new Place("st-thomas-mount", "St. Thomas Mount Hilltop Church", "Mountains",
                    "Historic hillock where Apostle Thomas lived, offering panoramic views of Chennai skyline and airport runway.",
                    "St. Thomas Mount, Chennai, Tamil Nadu",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    13.003, 80.192, 4.6),

            new Place("covelong-beach", "Covelong (Kovalam) Surf Beach", "Beaches",
                    "Scenic fishing village turned premier surfing destination with sandy point breaks and Dutch fort ruins.",
                    "Covelong, ECR, Tamil Nadu",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    12.792, 80.252, 4.6),

            new Place("san-thome", "San Thome Minor Basilica", "Monument",
                    "16th-century Neo-Gothic cathedral built over the tomb of Saint Thomas, one of only three in the world built over an apostle.",
                    "Santhome, Chennai, Tamil Nadu",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    13.033, 80.278, 4.7),

            new Place("elliots-beach", "Elliot's Beach & Schmidt Memorial", "Beaches",
                    "Calmer, cleaner alternative to Marina beach located in Besant Nagar with seaside cafes and heritage memorial.",
                    "Besant Nagar, Chennai, Tamil Nadu",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    12.999, 80.271, 4.5),

            new Place("sabarmati-ashram", "Sabarmati Ashram (Gandhi Ashram)", "Monument",
                    "Mahatma Gandhi's headquarters from 1917 to 1930 on the quiet banks of the Sabarmati River, birthplace of the Dandi March.",
                    "Ahmedabad, Gujarat",
                    "https://images.unsplash.com/photo-1585136917130-10f76906a208?auto=format&fit=crop&w=1200&q=85",
                    23.0606, 72.58, 4.8),

            new Place("adalaj-stepwell", "Adalaj Stepwell (Rudabai Stepwell)", "Forts & Heritage",
                    "Spectacular 15th-century five-story deep subterranean stepwell with Solanki floral carvings and cool underground galleries.",
                    "Adalaj, Gandhinagar, Gujarat",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    23.1667, 72.58, 4.8),

            new Place("sarkhej-roza", "Sarkhej Roza Architectural Complex", "Forts & Heritage",
                    "Known as the Acropolis of Ahmedabad; serene complex blending Hindu ring-stone carvings with Islamic domes around an ancient lake.",
                    "Sarkhej, Ahmedabad, Gujarat",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    22.977, 72.502, 4.7),

            new Place("sabarmati-riverfront", "Sabarmati Riverfront Promenade", "Lakes & Rivers",
                    "Miles-long manicured waterfront with flower gardens, boat rides, pedestrian walkways, and cycling tracks.",
                    "Sabarmati Riverfront, Ahmedabad, Gujarat",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    23.032, 72.573, 4.7),

            new Place("sidi-saiyyed", "Sidi Saiyyed Mosque & Tree of Life", "Monument",
                    "1573 mosque famed across the globe for its intricate marble lattice-work stone screens representing the Tree of Life.",
                    "Mirzapur, Ahmedabad, Gujarat",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    23.028, 72.582, 4.7),

            new Place("thol-lake", "Thol Lake Bird Sanctuary", "Wildlife",
                    "Tranquil freshwater wetland lake with over 150 species of birds including sarus cranes, flamingos, and pelicans.",
                    "Thol, Mehsana District, Gujarat",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    23.136, 72.408, 4.6),

            new Place("kankaria-lake", "Kankaria Lake & Nagina Wadi", "Lakes & Rivers",
                    "15th-century circular lake with a central island garden palace, toy train, balloon safari, and evening light shows.",
                    "Maninagar, Ahmedabad, Gujarat",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    23.006, 72.602, 4.6),

            new Place("hutheesing-temple", "Hutheesing Jain Temple", "Temples",
                    "1848 white marble temple with 52 intricately carved shrines honoring the Tirthankaras and a grand Manastambha tower.",
                    "Shahibaug, Ahmedabad, Gujarat",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    23.042, 72.593, 4.7),

            new Place("dada-harir-stepwell", "Dada Harir Stepwell", "Forts & Heritage",
                    "Deep 500-year-old stepwell built in 1499 with delicate floral octagonal stone galleries and cool underground chambers.",
                    "Asarwa, Ahmedabad, Gujarat",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    23.054, 72.602, 4.5),

            new Place("science-city", "Gujarat Science City & Aquatic Gallery", "Adventure",
                    "Sprawling interactive science campus with India's largest public aquarium, robotics gallery, and IMAX 3D.",
                    "Science City Road, Ahmedabad, Gujarat",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    23.082, 72.502, 4.7),

            new Place("law-garden", "Law Garden Night Craft Market", "Forts & Heritage",
                    "Lively public garden and evening street bazaar celebrated for traditional Gujarati embroidery, handicrafts, and street food.",
                    "Ellisbridge, Ahmedabad, Gujarat",
                    "https://images.unsplash.com/photo-1524492412937-b28074a5d7da?auto=format&fit=crop&w=1200&q=85",
                    23.024, 72.558, 4.5),

            new Place("modhera-sun-temple", "Modhera Sun Temple & Surya Kund", "Monument",
                    "11th-century Solanki sun temple designed so the equinox sun illuminates the sanctum, fronted by a geometric stepped tank.",
                    "Modhera, Mehsana, Gujarat",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    23.5835, 72.1331, 4.9),

            new Place("golden-temple", "Golden Temple (Sri Harmandir Sahib)", "Temples",
                    "The holiest Gurdwara of Sikhism covered with pure gold foil, surrounded by the sacred Amrit Sarovar pool of nectar.",
                    "Amritsar, Punjab",
                    "https://images.unsplash.com/photo-1514222134-b57cbb8ce073?auto=format&fit=crop&w=1200&q=85",
                    31.62, 74.8765, 4.9),

            new Place("jallianwala-bagh", "Jallianwala Bagh Memorial", "Monument",
                    "Historic public garden and national memorial preserving bullet marks and the martyrs' well from the 1919 massacre.",
                    "Amritsar, Punjab",
                    "https://images.unsplash.com/photo-1585136917130-10f76906a208?auto=format&fit=crop&w=1200&q=85",
                    31.6208, 74.8801, 4.7),

            new Place("wagah-border", "Attari-Wagah Border Ceremony", "Adventure",
                    "Electrifying daily military flag-lowering and retreat ceremony performed with high-stepping choreography by BSF and Rangers.",
                    "Wagah, Amritsar, Punjab",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    31.6047, 74.5728, 4.8),

            new Place("gobindgarh-fort", "Gobindgarh Fort & Heritage Village", "Forts & Heritage",
                    "Historic 18th-century military fort of Maharaja Ranjit Singh with coin museum, warfare shows, and live Punjabi bhangra.",
                    "Old Cantt Road, Amritsar, Punjab",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    31.628, 74.862, 4.6),

            new Place("ram-bagh-amritsar", "Ram Bagh Palace & Gardens", "Forts & Heritage",
                    "Lush Mughal-style gardens housing Maharaja Ranjit Singh's summer palace, weapons, and historical relics.",
                    "Mall Road, Amritsar, Punjab",
                    "https://images.unsplash.com/photo-1584551246679-0daf3d275d0f?auto=format&fit=crop&w=1200&q=85",
                    31.636, 74.882, 4.5),

            new Place("harike-wetland", "Harike Wetland & Bird Sanctuary", "Wildlife",
                    "Largest man-made wetland in Northern India at the confluence of Beas and Sutlej rivers, winter home to rare diving ducks.",
                    "Harike, Tarn Taran, Punjab",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    31.155, 74.952, 4.6),

            new Place("pul-kanjari", "Pul Kanjari Historic Rest Stop", "Forts & Heritage",
                    "Historic 18th-century rest pavilion, pool, and bridge built by Maharaja Ranjit Singh near the Indo-Pak border.",
                    "Attari-Wagah Road, Amritsar, Punjab",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    31.668, 74.685, 4.5),

            new Place("durgiana-temple", "Durgiana Temple (Silver Temple)", "Temples",
                    "Sacred Hindu temple built in the middle of a holy lake, resembling the Golden Temple architecture with carved silver doors.",
                    "Hathi Gate, Amritsar, Punjab",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    31.631, 74.869, 4.7),

            new Place("bara-imambara", "Bara Imambara & Bhool Bhulaiya", "Monument",
                    "Grand 1784 Awadhi monument featuring the world's largest unsupported vaulted hall and an intricate three-dimensional labyrinth.",
                    "Husainabad, Lucknow, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    26.8692, 80.913, 4.8),

            new Place("chota-imambara", "Chota Imambara & Clock Tower", "Monument",
                    "Palace of Lights built in 1838, adorned with Belgian chandeliers, gold domes, and Islamic calligraphy, fronted by clock tower.",
                    "Husainabad, Lucknow, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    26.874, 80.9045, 4.7),

            new Place("rumi-darwaza", "Rumi Darwaza", "Monument",
                    "60-foot soaring Turkish gateway built in 1784 by Nawab Asaf-ud-Daula, the iconic architectural symbol of Awadh.",
                    "Husainabad, Lucknow, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    26.871, 80.9118, 4.7),

            new Place("british-residency", "The British Residency Ruins", "Forts & Heritage",
                    "Haunting ruins of the British colonial residency from the 1857 siege, preserved within tranquil rose gardens.",
                    "Qaiserbagh, Lucknow, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    26.861, 80.927, 4.6),

            new Place("ambedkar-park-lko", "Ambedkar Memorial Park", "Monument",
                    "Monumental red sandstone park featuring colossal elephant columns and stupendous nocturnal lighting along Gomti River.",
                    "Vipul Khand, Gomti Nagar, Lucknow",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    26.848, 80.985, 4.7),

            new Place("gomti-riverfront", "Gomti Riverfront Park & Promenade", "Lakes & Rivers",
                    "Expansive landscaped waterfront promenade along the Gomti River with dancing fountains, cycling tracks, and amphitheatre.",
                    "Gomti Nagar, Lucknow, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    26.855, 80.965, 4.6),

            new Place("la-martiniere", "La Martiniere College (Constantia Palace)", "Forts & Heritage",
                    "Extraordinary 18th-century French chateau castle built by Major General Claude Martin, with gargoyles and underground vaults.",
                    "Martin Purwa, Lucknow, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    26.832, 80.96, 4.7),

            new Place("chattar-manzil", "Chattar Manzil (Umbrella Palace)", "Forts & Heritage",
                    "Indo-Italian riverfront palace crowned with grand umbrella canopies and octagonal subterranean rooms cooled by the river.",
                    "Hazratganj, Lucknow, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    26.857, 80.932, 4.4),

            new Place("kudia-ghat", "Kudia Ghat & Gomti Boating", "Lakes & Rivers",
                    "Serene ancient river ghat on the Gomti River with heritage chhatris, evening paddle boat rides, and temple bells.",
                    "Near Bara Imambara, Lucknow, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    26.876, 80.912, 4.5),

            new Place("dilkusha-kothi", "Dilkusha Kothi Hunting Lodge", "Forts & Heritage",
                    "Ruins of an 1800 English Baroque hunting lodge modeled after Seaton Delaval Hall, nestled in quiet woodlands.",
                    "Dilkusha, Lucknow Cantt, Uttar Pradesh",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    26.828, 80.97, 4.3),

            new Place("jakhu-temple", "Jakhu Temple & Giant Hanuman Statue", "Mountains",
                    "Highest point in Shimla at 8,050 ft, featuring a 108-foot towering vermillion Hanuman statue and ropeway across deodar forests.",
                    "Jakhu Hill, Shimla, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1595815771614-ade9d652a65d?auto=format&fit=crop&w=1200&q=85",
                    31.1011, 77.1852, 4.7),

            new Place("solang-valley", "Solang Valley Adventure Arena", "Adventure",
                    "Side valley at the top of the Kullu Valley famous for paragliding, zorbing, quad biking, and winter ski slopes.",
                    "Solang, Manali, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    32.3167, 77.1578, 4.8),

            new Place("hadimba-temple", "Hadimba Devi Cedar Temple", "Temples",
                    "1553 pagoda-shaped wooden temple built around a natural cave surrounded by towering ancient cedar forests in Manali.",
                    "Dhungri, Manali, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    32.2483, 77.1806, 4.7),

            new Place("chadwick-falls", "Chadwick Falls in Glen Forest", "Waterfalls",
                    "Pristine forest waterfall cascading down 100 meters through deep pine and deodar glades, away from tourists.",
                    "Glen Forest, Shimla, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    31.118, 77.135, 4.5),

            new Place("kufri-park", "Kufri Himalayan Nature Park", "Wildlife",
                    "High mountain park (2,720m) sheltering rare Himalayan monal pheasants, snow leopards, and brown bears.",
                    "Kufri, Shimla, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    31.098, 77.268, 4.6),

            new Place("tara-devi", "Tara Devi Hilltop Temple", "Mountains",
                    "250-year-old temple perched on a forested peak offering 360-degree vistas of Shimla and snowcapped Himalayan ranges.",
                    "Tara Devi, Shimla, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    31.065, 77.135, 4.7),

            new Place("jogini-waterfalls", "Jogini Waterfalls & Apple Orchards", "Waterfalls",
                    "Breathtaking multi-tiered cascade plunging over cliffs into a turquoise pool, reachable via a scenic 3km apple orchard trail.",
                    "Vashisht, Manali, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    32.268, 77.195, 4.8),

            new Place("vashisht-hot-springs", "Vashisht Natural Sulphur Springs", "Temples",
                    "Ancient stone temple complex housing natural hot mineral sulphur water springs with rejuvenating mountain baths.",
                    "Vashisht Village, Manali, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    32.261, 77.188, 4.6),

            new Place("naggar-castle", "Naggar Castle & Roerich Gallery", "Forts & Heritage",
                    "15th-century wood-and-stone Himalayan castle overlooking the Beas River valley and Himalayan peaks.",
                    "Naggar, Kullu Valley, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1564507592333-c60657eea523?auto=format&fit=crop&w=1200&q=85",
                    32.115, 77.172, 4.7),

            new Place("bhagsunag-falls", "Bhagsunag Waterfall & Shiva Cafe", "Waterfalls",
                    "Fresh mountain waterfall cascading over slate rocks behind an ancient Shiva temple in McLeodGanj, leading to Shiva Cafe.",
                    "McLeodGanj, Dharamshala, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    32.248, 76.332, 4.7),

            new Place("kangra-fort", "Kangra Fort & Banganga River Gorge", "Forts & Heritage",
                    "One of the oldest forts in India and largest in the Himalayas with sheer 300-ft cliff ramparts over Banganga River.",
                    "Old Kangra, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?auto=format&fit=crop&w=1200&q=85",
                    32.095, 76.255, 4.7),

            new Place("norbulingka", "Norbulingka Institute & Koi Gardens", "Monument",
                    "Preservation center for traditional Tibetan arts, woodwork, and thangkas amidst tranquil Japanese-style water gardens.",
                    "Sidhpur, Dharamshala, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    32.185, 76.345, 4.8),

            new Place("rohtang-pass", "Rohtang Pass (13,058 ft)", "Mountains",
                    "High mountain pass connecting Kullu Valley with Lahaul and Spiti, offering summer snow fields and glaciated vistas.",
                    "Manali-Leh Highway, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    32.371, 77.246, 4.8),

            new Place("triund-trail", "Triund Alpine Ridge Base", "Mountains",
                    "Crown jewel of Dharamshala, offering spectacular close-up views of the moonlit Dhauladhar range and Kangra valley.",
                    "Dharamkot, McLeodGanj, Himachal Pradesh",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    32.259, 76.352, 4.9),

            new Place("lakshman-jhula", "Lakshman Jhula & Parmarth Niketan", "Temples",
                    "Historic iron suspension bridge over the sacred emerald Ganga in Rishikesh, surrounded by ashrams and evening aarti.",
                    "Rishikesh, Uttarakhand",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    30.1245, 78.3278, 4.8),

            new Place("har-ki-pauri", "Har Ki Pauri & Ganga Aarti", "Temples",
                    "Sacred ghat where the Ganga enters the Indo-Gangetic plains, world-famous for its evening floating oil lamp Maha Aarti.",
                    "Haridwar, Uttarakhand",
                    "https://images.unsplash.com/photo-1621847468516-1ed5d0df56fe?auto=format&fit=crop&w=1200&q=85",
                    29.9572, 78.1724, 4.9),

            new Place("neer-garh-falls", "Neer Garh Waterfall Pools", "Waterfalls",
                    "Multi-tiered emerald forest waterfall with natural wading rock pools hidden in the dense Rishikesh mountain foothills.",
                    "Rishikesh, Uttarakhand",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    30.145, 78.342, 4.7),

            new Place("beatles-ashram", "The Beatles Ashram (Chaurasi Kutia)", "Monument",
                    "Forest meditation ashram on the Ganga where The Beatles wrote the White Album in 1968, filled with stone dome caves and murals.",
                    "Swarg Ashram, Rishikesh, Uttarakhand",
                    "https://images.unsplash.com/photo-1548013146-72479768bada?auto=format&fit=crop&w=1200&q=85",
                    30.112, 78.318, 4.7),

            new Place("vashistha-cave", "Vashistha Cave (Vashistha Gufa)", "Temples",
                    "Quiet natural cave on the white sand banks of the Ganga where sage Vashistha meditated 3,000 years ago.",
                    "Rishikesh-Badrinath Highway, Uttarakhand",
                    "https://images.unsplash.com/photo-1598890777032-bde835ba27c2?auto=format&fit=crop&w=1200&q=85",
                    30.198, 78.412, 4.8),

            new Place("kempty-falls", "Kempty Falls & Mountain Gorge", "Waterfalls",
                    "Famous mountain waterfall cascading down 40 feet into a natural rock pool surrounded by towering Mussoorie cliffs.",
                    "Mussoorie, Uttarakhand",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    30.485, 78.045, 4.5),

            new Place("george-everest", "George Everest Peak & Ridge Estate", "Mountains",
                    "Panoramic mountain ridge home of Sir George Everest offering 360-degree vistas of the snow-capped Himalayas and Doon Valley.",
                    "Mussoorie, Uttarakhand",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    30.458, 78.024, 4.8),

            new Place("robbers-cave", "Robber's Cave (Guchhupani Gorge)", "Adventure",
                    "Natural river cave formation where cold mountain streams flow inside a narrow 600-meter limestone canyon.",
                    "Dehradun, Uttarakhand",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    30.378, 78.062, 4.6),

            new Place("sahastradhara", "Sahastradhara Sulphur Falls", "Waterfalls",
                    "Thousand-fold sulfur spring waterfall cascading over limestone stalactites, known for its therapeutic waters.",
                    "Dehradun, Uttarakhand",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    30.385, 78.132, 4.4),

            new Place("mindrolling", "Mindrolling Monastery & Great Stupa", "Temples",
                    "One of the largest Tibetan Buddhist centers in India featuring a 185-foot Great Stupa and peaceful landscaped gardens.",
                    "Clement Town, Dehradun, Uttarakhand",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    30.261, 78.008, 4.8),

            new Place("triveni-ghat", "Triveni Ghat & Maha Aarti", "Temples",
                    "The biggest ghat in Rishikesh at the confluence of Ganga, Yamuna, and Saraswati; captivating evening river Aarti.",
                    "Mayakund, Rishikesh, Uttarakhand",
                    "https://images.unsplash.com/photo-1567157577867-05ccb1388e66?auto=format&fit=crop&w=1200&q=85",
                    30.106, 78.298, 4.8),

            new Place("dhanaulti-eco-park", "Dhanaulti Eco Park Deodar Ridge", "Mountains",
                    "Peaceful deodar forest sanctuary at 2,286m altitude with nature trails, swings, and views of the Garhwal peaks.",
                    "Dhanaulti, Near Mussoorie, Uttarakhand",
                    "https://images.unsplash.com/photo-1596178065887-1198b6148b2b?auto=format&fit=crop&w=1200&q=85",
                    30.452, 78.232, 4.6),

            new Place("alleppey-backwaters", "Alleppey Backwaters & Houseboat Cruise", "Lakes & Rivers",
                    "Vast network of interconnected canals, lagoons, and lakes fringed by palms and emerald paddy fields in Kerala.",
                    "Alappuzha, Kerala",
                    "https://images.unsplash.com/photo-1602216056096-3b40cc0c9944?auto=format&fit=crop&w=1200&q=85",
                    9.4981, 76.3388, 4.9),

            new Place("chinese-fishing-nets", "Fort Kochi Chinese Fishing Nets", "Monument",
                    "Fixed shore-operated lift nets introduced by Chinese explorer Zheng He in the 14th century, lining Fort Kochi beach.",
                    "Fort Kochi, Kochi, Kerala",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    9.9678, 76.2427, 4.6),

            new Place("mattancherry-palace", "Mattancherry Dutch Palace & Jew Town", "Forts & Heritage",
                    "1555 palace built by Portuguese featuring intricate Hindu murals depicting Ramayana scenes and 400-year-old Paradesi Synagogue.",
                    "Mattancherry, Kochi, Kerala",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    9.958, 76.259, 4.6),

            new Place("marari-beach", "Marari Beach & Palm Groves", "Beaches",
                    "Unspoiled, quiet white-sand fishermen's beach fringed by endless coconut palm groves, 11km from Alleppey.",
                    "Mararikulam, Alappuzha, Kerala",
                    "https://images.unsplash.com/photo-1512343879784-a960bf40e7f2?auto=format&fit=crop&w=1200&q=85",
                    9.595, 76.299, 4.7),

            new Place("eravikulam", "Eravikulam National Park & Anamudi", "Wildlife",
                    "Munnar's mist-covered sanctuary home to the endangered Nilgiri Tahr and South India's highest peak Anamudi (2,695m).",
                    "Munnar, Idukki District, Kerala",
                    "https://images.unsplash.com/photo-1516426122078-c23e76319801?auto=format&fit=crop&w=1200&q=85",
                    10.198, 77.065, 4.8),

            new Place("mattupetty-dam", "Mattupetty Dam & Echo Point", "Lakes & Rivers",
                    "High-altitude mountain dam lake at 1,700m famous for natural voice echoes, speedboats, and wild elephant sightings.",
                    "Munnar, Idukki District, Kerala",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    10.105, 77.124, 4.6),

            new Place("top-station", "Top Station Munnar Cloud Viewpoint", "Mountains",
                    "Highest point on the Munnar-Kodaikanal boundary (1,880m) offering panoramic vistas over the Western Ghats and Tamil Nadu plains.",
                    "Munnar, Idukki District, Kerala",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    10.125, 77.242, 4.8),

            new Place("attukal-waterfalls", "Attukal Waterfalls in Tea Hills", "Waterfalls",
                    "Cascading waterfall nestled between jungle cliffs and emerald rolling tea plantations, ideal for scenic trekking.",
                    "Pallivasal, Munnar, Kerala",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    10.052, 77.042, 4.7),

            new Place("punnamada-lake", "Punnamada Lake & Snake Boat Pavilion", "Lakes & Rivers",
                    "Expansive backwater lake where the world-renowned annual Nehru Trophy Snake Boat Race takes place.",
                    "Alappuzha, Kerala",
                    "https://images.unsplash.com/photo-1602216056096-3b40cc0c9944?auto=format&fit=crop&w=1200&q=85",
                    9.518, 76.356, 4.6),

            new Place("marayoor-forests", "Marayoor Sandalwood Forests & Dolmens", "Forts & Heritage",
                    "Only natural sandalwood forest in Kerala, surrounded by 10,000-year-old Stone Age megalithic burial dolmens (Muniyaras).",
                    "Marayoor, Idukki District, Kerala",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    10.282, 77.162, 4.7),

            new Place("cheeyappara-falls", "Cheeyappara & Valara Waterfalls", "Waterfalls",
                    "Magnificent seven-step cascade plunging down rocky bluffs on the Kochi-Madurai highway amidst thick forest.",
                    "Near Adimali, Idukki, Kerala",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    10.025, 76.892, 4.6),

            new Place("athirappilly-falls", "Athirappilly 'Niagara of India' Falls", "Waterfalls",
                    "80-foot wide thundering cascade on the Chalakudy River, the largest waterfall in Kerala, surrounded by Western Ghats jungle.",
                    "Chalakudy, Thrissur District, Kerala",
                    "https://images.unsplash.com/photo-1432405972618-c60b0225b8f9?auto=format&fit=crop&w=1200&q=85",
                    10.2851, 76.5698, 4.9),

            new Place("dal-lake", "Dal Lake & Shikara Floating Gardens", "Lakes & Rivers",
                    "Jewel in the crown of Kashmir, famed for floating vegetable gardens, wooden carved houseboats, and morning shikaras.",
                    "Srinagar, Jammu & Kashmir",
                    "https://images.unsplash.com/photo-1595815771614-ade9d652a65d?auto=format&fit=crop&w=1200&q=85",
                    34.113, 74.87, 4.9),

            new Place("shalimar-bagh", "Shalimar Bagh Mughal Gardens", "Forts & Heritage",
                    "Mughal garden built by Emperor Jahangir in 1619 for his wife Nur Jahan, with terraced watercourses and chinar trees.",
                    "Srinagar, Jammu & Kashmir",
                    "https://images.unsplash.com/photo-1584551246679-0daf3d275d0f?auto=format&fit=crop&w=1200&q=85",
                    34.15, 74.872, 4.8),

            new Place("gulmarg-gondola", "Gulmarg Meadow of Flowers & Gondola", "Mountains",
                    "High mountain resort at 8,694 ft with world's second-highest operating cable car reaching Apharwat Peak at 13,780 ft.",
                    "Gulmarg, Baramulla, Jammu & Kashmir",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    34.0484, 74.3805, 4.9),

            new Place("pahalgam-betaab", "Pahalgam & Betaab Valley", "Lakes & Rivers",
                    "Verdant valley surrounded by snow-dusted pine mountains and the rushing Lidder River, gateway to Amarnath.",
                    "Pahalgam, Anantnag, Jammu & Kashmir",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    34.015, 75.192, 4.8),

            new Place("leh-palace", "Leh Palace & Tsemo Gompa", "Forts & Heritage",
                    "17th-century nine-story Tibetan royal palace overlooking the bazaar of Leh, crowned with Tsemo Buddhist monastery.",
                    "Leh, Ladakh",
                    "https://images.unsplash.com/photo-1587474260584-136574528ed5?auto=format&fit=crop&w=1200&q=85",
                    34.165, 77.585, 4.8),

            new Place("pangong-tso", "Pangong Tso Alpine Lake", "Lakes & Rivers",
                    "High-altitude endorheic lake at 14,270 ft extending 134 km from India into Tibet, shifting colors from azure to cobalt blue.",
                    "Changthang, Leh, Ladakh",
                    "https://images.unsplash.com/photo-1507525428034-b723cf961d3e?auto=format&fit=crop&w=1200&q=85",
                    33.7595, 78.6674, 4.9),

            new Place("nubra-valley", "Nubra Valley & Diskit Monastery", "Mountains",
                    "High-altitude cold desert valley with double-humped Bactrian camels, white sand dunes, and 106-ft Maitreya Buddha.",
                    "Diskit, Nubra, Ladakh",
                    "https://images.unsplash.com/photo-1464822759023-fed622ff2c3b?auto=format&fit=crop&w=1200&q=85",
                    34.542, 77.562, 4.9),

            new Place("thiksey-monastery", "Thiksey Monastery (Mini Potala)", "Temples",
                    "Twelve-story whitewashed gompa complex resembling Tibet's Potala Palace, housing a 49-foot statue of Maitreya Buddha.",
                    "Thiksey, Leh, Ladakh",
                    "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?auto=format&fit=crop&w=1200&q=85",
                    34.058, 77.668, 4.8)
    ));

    public static List<Place> all() {
        return ALL_PLACES;
    }

    public static List<Place> featured() {
        return ALL_PLACES.stream().limit(6).toList();
    }

    /**
     * Finds tourist places sorted strictly by proximity to user's location.
     * Guarantees that the nearest places to the user's city/coordinates appear first,
     * surfacing both major landmarks and hidden local gems!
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

                if (!inRadius.isEmpty()) {
                    return inRadius;
                }
                // Fallback: If no places within narrow radius, show the 8 closest destinations!
                return sortedByDistance.stream().limit(8).toList();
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

    /**
     * Finds nearby destinations by combining curated places with deep cloud searches cached in memory.
     */
    public static List<Place> findNearbyWithCloud(Double userLat, Double userLon, double radiusKm, String category, String query, CloudPlaceService cloudService) {
        // Curated matches strictly matching category & query
        List<Place> curatedFiltered = ALL_PLACES.stream()
                .filter(p -> matchesFilters(p, category, query))
                .map(p -> userLat != null && userLon != null ? p.withDistance(userLat, userLon) : p)
                .toList();

        if (userLat == null || userLon == null) {
            return curatedFiltered.stream()
                    .sorted((a, b) -> Double.compare(
                            b.rating() != null ? b.rating() : 0,
                            a.rating() != null ? a.rating() : 0
                    ))
                    .toList();
        }

        List<Place> merged = new ArrayList<>();
        Set<String> seenNames = new HashSet<>();

        // 1. Add curated places within radiusKm
        for (Place p : curatedFiltered) {
            if (radiusKm <= 0 || radiusKm >= 20000.0 || (p.distanceKm() != null && p.distanceKm() <= radiusKm)) {
                merged.add(p);
                seenNames.add(p.name().toLowerCase().trim());
            }
        }

        // 2. Fetch deep places from Cloud (cached in memory) & apply same category/query/radius filters
        if (cloudService != null) {
            try {
                List<Place> cloudPlaces = cloudService.fetchDeepPlacesFromCloud(userLat, userLon, radiusKm);
                if (cloudPlaces != null && !cloudPlaces.isEmpty()) {
                    for (Place cp : cloudPlaces) {
                        Place withExactDist = cp.withDistance(userLat, userLon);
                        if (!matchesFilters(withExactDist, category, query)) {
                            continue;
                        }
                        if (radiusKm <= 0 || radiusKm >= 20000.0 || (withExactDist.distanceKm() != null && withExactDist.distanceKm() <= radiusKm)) {
                            String normName = withExactDist.name().toLowerCase().trim();
                            if (seenNames.add(normName)) {
                                merged.add(withExactDist);
                            }
                        }
                    }
                }
            } catch (Exception ignored) {}
        }

        // 3. Fallback: if nothing exists within a narrow radius (e.g. offline), show closest 8 matching curated places
        if (merged.isEmpty() && !curatedFiltered.isEmpty()) {
            return curatedFiltered.stream()
                    .sorted((a, b) -> Double.compare(
                            a.distanceKm() != null ? a.distanceKm() : Double.MAX_VALUE,
                            b.distanceKm() != null ? b.distanceKm() : Double.MAX_VALUE
                    ))
                    .limit(8)
                    .toList();
        }

        merged.sort((a, b) -> {
            double da = a.distanceKm() != null ? a.distanceKm() : Double.MAX_VALUE;
            double db = b.distanceKm() != null ? b.distanceKm() : Double.MAX_VALUE;
            return Double.compare(da, db);
        });
        return merged;
    }

    private static boolean matchesFilters(Place p, String category, String search) {
        if (category != null && !category.isBlank() && !category.equalsIgnoreCase("All")) {
            if (!p.category().equalsIgnoreCase(category)) {
                return false;
            }
        }
        if (search != null && !search.isBlank()) {
            String q = search.toLowerCase().trim();
            boolean matchName = p.name().toLowerCase().contains(q);
            boolean matchLoc = p.location().toLowerCase().contains(q);
            boolean matchDesc = p.description().toLowerCase().contains(q);
            boolean matchCat = p.category().toLowerCase().contains(q);
            if (!matchName && !matchLoc && !matchDesc && !matchCat) {
                return false;
            }
        }
        return true;
    }

    public static Place addPlace(Place place) {
        ALL_PLACES.add(place);
        return place;
    }

    public static Place updatePlace(String id, Place updated) {
        for (int i = 0; i < ALL_PLACES.size(); i++) {
            if (ALL_PLACES.get(i).id().equalsIgnoreCase(id)) {
                ALL_PLACES.set(i, updated);
                return updated;
            }
        }
        ALL_PLACES.add(updated);
        return updated;
    }

    public static boolean deletePlace(String id) {
        return ALL_PLACES.removeIf(p -> p.id().equalsIgnoreCase(id));
    }
}
