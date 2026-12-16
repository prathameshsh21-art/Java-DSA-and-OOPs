import java.util.HashMap;

public static int  CountVowels(Character [] Vowels, String name){
    int n = name.length();
    int m = Vowels.length;
    int count =0;

    for(int i=0; i < n; i++){
        for(int j=0; j< m; j++){
            if(name.charAt(i) == Vowels[j]){
                count++;
            }
        }
    }
     return count;
}

public static void countVowelsUsingHashMap(Character [] Vowels, String name){
    HashMap<Character, Integer> map = new HashMap<>();

    int n = Vowels.length;
    int m = name.length();

    for(int i=0; i < m ; i++){
        for(int j=0; j < n; j++){
            if(name.charAt(i) == Vowels[j]){
                if(map.containsKey(Vowels[j])){
                    map.put(Vowels[j], map.get(Vowels[j])+1);
                }else{
                    map.put(Vowels[j],1);
                }
            }
        }
    }

    for(Map.Entry<Character,Integer> e:map.entrySet()){
        if(e.getValue() >= 1){
            IO.println(e.getKey() + " : "+ e.getValue());
        }
    }
}
void main(){
    Character [] Vowels = {'a','e','i','o','u'};
    String name = "Prathamesh";

    int result = CountVowels(Vowels, name);
    IO.println("Vowels Count in the String are : " + result);

    countVowelsUsingHashMap(Vowels, name);
}
