class Solution {
    public int minDeletions(String s) {
        int n = s.length();
        int[] freq = new int[26];

        for(int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        Arrays.sort(freq);

        for(int i = 0; i < 13; i++) {
            int temp = freq[i];
            freq[i] = freq[25-i];
            freq[25-i] = temp;
        }

        int ans = 0;

        for(int i = 1; i < 26; i++) {
            while(freq[i] != 0 && freq[i] >= freq[i-1]) {
                freq[i]--;
                ans++;
            }
        }

        return ans;
    }
}