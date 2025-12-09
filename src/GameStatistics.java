import java.util.*;


public class GameStatistics {
    private HashMap<String, PlayerStats> playerStats;
    
    private class PlayerStats {
        String playerName;
        int totalAttacks;
        int hits;
        int misses;
        List<Long> attackTimes; 
        
        PlayerStats(String name) {
            this.playerName = name;
            this.totalAttacks = 0;
            this.hits = 0;
            this.misses = 0;
            this.attackTimes = new ArrayList<>();
        }
        
        double getAccuracy() {
            if (totalAttacks == 0) return 0.0;
            return (hits * 100.0) / totalAttacks;
        }

        double getAverageResponseTime() {
            if (attackTimes.isEmpty()) return 0.0;
            long sum = 0;
            for (long t : attackTimes) sum += t;
            return (double) sum / attackTimes.size();
        }
    }
    
    public GameStatistics() {
        playerStats = new HashMap<>();
    }


    public void recordAttack(String playerName, boolean isHit) {
        PlayerStats stats = playerStats.computeIfAbsent(playerName, PlayerStats::new);
        stats.totalAttacks++;

        if (isHit) {
            stats.hits++;
        } else {
            stats.misses++;
        }
    }


    public void recordAttackTime(String playerName, long milliseconds) {
        PlayerStats stats = playerStats.computeIfAbsent(playerName, PlayerStats::new);
        stats.attackTimes.add(milliseconds);
    }
    

    public void displayStatistics() {
        System.out.println("\n=== GAME STATISTICS ===\n");
        
        List<PlayerStats> statsList = new ArrayList<>(playerStats.values());
        
  
        quickSortByAccuracy(statsList, 0, statsList.size() - 1);
        
        System.out.println("Player Rankings (by accuracy):");
        System.out.println("-".repeat(20));
        
        int rank = 1;
        for (PlayerStats stats : statsList) {
            System.out.printf("%d. %s\n", rank++, stats.playerName);
            System.out.printf("   Accuracy: %.1f%% (%d hits / %d attacks)\n",
                    stats.getAccuracy(), stats.hits, stats.totalAttacks);
            System.out.printf("   Misses: %d\n", stats.misses);

        
            System.out.printf("   Avg Response Time: %.2f ms\n",
                    stats.getAverageResponseTime());

            System.out.println();
        }
    }
    

    private void quickSortByAccuracy(List<PlayerStats> list, int low, int high) {
        if (low < high) {
            int pivotIndex = partition(list, low, high);
            quickSortByAccuracy(list, low, pivotIndex - 1);
            quickSortByAccuracy(list, pivotIndex + 1, high);
        }
    }
    
    private int partition(List<PlayerStats> list, int low, int high) {
        double pivot = list.get(high).getAccuracy();
        int i = low - 1;
        
        for (int j = low; j < high; j++) {
            if (list.get(j).getAccuracy() >= pivot) { // Rearrange in Descending order
                i++;
                swap(list, i, j);
            }
        }
        
        swap(list, i + 1, high);
        return i + 1;
    }
    
    private void swap(List<PlayerStats> list, int i, int j) {
        PlayerStats temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
    

    public List<PlayerStats> mergeSortByHits() {
        List<PlayerStats> statsList = new ArrayList<>(playerStats.values());
        return mergeSort(statsList);
    }
    
    private List<PlayerStats> mergeSort(List<PlayerStats> list) {
        if (list.size() <= 1) return list;
        
        int mid = list.size() / 2;
        List<PlayerStats> left = mergeSort(new ArrayList<>(list.subList(0, mid)));
        List<PlayerStats> right = mergeSort(new ArrayList<>(list.subList(mid, list.size())));
        
        return merge(left, right);
    }
    
    private List<PlayerStats> merge(List<PlayerStats> left, List<PlayerStats> right) {
        List<PlayerStats> result = new ArrayList<>();
        int i = 0, j = 0;
        
        while (i < left.size() && j < right.size()) {
            if (left.get(i).hits >= right.get(j).hits) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }
        
        while (i < left.size()) result.add(left.get(i++));
        while (j < right.size()) result.add(right.get(j++));
        
        return result;
    }
    
    public Map<String, Integer> getPlayerHits(String playerName) {
        PlayerStats stats = playerStats.get(playerName);
        if (stats == null) return null;
        
        Map<String, Integer> result = new HashMap<>();
        result.put("hits", stats.hits);
        result.put("total", stats.totalAttacks);
        return result;
    }
}
