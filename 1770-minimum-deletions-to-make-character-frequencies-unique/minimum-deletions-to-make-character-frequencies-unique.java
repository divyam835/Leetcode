class Solution {
    public int minDeletions(String s) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        HashSet<Integer> usedFreqs = new HashSet<>();
        int deletions = 0;

        for (int f : freq) {
            while (f > 0 && usedFreqs.contains(f)) {
                f--;
                deletions++;
            }
            if (f > 0) {
                usedFreqs.add(f);
            }
        }

        return deletions;
    }
}