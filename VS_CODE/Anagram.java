// TC:O(n^2+n) and SC:O(1)
public static boolean anagram(String str1,String str2,int n, int m){
    if(n == m){
        for(int k=0; k<n; k++){
            char ch = str1.charAt(k);
            int count1 = 0;
            int count2 = 0;
            for(int i=0; i < n; i++){
                if(ch == str1.charAt(i)){
                    count1++;
                }
            }
            for(int j=0; j<m; j++){
                if(ch == str2.charAt(j)){
                    count2++;
                }
            }
            if(count1 != count2){
                return false;
            }
        }
        return true;
    }
    return false;
}

public static boolean AnagramUsingHashMap(String str1,String str2,int n, int m){
    if(n != m){
        return false;
    }

    HashMap<Character,Integer> map = new HashMap<>();

    for(int i=0; i< n; i++){
        if(map.containsKey(str1.charAt(i))){
            map.put(str1.charAt(i),map.get(str1.charAt(i))+1);
        }else{
            map.put(str1.charAt(i),1);
        }
    }

    for(int j=0; j< m; j++){
        if(map.containsKey(str2.charAt(j))){
            map.put(str2.charAt(j),map.get(str2.charAt(j))-1);
        }else{
            return false;
        }
    }

    for(Integer value:map.values()){
        if(value != 0){
            return false;
        }
    }
    return true;
}
void main(){
    String str1 = "abbc";
    String str2 = "abcc";
    int n = str1.length();
    int m = str2.length();

    // boolean result = anagram(str1, str2, n, m);
    boolean result = AnagramUsingHashMap(str1, str2, n, m);
    if(result == true){
        IO.println("It is Anagram");
    }else{
        IO.println("It is not Anagram");
    }
}
