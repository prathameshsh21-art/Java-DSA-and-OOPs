private static boolean CheckPalindrome(String str, int n){
    String originalString = str;
    StringBuilder sb = new StringBuilder(str);

    int left = 0;
    int right = sb.length()-1;
    while(left < right){
        char temp = sb.charAt(left);
        sb.setCharAt(left, sb.charAt(right));
        sb.setCharAt(right,temp);
        left++;
        right--;
    }
    if(n != sb.length()){
        return false;
    }
    if(originalString.equals(sb.toString())){
        return true;
    }else{
        return false;
    }
}

private static void CheckPalindromeIntegers(int number){
    int temp = number;
    int reverse = 0;
    while(temp > 0){
        int digit = temp % 10;
        reverse = reverse * 10 + digit;
        temp = temp / 10;
    }
    if(temp == reverse){
        IO.println(number+" is palindrome");
    }else{
        IO.println(number+ " is not palindrome");
    }
}
void main(){
    String str = "madami";
    int n = str.length();

    boolean result = CheckPalindrome(str, n);
    if(result == true){
        IO.println(str+" is palindrome");
    }else{
        IO.println(str+ " is not palindrome");
    }

    int number = 123219;
    CheckPalindromeIntegers(number);
}
