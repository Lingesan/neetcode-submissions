class Solution {
    public int majorityElement(int[] nums) {
                Map<Integer, Integer> map = new HashMap<>();
        int countMax = 0, result = 0;
        for(int num: nums){
            if(map.containsKey(num)){
                int value = map.get(num) + 1;
                map.put(num, value);
                if(value > countMax){
                    countMax = value;
                    result = num;
                }
            } else {
                map.put(num, 1);
                if(1 > countMax){
                    countMax = 1;
                    result = num;
                }
            }
        }
        return result;

    }
}