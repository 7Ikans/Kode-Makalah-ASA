import java.util.*;

public class DynamicProgramming {

    public OptimizationResult optimize(List<List<SimpleArmor>> data, int maxCost, int maxHR) {
        Runtime rt = Runtime.getRuntime(); rt.gc();
        long memBefore = rt.totalMemory() - rt.freeMemory();
        long start = System.currentTimeMillis();
        int statesProcessed = 0;

        Map<Integer, SimpleArmor[]> dp = new HashMap<>();
        dp.put(0, new SimpleArmor[5]);

        for (int slot = 0; slot < 5; slot++) {
            Map<Integer, SimpleArmor[]> next = new HashMap<>();
            for (var entry : dp.entrySet()) {
                for (SimpleArmor piece : data.get(slot)) {
                    if (piece.hrReq > maxHR) continue;              // batasan HR
                    int newCost = entry.getKey() + piece.cost;
                    if (newCost > maxCost) continue;                 // batasan cost
                    statesProcessed++;
                    int newEFR = efrOf(entry.getValue()) + piece.efr;
                    if (!next.containsKey(newCost) || newEFR > efrOf(next.get(newCost))) {
                        SimpleArmor[] s = Arrays.copyOf(entry.getValue(), 5);
                        s[slot] = piece;
                        next.put(newCost, s);
                    }
                }
            }
            dp = next;
        }

        SimpleArmor[] best = dp.values().stream()
            .max(Comparator.comparingInt(this::efrOf)).orElse(new SimpleArmor[5]);
        List<SimpleArmor> bestList = new ArrayList<>();
        for (SimpleArmor p : best) if (p != null) bestList.add(p);

        long timeMs = System.currentTimeMillis() - start;
        long memUsed = (rt.totalMemory() - rt.freeMemory()) - memBefore;
        return new OptimizationResult("Dynamic Programming", bestList, efrOf(best),
            timeMs, Math.max(0, memUsed), statesProcessed, true);
    }

    private int efrOf(SimpleArmor[] set) {
        int sum = 0;
        for (SimpleArmor p : set) if (p != null) sum += p.efr;
        return sum;
    }
}
