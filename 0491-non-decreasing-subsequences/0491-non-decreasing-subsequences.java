class Solution {
    public List<List<Integer>> findSubsequences(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        HashSet<List<Integer>> set = new HashSet<>();
        solve(0,nums,list,ans,set);
        return ans;
    }
    private void solve(int idx,int[] nums,List<Integer> list,List<List<Integer>> ans,HashSet<List<Integer>> set){
        if(list.size()>=2){
            if(!set.contains(list)){
                ans.add(new ArrayList<>(list));
                set.add(new ArrayList<>(list));
            }
        }
        for(int i=idx;i<nums.length;i++){
            if(list.isEmpty() || nums[i] >= list.get(list.size()-1)){
                list.add(nums[i]);
                solve(i+1,nums,list,ans,set);
                list.remove(list.size()-1);
            }
        }
    }
}