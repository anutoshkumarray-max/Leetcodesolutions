class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        int n = candidates.length;
        List<Integer> result = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        solve(0,target,candidates,result,ans);
        return ans;
    }
    private void solve(int ind,int sum,int[] candidates,List<Integer> result,List<List<Integer>> ans){
        if(sum==0){
            ans.add(new ArrayList<>(result));
            return;
        }
        if(ind==candidates.length || sum < 0){
            return;
        }
        result.add(candidates[ind]);
        solve(ind,sum-candidates[ind],candidates,result,ans);
        result.remove(result.size()-1);
        solve(ind+1,sum,candidates,result,ans);
    }
}