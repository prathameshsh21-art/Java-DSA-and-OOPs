// Swapping 2 strings without 3rd variable
public static void Swapping2Strings(String str1,String str2){
    int n = str1.length();
    int m = str2.length();

    str1 = str1+str2;
    int len = str1.length();
    
    
    str2 = str1.substring(0,n);
    str1 = str1.substring(len-m);
    IO.println(str1);
    IO.println(str2);
}
void main(){
    String str1 = "Prathamesh";
    String str2 = "Kumbar";
    Swapping2Strings(str1, str2);
}
