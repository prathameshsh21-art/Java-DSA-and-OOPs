class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=0; i < arr.length; i++){
            int ch = arr[i];
            if(map.containsKey(ch)){
                map.put(ch,map.get(ch)+1);
            }else{
                map.put(ch,1);
            }
        }

        HashSet<Integer> set = new HashSet<>();

       for(int freq : map.values()){
        
            if(!set.add(freq)){
                return false;
           }
       }
       return true;
        }
    }
