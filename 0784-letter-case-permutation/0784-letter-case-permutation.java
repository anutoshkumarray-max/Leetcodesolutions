class Solution {
    public List<String> letterCasePermutation(String s) {
        int n = s.length();
        List<String> ans = new ArrayList<>();
        helper(s.toCharArray(),0,ans);
        return ans;
    }
    private void helper(char[] chars,int idx,List<String> ans){
        if(idx==chars.length){
            ans.add(new String(chars));
            return;
        }
        if(Character.isDigit(chars[idx])){
            helper(chars,idx+1,ans);
        }else{
            chars[idx]=Character.toLowerCase(chars[idx]);
            helper(chars,idx+1,ans);

            chars[idx]=Character.toUpperCase(chars[idx]);
            helper(chars,idx+1,ans);
        }
    }
}