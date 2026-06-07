import java.util.*;

public class ArmorDatabase {

    // Shorthand agar baris data lebih pendek
    private static ArmorPiece p(String name, ArmorPiece.Slot slot, int def, int hr,
                                 Map<String, Integer> skills, List<Material> mats, ArmorPiece.Rarity r) {
        return new ArmorPiece(name, slot, def, hr, skills, mats, r);
    }
    private static Material m(String n, double cost, double sc) { return new Material(n, cost, sc); }

    public static List<ArmorPiece> getHeadPieces() { return List.of(
        // Lance
        p("Diablos Helm X",  ArmorPiece.Slot.HEAD, 84,  40, Map.of("Guard", 2, "Attack Boost", 1),  List.of(m("Diablos Carapace+", 600, 2.5), m("Diablos Horn+", 2000, 5.0)),   ArmorPiece.Rarity.UNCOMMON),
        p("Ukanlos Helm",    ArmorPiece.Slot.HEAD, 110, 70, Map.of("Guard", 3, "Guard Up", 1),       List.of(m("Ukanlos Scale+", 1500, 4.0),   m("Ukanlos Claw+", 3500, 7.5)),   ArmorPiece.Rarity.VERY_RARE),
        p("Basarios Helm X", ArmorPiece.Slot.HEAD, 76,  35, Map.of("Guard", 1, "Guard Up", 1),       List.of(m("Basarios Scale+", 400, 2.0),   m("Basarios Carapace", 800, 3.5)),ArmorPiece.Rarity.COMMON),
        // Bow
        p("Mizutsune Helm X",ArmorPiece.Slot.HEAD, 78,  40, Map.of("Constitution", 2, "Critical Eye", 1),    List.of(m("Mizutsune Scale+", 500, 2.0), m("Mizutsune Fin+", 1200, 5.0)),  ArmorPiece.Rarity.UNCOMMON),
        p("Rathalos Helm X", ArmorPiece.Slot.HEAD, 82,  40, Map.of("Weakness Exploit", 2, "Critical Eye", 1), List.of(m("Rathalos Scale+", 600, 2.0),  m("Rathalos Ruby", 4000, 9.0)),   ArmorPiece.Rarity.UNCOMMON),
        p("Malzeno Helm",    ArmorPiece.Slot.HEAD, 120, 100,Map.of("Weakness Exploit", 1, "Critical Eye", 2), List.of(m("Malzeno Scale", 2000, 3.0),   m("Malzeno Bloodstone", 8000, 10.0)),ArmorPiece.Rarity.LEGENDARY)
    );}

    public static List<ArmorPiece> getChestPieces() { return List.of(
        // Lance
        p("Barroth Mail X",  ArmorPiece.Slot.CHEST, 80,  40,  Map.of("Guard", 2, "Defense Boost", 2),     List.of(m("Barroth Carapace+", 500, 2.0),  m("Barroth Claw+", 1000, 4.0)),     ArmorPiece.Rarity.UNCOMMON),
        p("Diablos Mail X",  ArmorPiece.Slot.CHEST, 86,  40,  Map.of("Guard", 1, "Offensive Guard", 2),   List.of(m("Diablos Carapace+", 600, 2.5),  m("Diablos Tailcase+", 2500, 6.0)), ArmorPiece.Rarity.UNCOMMON),
        p("Gaismagorm Mail", ArmorPiece.Slot.CHEST, 122, 100, Map.of("Offensive Guard", 2, "Attack Boost", 2), List.of(m("Gaismagorm Cortex", 5500, 8.0), m("Abyssal Dragonsphire", 10000, 10.0)), ArmorPiece.Rarity.LEGENDARY),
        // Bow
        p("Mizutsune Mail X",ArmorPiece.Slot.CHEST, 80,  40,  Map.of("Constitution", 2, "Bow Charge Plus", 1),  List.of(m("Mizutsune Scale+", 500, 2.0), m("Mizutsune Water Sac+", 1500, 5.0)), ArmorPiece.Rarity.UNCOMMON),
        p("Narwa Mail X",    ArmorPiece.Slot.CHEST, 88,  50,  Map.of("Weakness Exploit", 2, "Bow Charge Plus", 1), List.of(m("Narwa Scale+", 800, 2.5),  m("Narwa Dragonbell", 5000, 8.5)),   ArmorPiece.Rarity.VERY_RARE),
        p("Malzeno Mail",    ArmorPiece.Slot.CHEST, 128, 100, Map.of("Weakness Exploit", 2, "Spread/Power Shots", 1), List.of(m("Malzeno Carapace", 4000, 6.5), m("Malzeno Bloodstone", 8000, 10.0)), ArmorPiece.Rarity.LEGENDARY)
    );}

    public static List<ArmorPiece> getArmPieces() { return List.of(
        // Lance
        p("Barioth Vambraces X", ArmorPiece.Slot.ARMS, 80,  40, Map.of("Guard Up", 2, "Guard", 1),          List.of(m("Barioth Spike+", 1200, 4.5),   m("Barioth Pelt+", 900, 3.5)),    ArmorPiece.Rarity.UNCOMMON),
        p("Diablos Vambraces X", ArmorPiece.Slot.ARMS, 84,  40, Map.of("Offensive Guard", 2, "Attack Boost", 1), List.of(m("Diablos Carapace+", 600, 2.5), m("Diablos Fang+", 3000, 7.0)),  ArmorPiece.Rarity.UNCOMMON),
        p("Ukanlos Braces",      ArmorPiece.Slot.ARMS, 108, 70, Map.of("Guard Up", 2, "Defense Boost", 2),   List.of(m("Ukanlos Scale+", 1500, 4.0),   m("Ukanlos Pallium", 8000, 9.5)), ArmorPiece.Rarity.VERY_RARE),
        // Bow
        p("Teostra Braces X",    ArmorPiece.Slot.ARMS, 84,  50, Map.of("Critical Boost", 2, "Weakness Exploit", 1), List.of(m("Teostra Carapace", 1500, 4.5), m("Teostra Mane", 3000, 7.0)),  ArmorPiece.Rarity.VERY_RARE),
        p("Rajang Vambraces X",  ArmorPiece.Slot.ARMS, 86,  50, Map.of("Attack Boost", 3, "Weakness Exploit", 1),   List.of(m("Rajang Pelt+", 1200, 4.0),    m("Rajang Tail", 5000, 9.5)),     ArmorPiece.Rarity.VERY_RARE),
        p("Seregios Vambraces X",ArmorPiece.Slot.ARMS, 82,  40, Map.of("Spread/Power Shots", 2, "Constitution", 1), List.of(m("Seregios Scale+", 700, 2.5),  m("Seregios Spike", 2000, 6.0)), ArmorPiece.Rarity.UNCOMMON)
    );}

    public static List<ArmorPiece> getWaistPieces() { return List.of(
        // Lance
        p("Barroth Coil X",  ArmorPiece.Slot.WAIST, 80,  40, Map.of("Guard", 2, "Attack Boost", 1),       List.of(m("Barroth Carapace+", 500, 2.0),  m("Barroth Ridge+", 1500, 5.0)),    ArmorPiece.Rarity.UNCOMMON),
        p("Diablos Coil X",  ArmorPiece.Slot.WAIST, 84,  40, Map.of("Offensive Guard", 1, "Guard", 1),     List.of(m("Diablos Carapace+", 600, 2.5),  m("Diablos Marrow", 4000, 8.0)),    ArmorPiece.Rarity.UNCOMMON),
        p("Ukanlos Coil",    ArmorPiece.Slot.WAIST, 106, 70, Map.of("Guard Up", 1, "Guard", 2),            List.of(m("Ukanlos Scale+", 1500, 4.0),    m("Ukanlos Sapphire", 6000, 9.0)),  ArmorPiece.Rarity.VERY_RARE),
        // Bow
        p("Chameleos Coil X",ArmorPiece.Slot.WAIST, 84,  50, Map.of("Weakness Exploit", 2, "Constitution", 1), List.of(m("Chameleos Scale+", 1200, 3.0), m("Chameleos Gem", 6000, 9.5)),   ArmorPiece.Rarity.VERY_RARE),
        p("Ibushi Coil X",   ArmorPiece.Slot.WAIST, 86,  50, Map.of("Constitution", 2, "Critical Eye", 1), List.of(m("Ibushi Scale+", 900, 2.5),      m("Azure Elder Dragon Blood", 4000, 8.0)), ArmorPiece.Rarity.VERY_RARE),
        p("Nargacuga Coil X",ArmorPiece.Slot.WAIST, 80,  40, Map.of("Critical Eye", 2, "Spread/Power Shots", 1), List.of(m("Nargacuga Scale+", 550, 2.0), m("Nargacuga Lash", 2000, 6.5)), ArmorPiece.Rarity.UNCOMMON)
    );}

    public static List<ArmorPiece> getLegPieces() { return List.of(
        // Lance
        p("Barroth Greaves X", ArmorPiece.Slot.LEGS, 80,  40,  Map.of("Guard", 1, "Defense Boost", 2),             List.of(m("Barroth Carapace+", 500, 2.0), m("Barroth Scalp+", 2000, 6.0)),     ArmorPiece.Rarity.UNCOMMON),
        p("Diablos Greaves X", ArmorPiece.Slot.LEGS, 84,  40,  Map.of("Offensive Guard", 2, "Guard", 1),            List.of(m("Diablos Carapace+", 600, 2.5), m("Diablos Tailcase+", 2500, 6.0)), ArmorPiece.Rarity.UNCOMMON),
        p("Ukanlos Greaves",   ArmorPiece.Slot.LEGS, 108, 70,  Map.of("Guard Up", 1, "Offensive Guard", 1, "Guard", 1), List.of(m("Ukanlos Scale+", 1500, 4.0),  m("Ukanlos Claw+", 3500, 7.5)),   ArmorPiece.Rarity.VERY_RARE),
        // Bow
        p("Zinogre Greaves X", ArmorPiece.Slot.LEGS, 84,  40,  Map.of("Weakness Exploit", 2, "Critical Eye", 1),       List.of(m("Zinogre Scale+", 600, 2.0),   m("Zinogre Skymerald", 5000, 9.0)),  ArmorPiece.Rarity.UNCOMMON),
        p("Seregios Greaves X",ArmorPiece.Slot.LEGS, 82,  40,  Map.of("Spread/Power Shots", 2, "Constitution", 1),     List.of(m("Seregios Scale+", 700, 2.5),  m("Seregios Tailedge", 3500, 7.0)), ArmorPiece.Rarity.UNCOMMON),
        p("Malzeno Greaves",   ArmorPiece.Slot.LEGS, 120, 100, Map.of("Weakness Exploit", 1, "Spread/Power Shots", 1, "Critical Eye", 1), List.of(m("Malzeno Tail", 5000, 7.5), m("Malzeno Bloodstone", 8000, 10.0)), ArmorPiece.Rarity.LEGENDARY)
    );}

    public static List<List<ArmorPiece>> getAllPiecesBySlot() {
        return List.of(getHeadPieces(), getChestPieces(), getArmPieces(), getWaistPieces(), getLegPieces());
    }

    public static Map<String, Integer> getWeaponSkillRequirements(String weapon) {
        return switch (weapon.toLowerCase()) {
            case "lance" -> Map.of("Guard", 3, "Guard Up", 1, "Offensive Guard", 2, "Attack Boost", 2);
            case "bow"   -> Map.of("Constitution", 2, "Weakness Exploit", 3, "Spread/Power Shots", 2, "Critical Eye", 2);
            default      -> Map.of("Attack Boost", 3, "Weakness Exploit", 3);
        };
    }
}
