class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if(s1.length()> s2.length()) return false;
        int[] freq1 = new int[26];

        int[] freq2 = new int[26];
        for(char c : s1.toCharArray()){
            int idx = c -'a';
            freq1[idx]++;
        }
        int n = s1.length();
        for(int i =0; i < n; i++){
            int idx = s2.charAt(i) -'a';
            freq2[idx] ++;
        }
        if(Arrays.equals(freq1, freq2)) return true;

        for(int i = n; i< s2.length(); i++){
            int next = s2.charAt(i) - 'a';
            int last = s2.charAt(i-n) - 'a';
            freq2[next]++;
            freq2[last] --;
            if(Arrays.equals(freq1, freq2)) return true;
        }
        return false;
    }
}