import java.util.*;

public class GeneticAlgorithm {
    private static final int POP = 200, GEN = 300;
    private static final double MUTASI = 0.15;
    private final Random rand = new Random();

    public OptimizationResult optimize(List<List<SimpleArmor>> data, int maxCost) {
        Runtime rt = Runtime.getRuntime();
        rt.gc();
        long memBefore = rt.totalMemory() - rt.freeMemory();
        long start = System.currentTimeMillis();

        List<int[]> pop = new ArrayList<>();
        for (int i = 0; i < POP; i++) pop.add(randomInd(data));

        int bestEFR = 0;
        int[] bestGen = null;
        int genRun = 0;

        for (int g = 0; g < GEN; g++) {
            genRun++;
            for (int[] ind : pop) {
                int f = fitness(data, ind, maxCost);
                if (f > bestEFR) { bestEFR = f; bestGen = Arrays.copyOf(ind, 5); }
            }
            List<int[]> next = new ArrayList<>();
            while (next.size() < POP) {
                int[] p1 = pop.get(rand.nextInt(POP));
                int[] p2 = pop.get(rand.nextInt(POP));
                int[] child = new int[5];
                for (int j = 0; j < 5; j++) {
                    child[j] = rand.nextBoolean() ? p1[j] : p2[j];
                    if (rand.nextDouble() < MUTASI) child[j] = rand.nextInt(data.get(j).size());
                }
                next.add(child);
            }
            pop = next;
        }

        List<SimpleArmor> bestPieces = new ArrayList<>();
        if (bestGen != null)
            for (int i = 0; i < 5; i++) bestPieces.add(data.get(i).get(bestGen[i]));

        long timeMs = System.currentTimeMillis() - start;
        long memUsed = (rt.totalMemory() - rt.freeMemory()) - memBefore;
        return new OptimizationResult("Genetic Algorithm", bestPieces, bestEFR, timeMs, Math.max(0, memUsed), genRun, false);
    }

    private int[] randomInd(List<List<SimpleArmor>> data) {
        int[] ind = new int[5];
        for (int i = 0; i < 5; i++) ind[i] = rand.nextInt(data.get(i).size());
        return ind;
    }

    private int fitness(List<List<SimpleArmor>> data, int[] ind, int maxCost) {
        int cost = 0, efr = 0;
        for (int i = 0; i < 5; i++) {
            SimpleArmor p = data.get(i).get(ind[i]);
            cost += p.cost; efr += p.efr;
        }
        return cost > maxCost ? 0 : efr;
    }
}
