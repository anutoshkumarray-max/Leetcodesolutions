class Solution {
    int ans = 0;
    public int countArrangement(int n) {
        boolean[] vis = new boolean[n+1];
        solve(1,n,vis);
        return ans;
    }
    private void solve(int idx,int n,boolean[] vis){
        if(idx==n+1){
            ans++;
            return;
        }
        for(int i=1;i<=n;i++){
            if(!vis[i] && (i%idx == 0 || idx%i == 0)){
                vis[i]=true;
                solve(idx+1,n,vis);
                vis[i]=false;
            }
        }
    }
}