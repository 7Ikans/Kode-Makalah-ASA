import java.util.*;

public class BranchAndBound {
    private int bestEFR;
    private List<SimpleArmor> bestSet;
    private int nodesExplored;

    public OptimizationResult optimize(List<List<SimpleArmor>> data, int maxCost, int maxHR) {
        bestEFR = 0; bestSet = new ArrayList<>(); nodesExplored = 0;
        Runtime rt = Runtime.getRuntime(); rt.gc();
        long memBefore = rt.totalMemory() - rt.freeMemory();
        long start = System.currentTimeMillis();

        search(data, maxCost, maxHR, 0, 0, 0, new ArrayList<>());

        long timeMs = System.currentTimeMillis() - start;
        long memUsed = (rt.totalMemory() - rt.freeMemory()) - memBefore;
        return new OptimizationResult("Branch & Bound", bestSet, bestEFR,
            timeMs, Math.max(0, memUsed), nodesExplored, true);
    }

    private void search(List<List<SimpleArmor>> data, int maxCost, int maxHR,
                        int slot, int cost, int efr, List<SimpleArmor> current) {
        nodesExplored++;
        if (slot == 5) {
            if (efr > bestEFR) { bestEFR = efr; bestSet = new ArrayList<>(current); }
            return;
        }
        for (SimpleArmor piece : data.get(slot)) {
            if (cost + piece.cost > maxCost) continue;          // batasan cost
            if (piece.hrReq > maxHR) continue;                  // batasan HR
            if (efr + piece.efr + maxEFRRemaining(data, slot + 1) <= bestEFR) continue; // prune
            current.add(piece);
            search(data, maxCost, maxHR, slot + 1, cost + piece.cost, efr + piece.efr, current);
            current.remove(current.size() - 1);
        }
    }

    private int maxEFRRemaining(List<List<SimpleArmor>> data, int fromSlot) {
        int sum = 0;
        for (int i = fromSlot; i < 5; i++)
            sum += data.get(i).stream().mapToInt(p -> p.efr).max().orElse(0);
        return sum;
    }
}
