// ReverseString TC:O(n) and SC:O(n)
private static void ReverseString(String str,int n){
    str = str.toUpperCase();
    StringBuilder sb = new StringBuilder(str);

    int left = 0;
    int right = n;
    while(left < right){
        char temp = sb.charAt(left);
        sb.setCharAt(left, sb.charAt(right));
        sb.setCharAt(right, temp);

        left++;
        right--;
    }
    IO.println(sb);
}

private static char[] ReverseStringUsingArray(String str, int n){
    char[] arr = str.toCharArray(); 

    int left = 0;
    int right = n ;

    while(left < right){
        char temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
        left++;
        right--;
    }
    return arr;
}
void main(){
    String str = "Prathamesh";
    int n = str.length()-1;
    // ReverseString(str, n);

    char[] result = ReverseStringUsingArray(str, n);
    IO.println(Arrays.toString(result));

}
