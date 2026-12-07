class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i <= nums.length; i++) {
            ans.add(new ArrayList<>());
        }

        for (int key : map.keySet()) {
            int freq = map.get(key); // 1 -> 1
            ans.get(freq).add(key); // 1 -> 1 add kr diya
        }

        int[] result = new int[k];
        int index = 0;
        for (int i = nums.length; i >= 0; i--) {
            for (int num : ans.get(i)) {
                result[index] = num;
                index++;
            }

            if (index == k) {
                return result;
            }
        }

        return result;
    }
}
