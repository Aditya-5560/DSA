class Solution {
    public boolean containsNearbyDuplicate(int[] values, int maxGap) {
    Set<Integer> window = new HashSet<>();
    for (int idx = 0; idx < values.length; idx++) {
        if (idx > maxGap) window.remove(values[idx - maxGap - 1]);
        if (!window.add(values[idx])) return true;
    }
    return false;
    }
}