import java.util.*;

class SimpleArmor {
    final String name;
    final int slotIdx, cost, efr, hrReq;
    SimpleArmor(String name, int slotIdx, int cost, int efr, int hrReq) {
        this.name = name; this.slotIdx = slotIdx;
        this.cost = cost; this.efr = efr; this.hrReq = hrReq;
    }
}

class OptimizationResult {
    final String algorithmName;
    final List<SimpleArmor> bestSet;
    final int maxEfr;
    final long timeMs;
    final long memoryBytes;
    final int nodesOrGens;
    final boolean isOptimal;

    OptimizationResult(String algorithmName, List<SimpleArmor> bestSet,
                       int maxEfr, long timeMs, long memoryBytes, int nodesOrGens, boolean isOptimal) {
        this.algorithmName = algorithmName; this.bestSet = bestSet;
        this.maxEfr = maxEfr; this.timeMs = timeMs;
        this.memoryBytes = memoryBytes; this.nodesOrGens = nodesOrGens;
        this.isOptimal = isOptimal;
    }
}

public class Main {

    public static void main(String[] args) {
        List<List<ArmorPiece>> db    = ArmorDatabase.getAllPiecesBySlot();
        List<List<ArmorPiece>> bigDb = scaleDatabase(db, 3);

        System.out.println("=== ARMOR OPTIMIZER - MH RISE ===\n");

        System.out.println("[ Pool normal: 30 armor ]");
        run(db, "Lance", 150_000, 40);
        run(db, "Bow",   150_000, 40);
        run(db, "Lance", 150_000, 100);
        run(db, "Bow",   150_000, 100);

        System.out.println("\n[ Skalabilitas: 90 armor ]");
        run(bigDb, "Lance", 150_000, 100);
        run(bigDb, "Bow",   150_000, 100);
    }

    private static void run(List<List<ArmorPiece>> db, String weapon, int budget, int maxHR) {
        Map<String, Integer> req = ArmorDatabase.getWeaponSkillRequirements(weapon);
        List<List<SimpleArmor>> data = preprocess(db, req, maxHR);
        int available = data.stream().mapToInt(List::size).sum();

        OptimizationResult bb = new BranchAndBound().optimize(data, budget, maxHR);
        OptimizationResult dp = new DynamicProgramming().optimize(data, budget, maxHR);
        OptimizationResult ga = new GeneticAlgorithm().optimize(data, budget);

        int optimal = Math.max(bb.maxEfr, dp.maxEfr);
        double gap  = optimal > 0 ? (optimal - ga.maxEfr) * 100.0 / optimal : 0;

        System.out.printf("%n%s  HR<=%d  budget=%d  (%d armor)%n",
            weapon.toUpperCase(), maxHR, budget, available);
        System.out.printf("  %-4s | EFR:%-5d | %4dms | %6.1f KB | nodes:%-6d | optimal: ya%n",
            "B&B", bb.maxEfr, bb.timeMs, bb.memoryBytes / 1024.0, bb.nodesOrGens);
        System.out.printf("  %-4s | EFR:%-5d | %4dms | %6.1f KB | states:%-5d | optimal: ya%n",
            "DP",  dp.maxEfr, dp.timeMs, dp.memoryBytes / 1024.0, dp.nodesOrGens);
        System.out.printf("  %-4s | EFR:%-5d | %4dms | %6.1f KB | gen:%-8d | gap: %.1f%%%n",
            "GA",  ga.maxEfr, ga.timeMs, ga.memoryBytes / 1024.0, ga.nodesOrGens, gap);
        System.out.println("  Build: " + buildStr(bb.bestSet));
    }

    private static List<List<SimpleArmor>> preprocess(List<List<ArmorPiece>> db,
                                                       Map<String, Integer> req, int maxHR) {
        List<List<SimpleArmor>> result = new ArrayList<>();
        for (int i = 0; i < db.size(); i++) {
            List<SimpleArmor> slot = new ArrayList<>();
            for (ArmorPiece p : db.get(i)) {
                if (p.hrReq > maxHR) continue;
                int efr = 0;
                for (var e : req.entrySet())
                    efr += Math.min(p.getSkillLevel(e.getKey()), e.getValue()) * 200;
                efr += p.defense / 2;
                slot.add(new SimpleArmor(p.name, i, (int) Math.round(p.materialCost), efr, p.hrReq));
            }
            result.add(slot);
        }
        return result;
    }

    private static String buildStr(List<SimpleArmor> set) {
        StringBuilder sb = new StringBuilder();
        for (SimpleArmor p : set) sb.append(p.name).append(" | ");
        return sb.length() > 3 ? sb.substring(0, sb.length() - 3) : "-";
    }

    private static List<List<ArmorPiece>> scaleDatabase(List<List<ArmorPiece>> db, int factor) {
        List<List<ArmorPiece>> scaled = new ArrayList<>();
        for (List<ArmorPiece> slot : db) {
            List<ArmorPiece> big = new ArrayList<>(slot);
            for (int f = 2; f <= factor; f++)
                for (ArmorPiece p : slot)
                    big.add(new ArmorPiece(p.name + "_v" + f, p.slot, p.defense + f,
                        p.hrReq, p.skills,
                        List.of(new Material("mat", p.materialCost / 6.0, 1.0)),
                        ArmorPiece.Rarity.COMMON));
            scaled.add(big);
        }
        return scaled;
    }
}
