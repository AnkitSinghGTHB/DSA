class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }
        int[] totalMultiples = new int[n + 1];
        for (int a = 1; a <= n; a++) {
            for (int m = a; m <= n; m += a) {
                totalMultiples[a] += freq[m];
            }
        }

        int pMin = Integer.MAX_VALUE;
        for (int[] item : items) {
            pMin = Math.min(pMin, item[1]);
        }
        if (budget < pMin) return 0;

        List<int[]> bonuses = new ArrayList<>();
        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];
            int d = totalMultiples[factor] - 1;
            if (d > 0 && price < 2 * pMin) {
                bonuses.add(new int[]{price, d});
            }
        }
        bonuses.sort(Comparator.comparingInt(a -> a[0]));

        long remaining = budget;
        long totalValue = 0;

        for (int[] bonus : bonuses) {
            int price = bonus[0];
            int d = bonus[1];
            long maxCopies = Math.min(d, remaining / price);
            totalValue += 2 * maxCopies;
            remaining -= maxCopies * price;
            if (remaining < price) break;
        }

        totalValue += remaining / pMin;

        return (int) totalValue;
    }
}
