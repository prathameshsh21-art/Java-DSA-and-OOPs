import java.util.HashMap;

public static void FreqCount(String name, int n){
    HashMap<Character,Integer> map = new HashMap<>();

    for(int i=0; i < n; i++){
        if(map.containsKey(name.charAt(i))){
            map.put(name.charAt(i),map.get(name.charAt(i))+1);
        }else{
            map.put(name.charAt(i),1);
        }
    }

    for(Map.Entry<Character,Integer> e:map.entrySet()){
        IO.println(e.getKey()+" : "+ e.getValue());
    }
}
void main(){
    String name = "Prathamesh";
    int n = name.length();
    FreqCount(name, n);
}
