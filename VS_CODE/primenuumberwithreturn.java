public static int  PrimeNumber(int n){
    int count = 0;
    for(int i=1; i <= n; i++){
        if(n % i == 0){
            count ++;
        }
    }
    return count; 
}
void main(){
    Scanner sc = new Scanner(System.in);
    IO.println("Enter a number: ");
    int n = sc.nextInt();

    int result = PrimeNumber(n);

    if(result == 2){
        IO.println( n + " is prime number..");
    }else{
        IO.println( n + " is not a prime number..");
    }
}
