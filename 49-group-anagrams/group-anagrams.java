class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for(String word : strs){
            char[] chars= word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            List<String> grp = map.getOrDefault(key, new ArrayList<>());
            grp.add(word);
            map.put(key, grp);

        }

        return new ArrayList<>(map.values());
    }
}