class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> setList = new HashSet<>();

        for(int n : nums){
            if(setList.contains(n)){
               return true;
            }
            setList.add(n);
        }
        return false;
    }
}