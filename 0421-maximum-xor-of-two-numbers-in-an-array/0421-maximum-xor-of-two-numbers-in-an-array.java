class Solution {
    
    static class Trie{
        Trie[] arr;
        Trie(){
            arr = new Trie[2]; 
        }
    }

    Trie root;
    public int findMaximumXOR(int[] nums) {
        root = new Trie();

        for(int num: nums){
            construct(root, num);
        }

        int max_val =0;
        for(int num: nums){
            int val = max_xor(root, num);
            max_val = Math.max(max_val, val);
        }

        return max_val;
    }

    static void construct(Trie root, int num){
        Trie current = root;
        for(int i=31;i>=0;i--){
            int bit = (num >> i) & 1;
            if(current.arr[bit] == null) current.arr[bit] = new Trie();
            current = current.arr[bit];
        }
    }

    static int max_xor(Trie root, int num){
        Trie current = root;
        int result =0;
    
        for(int i=31;i>=0;i--){
            int bit = (num >> i) & 1;
            int opposite = bit ^ 1;

            if(current.arr[opposite] != null){
                result |= 1 << i;
                current = current.arr[opposite];
            }
            else current = current.arr[bit];
        }
        return result;
    }
}

/* 

    xor means - 

    1  1 - 0
    0  1 - 1
    1  0 - 1
    0  0 - 0  

    from 31 to 0 pos

    Trie 
    1. construct
    2. for each number i would get the maxium number
*/