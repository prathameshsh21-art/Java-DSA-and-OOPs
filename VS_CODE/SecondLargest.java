public static void SecondLargest(int [] array, int n){

    if(n < 2){
        IO.println("SecondLargest elemnt does not exist");
    }

    int max = array[0];
    int SecondLargest = Integer.MIN_VALUE;

    for(int i=1; i < array.length -1 ; i++){
        if(array[i] == array[i+1]){
            SecondLargest = max;
        }
    }

    for(int i=1; i < array.length; i++){
        if( max < array[i]){
            SecondLargest = max;
            max = array[i];
        }
        if(max > array[i] && SecondLargest < array[i]){
            SecondLargest = array[i];
        }
      
    }
    IO.println(max);
    if(SecondLargest == Integer.MIN_VALUE){
        IO.println("Second element does not exist");
    }else{
        IO.println("Second largest : "+SecondLargest);
    }
    
}

void main(){
    // int [] array = {2,3,1,4,5,0,19,98,97,100,99};
    int [] array = {10,10};
    int n = array.length;

    SecondLargest(array, n);
}
