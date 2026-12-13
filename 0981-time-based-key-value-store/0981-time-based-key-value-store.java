class TimeMap {
    static class Node{
        String str;
        int time;

        Node(String str, int time){
            this.str = str;
            this.time = time;
        }
    }

    Map<String, List<Node>> map;
    public TimeMap() {
        map = new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(new Node(value, timestamp));
    }
    
    public String get(String key, int timestamp) {
        if(!map.containsKey(key)) return "";
        List<Node> list = map.get(key);

        int left =0;
        int right = list.size()-1;
        int ans = -1;

        while(left <= right){
            int mid = left + (right - left)/2;
            Node current_node = list.get(mid);

            if(current_node.time <= timestamp){
                left = mid+1;
                ans = mid;
            }
            else right = mid-1;
        }

        return (ans == -1)?"":list.get(ans).str;
    }
}

/**

        1  2  4  5 target = 3



 * Your TimeMap object will be instantiated and called as such:
 * TimeMap obj = new TimeMap();
 * obj.set(key,value,timestamp);
 * String param_2 = obj.get(key,timestamp);
 */