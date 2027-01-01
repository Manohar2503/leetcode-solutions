class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        int n = nums.length;
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();

        for(int i=0;i<n-3;i++){
            if(i>0 && nums[i] == nums[i-1]) continue;
            
            for(int j=i+1;j<n-2;j++){
                
                if(j>i+1 && nums[j] == nums[j-1]) continue;
                int k = j+1;
                int N = n-1;

                while(k < N){
                    long sum =(long) nums[i] + nums[j] + nums[k] + nums[N] ;

                    if(sum == (long) target) {
                        List<Integer> list = new ArrayList<>(List.of(nums[i], 
                            nums[j], nums[k], nums[N]));

                        result.add(list);

                        while(k < N && nums[k] == nums[k+1]) k++;
                        while(k < N && nums[N-1] == nums[N]) N--;
                        k++;
                        N--;
                    }
                    else if(sum < (long)target) k++;
                    else N--;
                }
            }
        }

        return result;
    }
}
/*  
     i
     0   1  2  3  4  5
    -2, -1, 0, 0, 1, 2
         j  k        N 
     
 */