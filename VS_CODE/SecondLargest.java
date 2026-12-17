// 2nd Largest

import java.util.ArrayList;

public static int SecondLargest(int [] nums, int n){
    int Largest = Integer.MIN_VALUE;
    int SecondL = Integer.MIN_VALUE;

    for(int i=0; i < n; i++){
        if(Largest < nums[i]){
            SecondL = Largest;
            Largest = nums[i];
        }else if(Largest > nums[i] && nums[i] > SecondL){
            SecondL = nums[i];
        }
    }
    return SecondL;
}

public static void SecondLargestUsingFrameWorks(int [] nums, int n){
    HashMap <Integer,Boolean> map = new HashMap<>();
    for(int i=0; i < n; i++){
        map.put(nums[i], true);
    }

    ArrayList<Integer> list = new ArrayList<>(map.keySet());
    Collections.sort(list);

    if(list.size()  < 2){
        IO.print("SecondLargest element does not exist");
        return;
    }

    int SecondLargest = list.get(list.size()-2);
    IO.println("Second Largest is : " + SecondLargest);
}
void main(){
    int [] nums = {5,5,5};
    // int [] nums = {1,4,2,3,10,8,7,9};
    int n = nums.length;

    // int result = SecondLargest(nums, n);
    // IO.println("Second Largest : "+ result);
    
    SecondLargestUsingFrameWorks(nums, n);
    
}
