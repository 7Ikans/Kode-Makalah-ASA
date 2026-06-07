import java.util.*;

// Material digabung di sini karena hanya dipakai oleh ArmorPiece
class Material {
    final String name;
    final double baseCost, scarcity;
    Material(String name, double baseCost, double scarcity) {
        this.name = name; this.baseCost = baseCost; this.scarcity = scarcity;
    }
}

public class ArmorPiece {
    public enum Slot   { HEAD, CHEST, ARMS, WAIST, LEGS }
    public enum Rarity { COMMON(1.0), UNCOMMON(1.5), RARE(2.5), VERY_RARE(4.0), LEGENDARY(6.0);
        public final double costMult;
        Rarity(double m) { costMult = m; }
    }

    public final String name;
    public final Slot slot;
    public final int defense, hrReq;
    public final Map<String, Integer> skills;
    public final double materialCost;

    public ArmorPiece(String name, Slot slot, int defense, int hrReq,
                      Map<String, Integer> skills, List<Material> mats, Rarity rarity) {
        this.name = name; this.slot = slot;
        this.defense = defense; this.hrReq = hrReq; this.skills = skills;
        this.materialCost = mats.stream().mapToDouble(m -> m.baseCost * m.scarcity * rarity.costMult).sum();
    }

    public int getSkillLevel(String skill) { return skills.getOrDefault(skill, 0); }
}
