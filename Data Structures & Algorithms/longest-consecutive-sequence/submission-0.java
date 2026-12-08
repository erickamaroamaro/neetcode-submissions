class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> setList = new HashSet<>();
        for(int n : nums){
           setList.add(n);
        }
        int longest = 0;

        for(int num : setList){
            if(!setList.contains(num - 1)){
                int length = 1;
                while(setList.contains(num + length)){
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }
        
        return longest;
    }
}
