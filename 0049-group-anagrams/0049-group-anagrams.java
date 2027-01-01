class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList<>();
        Map<String, List<String>> map = new HashMap<>();

        for(String str: strs){
            char[] arr = str.toCharArray();
            Arrays.sort(arr);
            String newStr = new String(arr);
            map.computeIfAbsent(newStr, k -> new ArrayList<>()).add(str);
        }

        for(List<String> list: map.values()){
            result.add(list);
        }

        return result;
    }
}