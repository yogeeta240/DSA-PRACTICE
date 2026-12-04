import java.util.*;
class Solution {
    public void reverseString(char[] s) {
        recurse(s,0);}
     public void recurse(char[]s,int i){
        if(i>=s.length/2){
            return;
        }else{
            Swap(s,i,s.length-i-1);
        }
               recurse(s,i+1);
    }

    public static void main(String[]args){
        Solution p = new Solution();
                Scanner sc = new Scanner(System.in);
                System.out.println("Enter array size:");
                int n = sc.nextInt();
                char [] arr = new char [n];
     System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.next().charAt(0);   
        }
                p.reverseString(arr);
        // print array elements
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
    void Swap(char[]s, int i , int j){
        char temp= s[i];
        s[i]=s[j];
        s[j]= temp;
    }
}
