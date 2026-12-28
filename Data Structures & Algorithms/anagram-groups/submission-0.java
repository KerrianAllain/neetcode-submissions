class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<HashMap<Character, Integer>, List<String>> maps = new HashMap<>();

        for (String str : strs) {
            HashMap<Character, Integer> map = getMap(str);
            List<String> list = maps.getOrDefault(map, new ArrayList<>());
            list.add(str);
            maps.put(map, list);
        }

        List<List<String>> sublists = new ArrayList<>();
        for (List<String> str : maps.values()) {
            sublists.add(str);
        }
        return sublists;
    }

    private HashMap<Character, Integer> getMap(String str) {
        HashMap<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            map.put(str.charAt(i), map.getOrDefault(str.charAt(i), 0) + 1);
        }
        return map;
    }
}
