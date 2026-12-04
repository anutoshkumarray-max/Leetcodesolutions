class Solution {
    public List<String> restoreIpAddresses(String s) {
        int n = s.length();
        List<String> ans = new ArrayList<>();
        if(n < 4 || n > 12){
            return ans;
        }
        solve(s, 0, 0, "", ans);
        return ans;
    }
    private void solve(String s,int idx,int parts,String curr,List<String> ans){
        if(parts == 4 && idx == s.length()){
            ans.add(curr.substring(0, curr.length()-1));
            return;
        }
        if(idx + 1 <= s.length()){
            String str = s.substring(idx, idx+1);
            if(isValid(str)){
                solve(s, idx+1, parts+1, curr+str+".", ans);
            }
        }
        if(idx+2<=s.length()){
            String str = s.substring(idx,idx+2);
            if(isValid(str)){
                solve(s,idx+2,parts+1,curr+str+".",ans);
            }
        }
        if(idx + 3 <= s.length()){
            String str = s.substring(idx, idx+3);
            if(isValid(str)){
                solve(s, idx+3, parts+1, curr+str+".", ans);
            }
        }
    }
    private boolean isValid(String str){
        if(str.length() > 1 && str.charAt(0) == '0'){
            return false;
        }
        int num = Integer.parseInt(str);
        return num >= 0 && num <= 255;
    }
}