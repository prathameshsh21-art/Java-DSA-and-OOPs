import java.util.ArrayList;
import java.util.Collection;

// Using ArrayList
private static int[] MergedTwoArrays(int [] arr1,int m,int [] arr2,int n){
    ArrayList<Integer> list = new ArrayList<>();

    for(int i=0; i < m; i++){   
        list.add(arr1[i]);   
    }
    for(int j=0; j< n ; j++){
        list.add(arr2[j]);
    }
    Collections.sort(list);

    for(int k=0; k<list.size(); k++){
        arr1[k] = list.get(k);
    }
    return arr1;
}

// Optimal solution
private static int[] OptimalSolutionForMergedSort(int [] arr1,int m,int[] arr2,int n ){
    int i = m - 1;
    int j = n - 1;
    int k = m + n - 1;
    while(j >=  0){
        if(i >= 0 && arr1[i] > arr2[j]){
            arr1[k] = arr1[i];
            i--;
        }else{
            arr1[k] = arr2[j];
            j--;
        }
        k--;
    }
    return arr1;
}
void main(){
    int [] arr1 = {1,2,3,0,0,0};
    int [] arr2 = {2,5,6};
    int m = 3;
    int n = 3;

    // int [] result = MergedTwoArrays(arr1,3, arr2,3);
    int [] result = OptimalSolutionForMergedSort(arr1, m, arr2, n);
    IO.println(Arrays.toString(result));
}
