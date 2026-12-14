class Solution {
    public int missingMultiple(int[] nums, int k) {
        HashSet<Integer> set = new HashSet<>();

        for(int num : nums){
            set.add(num);
        }

        for(int i = 1; i <= nums.length + 1; i++){
            int mis = k * i;

            if(!set.contains(mis)){
                return mis;
            }
        }

        return 0;
    }
}