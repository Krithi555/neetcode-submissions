

class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0, maxFreq = 0, maxLength = 0;
        int[] freq = new int[26]; // Frequency array for 'A' to 'Z'

        for (int right = 0; right < s.length(); right++) {
            // Increase the count of current character
            freq[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, freq[s.charAt(right) - 'A']);

            // If we need more than k replacements, shrink the window
            while ((right - left + 1) - maxFreq > k) {
                freq[s.charAt(left) - 'A']--; // Remove leftmost char from the window
                left++; // Move the left pointer
            }

            // Update maxLength with the size of the valid window
            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}

    

