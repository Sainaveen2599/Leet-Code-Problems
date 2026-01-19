
class TwoSum {

    public int[] twoSum(int[] nums, int target) {
        int n = nums.length;
        // Map<Integer,Integer> map=new HashMap<>();
        // for(int i=0;i<n;i++){
        //     int c=target-nums[i];
        //     if(map.containsKey(c)){
        //         return new int[]{map.get(c),i};
        //     }
        //     map.put(nums[i],i);
        // }
        for (int l = 0; l < n; l++) {
            for (int r = l + 1; r < n; r++) {
                if (nums[l] + nums[r] == target) {
                    return new int[]{l, r};
                }
            }
        }

        return new int[]{};
    }
}
