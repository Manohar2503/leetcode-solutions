class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int left =0;
        int right = people.length-1;
        Arrays.sort(people);

        int no_boats_count =0;
        while(left <= right){
            int sum = (left != right)?people[left] + people[right]: people[left];
            if(sum > limit) right--;
            else {
                left++;
                right--;
            }

            no_boats_count++;
        }

        return no_boats_count;
    }
}
/** 
    0  1  2  3
    1  2  2  3
       LR

 */