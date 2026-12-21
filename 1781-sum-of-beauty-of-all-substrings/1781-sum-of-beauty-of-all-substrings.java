class Solution {
    public int beautySum(String s) {
          int n = s.length();
        int totalBeauty = 0;
 
        for (int i = 0; i < n; i++) {
            // Keep these counts for this starting position.
            int[] freq = new int[26];
 
            for (int j = i; j < n; j++) {
                freq[s.charAt(j) - 'a']++;
 
                int maxFreq = 0;
                int minFreq = j - i + 1;
                for (int f : freq) {
                    if (f > 0) {
                        maxFreq = Math.max(maxFreq, f);
                        minFreq = Math.min(minFreq, f);
                    }
                }
 
                totalBeauty += maxFreq - minFreq;
            }
        }
 
        return totalBeauty;
        
    }
}