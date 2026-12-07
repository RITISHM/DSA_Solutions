import java.util.*;
class Solution {
    int calculate(int n){
        int ans=0;
        while (n>0){
            ans+=(n%10)*(n%10);
            n=n/10;
        }
        return ans ;
    }
    public boolean isHappy(int n) {
        int fast = n;
        int slow = n;
        do{
            fast = calculate(calculate(fast));
            slow = calculate(slow);
            if(fast == 1) return true;

        }
        while(fast != slow);
        return false;
    }
}