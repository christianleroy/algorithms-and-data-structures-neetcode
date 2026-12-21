class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> table = new HashMap<>();
        for(String s : strs) {
            char[] counts = new char[26];
            for(int i = 0; i < s.length(); i++) {
                counts[s.charAt(i) - 'a']++;
            }
            String key = Arrays.toString(counts);
            table.putIfAbsent(Arrays.toString(counts), new ArrayList<>());
            table.get(key).add(s);
        }
        return new ArrayList<>(table.values());
    }
}
