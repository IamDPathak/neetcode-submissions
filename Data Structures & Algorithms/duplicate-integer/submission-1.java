

class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> set = Arrays.stream(nums)
                         .boxed()
                         .collect(Collectors.toCollection(HashSet::new));
        return !(set.size() == nums.length);
    }
}