public static int Factorial(int n){
    int Fact = 1;
    for(int i = n ; i >= 1; i--){
        Fact = Fact * i;    
    }
    return Fact;
}
void main(){
    Scanner sc = new Scanner(System.in);
    IO.print("Enter n value: ");
    int n = sc.nextInt();

    int result = Factorial(n);
    IO.println(result);
}
