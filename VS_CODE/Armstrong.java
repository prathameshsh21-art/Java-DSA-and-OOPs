private static boolean Armstrong(int number){
    int originalNumber = number;
    int temp = number;

    if(temp < 0){
        return false;
    }
    int count = 0;
    if(temp == 0){
        count = 1;
    }else{
        while(temp > 0){
            count++;
            temp = temp/10;
        }
    }

    int sum = 0;
    for(int i=1; i<= count; i++){
        int digit = number % 10;
        int power = (int)Math.pow(digit, count);
        sum = sum + power;
        number = number / 10;
    }
    
    if(originalNumber == sum){
        return true;
    }
    return false;
}
void main(){
    int number = 153;
    Armstrong(number);
    boolean result = Armstrong(number);
    if(result == true){
        IO.println("Number is Armstrong");
    }else{
        IO.println("Number is not Armstrong");
    }
}
