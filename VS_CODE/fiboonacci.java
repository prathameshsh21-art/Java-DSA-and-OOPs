private static void Fibonacci(int a,int b,int n){
    if(n <= 0){
        return ;
    }
    IO.println(a);
    if(n == 1){
        return;
    }
    IO.println(b);
    

    for(int i=0; i < n-2; i++){
        int next = a + b;
        IO.println(next);

        a = b;
        b = next;
    }
}
void main(){
    Scanner sc = new Scanner(System.in);

    IO.print("enter the length:");
    int n = sc.nextInt();
    
    IO.print("Enter first number: ");
    int a = sc.nextInt();
    
    IO.print("Enter second number: ");
    int b = sc.nextInt();

    Fibonacci(a, b, n);
}
