class Solution {
    public boolean isAnagram(String s, String t) {
        char ch[] = s.toCharArray();
        char ch1[] = t.toCharArray();
        Arrays.sort(ch);
        Arrays.sort(ch1);
        
        return String.valueOf(ch).equals(String.valueOf(ch1));
    }
}
