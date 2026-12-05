class Solution {
    int ans = 0;
    public int maxUniqueSplit(String s) {
        int n = s.length();
        HashSet<String> set = new HashSet<>();
        solve(s,0,0,set);
        return ans;
    }
    private void solve(String s,int idx,int count,HashSet<String> set){
        if(idx==s.length()){
            ans=Math.max(ans,count);
            return;
        }
        for(int i=idx+1;i<=s.length();i++){
            String str = s.substring(idx,i);
                if(!set.contains(str)){
                    set.add(str);
                    solve(s, i, count + 1, set);
                    set.remove(str);
            }
        }
    }
}