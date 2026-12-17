class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length() != t.length()) return false;

        Map<Character, Integer> l1 = new HashMap<>();
        Map<Character, Integer> l2 = new HashMap<>();

        for(int i =0; i < s.length(); i++){
            l1.put(s.charAt(i), l1.getOrDefault(s.charAt(i), 0) + 1);
            l2.put(t.charAt(i), l2.getOrDefault(t.charAt(i), 0) + 1);
        }

        return l1.equals(l2);
    }
}