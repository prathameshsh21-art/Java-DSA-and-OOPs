class Solution {
    public int[] sortedSquares(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();

        for(int i=0; i < nums.length; i++){
            int ch = nums[i];
            int power = (int) Math.pow(ch,2);
            list.add(power);
        }
        Collections.sort(list);

        int[] result = new int[list.size()];

        for(int j=0; j < list.size() ; j++){
            result[j] = list.get(j);
        }
        return result;
    }
}
