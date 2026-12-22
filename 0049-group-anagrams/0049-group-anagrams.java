class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();

        for(String str: strs){
            char[] char_arr = str.toCharArray();
            Arrays.sort(char_arr);
            String new_str = new String(char_arr);

            map.computeIfAbsent(new_str, k -> new ArrayList<>()).add(str);
        }

        for(Map.Entry<String, List<String>> entry : map.entrySet()){
            result.add(entry.getValue());
        }

        return result;
    }
}