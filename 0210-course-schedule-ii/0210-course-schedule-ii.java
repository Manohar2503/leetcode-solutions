class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<Integer>[] adjList = new ArrayList[numCourses];

        for(int i=0;i<numCourses;i++){
            adjList[i] = new ArrayList<>();
        }
        int[] inorder = new int[numCourses];

        for(int[] preq : prerequisites){
            adjList[preq[1]].add(preq[0]);
            inorder[preq[0]]++;
        }

        Queue<Integer> qu = new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(inorder[i] == 0) qu.offer(i);
        }

        int[] result = new int[numCourses];
        int index =0;
        while(!qu.isEmpty()){
            int current = qu.poll();
            result[index++] = current;

            for(int num: adjList[current]){
                inorder[num]--;
                if(inorder[num] == 0) qu.offer(num);
            }
        }
        if(index < numCourses) return new int[]{};
        return result;
    }
}