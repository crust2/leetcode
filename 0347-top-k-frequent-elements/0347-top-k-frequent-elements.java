class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num,map.getOrDefault(num, 0) + 1);
        }
        int[] ok = new int[k];
        for (int i = 0; i < k; i++) {
            int maxFreq = 0;
            int maxNum = 0;
            for (int key : map.keySet()) {
                if (map.get(key) > maxFreq) {
                    maxFreq = map.get(key);
                    maxNum = key;
                }
            }
            ok[i] = maxNum;
            map.remove(maxNum);
        }

        return ok;
    }
}
