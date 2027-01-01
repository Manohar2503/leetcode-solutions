class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int n = nums.length;
        Map<Integer, Integer> map = new LinkedHashMap<>();

        for(int num: nums){
            map.put(num, map.getOrDefault(num, 0)+1);
        } 

        List<Integer>[] bucket = new ArrayList[n+1];
        for(Map.Entry<Integer, Integer> entry: map.entrySet()){
            int key = entry.getKey();
            int val = entry.getValue();

            if(bucket[val] == null) bucket[val] = new ArrayList<>();
            bucket[val].add(key);
        }

        int[] result = new int[k];
        int newK =0;

        for(int i=n;i>=0;i--){
            if(bucket[i] != null && newK < k){
                for(int num: bucket[i]){
                    if(newK <k){
                        result[newK++] = num;
                    }
                    else break;
                }
            }
        }

        return result;
    }
}