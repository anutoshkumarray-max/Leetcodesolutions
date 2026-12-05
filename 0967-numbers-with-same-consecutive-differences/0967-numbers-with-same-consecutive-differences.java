class Solution {
    public int[] numsSameConsecDiff(int n, int k) {
        List<Integer> ans = new ArrayList<>();
        for(int i = 1; i <= 9; i++) {
            solve(i, 1, n, k, ans);
        }
        int[] result = new int[ans.size()];
        for(int i = 0; i < ans.size(); i++) {
            result[i] = ans.get(i);
        }
        return result;
    }
    private void solve(int i,int len, int n, int k, List<Integer> ans){
        if(len==n){
            ans.add(i);
            return; 
        }
        int last = i % 10;
        if(last+k<=9){
            solve(i*10+(last+k),len+1,n,k,ans);
        }
        if(k != 0 && last-k>=0){
            solve(i*10+(last-k),len+1,n,k,ans);
        }
    }
}