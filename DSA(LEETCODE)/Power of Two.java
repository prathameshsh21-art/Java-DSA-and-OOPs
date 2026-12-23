class Solution {
    public boolean isPowerOfTwo(int n) {
        if(n <= 0){
            return false;
        }

        int digit = n ;
        while(digit > 1){
            if(digit % 2 == 0){
                digit = digit /2;
            }else{
                return false;
            }
        }
        if( digit == 1){
            return true;
        }else{
            return false;
        }
    }
}
