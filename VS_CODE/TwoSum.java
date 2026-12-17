// Two sum 

import java.util.HashMap;

public static void TwoSum(int [] nums, int target, int n){
    for(int i=0; i < n; i++){
        for(int j=i+1; j < n ; j++){
            if(nums[i]+nums[j] == target){
                IO.println(i+","+j);

            }
        }
    }
}

public static int[] TwoSumUsingHashMap(int [] nums, int target, int n){
    HashMap<Integer,Integer> map = new HashMap<>();

    for(int i=0; i < n; i++){
        int number = target - nums[i];

        if(map.containsKey(number)){
            return new int[] {map.get(number),i};
        }else{
            map.put(nums[i],i);
        }
    }
    return new int[] {};
}
void main(){
    int [] nums = {2,3,4,10};
    int target = 100;
    int n = nums.length;

    // TwoSum(nums, target, n);
    int [] result = TwoSumUsingHashMap(nums, target, n);
    IO.println(Arrays.toString(result));
}

