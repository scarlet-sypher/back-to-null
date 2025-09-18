import java.util.*;


public class Main {

    public static void main (String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;

        Solution sol = new Solution(n) ;

        System.out.println(sol.reverse()) ;

    
    }
}

public class Solution {

    int num ;
    
    Solution (int num) {
        this.num = num ;
    }

    public int reverse () {

        int n = num ;
        int rev = 0 ;

        while (n != 0) {
            int d = n % 10 ;
            rev = rev * 10 + d ;
            n /= 10 ;
        }

        return rev ;
    }
}