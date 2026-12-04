import java.util.*;
class Solution {
    public int fib(int n) {
        if(n<=1){
            return n;
        }else{
           int last = fib(n-1);
           int slast = fib(n-2);
           return last+slast;
        }

    }
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        Solution s = new Solution();
        System.out.println("Enter the value of n:");
        int n = sc.nextInt();
        for(int i=0;i<n;i++){
        System.out.print(s.fib(i));
    }}
}
   