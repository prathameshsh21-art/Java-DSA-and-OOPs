public static void Fiboonacci(int n,int first, int second){
    if(n <= 0){
        return ;
    }

    IO.println(first);
    if(n==1){
        return;
    }

    IO.println(second);

    for(int i=0; i < n-2; i++){
        int next = first + second;
        IO.println(next);

        first = second;
        second = next;
    }
}
void main(){
    Scanner sc = new Scanner(System.in);
    IO.print("Enter n number: ");
    int n = sc.nextInt();

  
    if(n == 1){
        IO.print("Enter first number: ");
        int first = sc.nextInt();

        IO.println(first);

    }else if(n >= 2){
        IO.print("Enter first number: ");
        int first = sc.nextInt();

        IO.print("Enter second number: ");
        int second = sc.nextInt();

        Fiboonacci(n, first, second);
        }
}
