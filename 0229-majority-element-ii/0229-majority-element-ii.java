class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int target = nums.length/3;
        HashMap<Integer,Integer> map = new HashMap <>();
        for(int num : nums){
            map.put(num, map.getOrDefault(num,0)+1);
        }
        List <Integer> ans = new ArrayList<>();
        //more then one ans possilby = ans[]
        for(int num : map.keySet()) {
            if(map.get(num) > target) {
                ans.add(num);
            }
        }

        return ans;

    }
}