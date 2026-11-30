class Solution {
    static class Node{

        String des;
        double val;

        Node(String des, double val){
            this.des = des;
            this.val = val;
        }
    }

    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
         Map<String , List<Node>> map = new HashMap<>();
         int n = values.length;
         Set<String> set = new HashSet<>();

         for(int i=0;i<n;i++){
            List<String> list = equations.get(i);
            double val = values[i];
            String u = list.get(0);
            String v = list.get(1);
            set.add(u);
            set.add(v);

            map.computeIfAbsent(u, k -> new ArrayList<>()).add(new Node(v, val));
            map.computeIfAbsent(v, k -> new ArrayList<>()).add(new Node(u, (double) 1.0/ val));
         }

        int N = queries.size();
        double[] result = new double[N];
        Arrays.fill(result, -1);

        for(int i=0;i<N;i++){
            List<String> list = queries.get(i);
            String u = list.get(0);
            String v = list.get(1);

            if(!set.contains(u) || !set.contains(v)) continue;
            Set<String> visited = new HashSet<>();
            result[i] = dfs(u, v, 1, map, visited);
        }

        return result;
    }

    static double dfs(
    String src,
    String des,
    double val,
    Map<String, List<Node>> map,
    Set<String> visited
) {

    if(src.equals(des)) return val;

    if(visited.contains(src)) return -1;

    visited.add(src);

    for(Node node : map.get(src)) {

        double result = dfs(
            node.des,
            des,
            val * node.val,
            map,
            visited
        );

        if(result != -1) {
            return result;
        }
    }

    return -1;
}
}
/*

    1. a / b   -> 2.0   ==> b / a  ->  -2.0
    2. b / c   -> 3.0   ==> c / b  ->  -3.0 
    
    1. a / c  -> 
    2. b / a
    3. a / e
    4. a / a
    5. x / x

    

*/