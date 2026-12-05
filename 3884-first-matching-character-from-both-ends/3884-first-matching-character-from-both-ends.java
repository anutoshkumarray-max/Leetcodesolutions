class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        int left = 0;
        int right = n-1;
        while(left<=right){
            if(s.charAt(left)==s.charAt(n-left-1) || left==n-left-1){
                return left;
            }
            left++;
            right--;
        }
        return -1;
    }
}