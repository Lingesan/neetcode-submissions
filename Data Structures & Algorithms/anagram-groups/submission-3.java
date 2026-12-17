class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();
        for (String str : strs) {
            var hash = getHashCode(str);
            if (!map.containsKey(hash)) {
                List<String> list = new ArrayList<>();
                list.add(str);
                map.put(hash, list);
            } else {
                List<String> list = map.get(hash);
                list.add(str);
            }
        }
        return map.values().stream().toList();
    }
    
    public String getHashCode(String str) {
        Map<Character,Integer> hash = new HashMap<>();
        for(char ch: str.toCharArray()){
            hash.compute(ch, (c, i) -> i== null? 0 : ++i );
        }
        return hash.entrySet()
                .stream()
                .map(entry -> entry.getKey()+ ""+ entry.getValue())
                .sorted()
                .collect(Collectors.joining());
    }

}
