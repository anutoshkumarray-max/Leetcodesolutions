class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        Arrays.sort(nums);
        func(0,nums,list,ans);
        return ans;
    }
    private void func(int ind,int[] nums,List<Integer> list,List<List<Integer>> ans){

        if(ind==nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }
        list.add(nums[ind]);
        func(ind+1,nums,list,ans);
        list.remove(list.size()-1);
        for(int i=ind+1;i<=nums.length-1;i++){
            if(nums[i]!=nums[ind]){
                func(i,nums,list,ans);
                return;
            }
        }
        func(nums.length,nums,list,ans);
    }
}