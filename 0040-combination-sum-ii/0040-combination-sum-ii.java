class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<Integer> result = new ArrayList<>();
        List<List<Integer>> ans = new ArrayList<>();
        solve(0,target,candidates,result,ans);
        return ans;
    }
    private void solve(int ind,int k,int[] candidates,List<Integer> result,List<List<Integer>> ans){
        if(k==0){
            ans.add(new ArrayList<>(result));
            return;
        }
        if(k<0 || ind==candidates.length){
            return;
        }
        result.add(candidates[ind]);
        solve(ind+1,k-candidates[ind],candidates,result,ans);
        result.remove(result.size()-1);
        for(int i=ind+1;i<candidates.length;i++){
            if(candidates[i]!=candidates[ind]){
                solve(i,k,candidates,result,ans);
                break;
            }
        }
    }
}