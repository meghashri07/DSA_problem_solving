import java.lang.Math;
class Solution {
    public boolean isPowerOfTwo(int n) {
        boolean flag=false;
        for (int i=0;i<100;i++){
            if(n==(Math.pow(2,i))){
                flag=true;
            }
        }
        if(!flag){
            return false;
        }
        else{
            return true;
        }
    }
}
