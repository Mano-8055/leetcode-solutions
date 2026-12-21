class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int longest = 0;
        for(int num : nums){
            set.add(num);
        }
        for(int num : set){
            if(!set.contains(num - 1)){
                int count = 1;
                int counter = num;
                while(set.contains(counter + 1)){
                    count++;
                    counter++;
                }
                longest = Math.max(count,longest);
            }
        }
        return longest;
    }
}