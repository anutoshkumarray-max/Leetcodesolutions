class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans = new ArrayList<>();
        List<String> list = new ArrayList<>();
        helper(0,s,list,ans);
        return ans;
    }
    private void helper(int ind,String s,List<String> list,List<List<String>> ans){
        if(ind==s.length()){
            ans.add(new ArrayList<>(list));
            return;
        }
        for(int i=ind;i<s.length();i++){
            if(isPalindrome(s,ind,i)){
                String substring = s.substring(ind,i+1);
                list.add(substring);
                helper(i+1,s,list,ans);
                list.remove(list.size()-1);
            }
        }
    }
    private boolean isPalindrome(String s,int left,int right){
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}