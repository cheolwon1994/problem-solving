class Solution {
    List<List<Integer>> answer;

    public void dfs(int idx, int len, List<Integer> li, int[] nums) {
        if(li.size()==len) {
            answer.add(new ArrayList<>(li));
            return;
        }
        for(int i=idx;i<nums.length;i++){
            li.add(nums[i]);
            dfs(i+1, len, li, nums);
            li.removeLast();
        }
    }
    public List<List<Integer>> subsets(int[] nums) {
        answer = new ArrayList<>();
        List<Integer> li = new ArrayList<>();
        int len = nums.length;

        for(int i=0;i<=len;i++) {
            dfs(0,i,li,nums);
        }

        return answer;
    }
}