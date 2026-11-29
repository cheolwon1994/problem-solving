class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int answer = 0;
        int sum = 0;
        map.put(0,1);       //init
        for(int num: nums) {
            sum+=num;
            answer += map.getOrDefault(sum - k, 0);

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        return answer;
    }
}