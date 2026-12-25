import java.util.HashMap;
import java.util.Map;

private static void DuplicateArray(int [] arr, int n){
    HashMap<Integer,Integer> map = new HashMap<>();

    for(int i=0; i<n ; i++){
        if(map.containsKey(arr[i])){
            map.put(arr[i],map.get(arr[i])+1);
        }else{
            map.put(arr[i],1);
        }
    }

    boolean duplicate = false;
    for(Map.Entry<Integer,Integer> e:map.entrySet()){
        if(e.getValue() > 1){
            IO.println(e.getKey());
            duplicate = true;
        }
    }
    if(!duplicate){
        IO.println("There is no duplicate in the array");
    }
}
void main(){
    int [] arr = {1,2,3,4};
    int n = arr.length;
    DuplicateArray(arr, n);
}
