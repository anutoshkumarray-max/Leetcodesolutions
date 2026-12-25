class Solution {
    public List<String> validStrings(int n) {
        List<String> ans = new ArrayList<>();
        solve("",ans,n,'1');
        return ans;
    }
    private void solve(String s,List<String> ans,int n,char prev){
        if(s.length()==n){
            ans.add(s);
            return;
        }
        solve(s+'1',ans,n,'1');
        if(prev!='0'){
            solve(s+'0',ans,n,'0');
        }
    }
}