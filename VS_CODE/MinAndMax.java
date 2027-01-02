// Min and max number in an array
private static int maxNumber(int []arr,int n){
    int max = arr[0];
    for(int i=1; i<n; i++){
        if(max < arr[i]){
            max = arr[i];
        }
    }
    return max;
}
private static int minNumber(int [] arr, int n){
    int min = arr[0];

    for(int i=1; i<n ; i++){
        if(min > arr[i]){
            min = arr[i];
        }
    }
    return min;
}
void main(){
    int [] arr = {2,3,1,4,6,8,0};
    int n = arr.length;

    int result = maxNumber(arr, n);
    IO.println("The maximun number is "+result);

    int answer = minNumber(arr, n);
    IO.println("The minimun number is "+answer);
}
