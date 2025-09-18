import java.util.* ;

public class Main {

    public static void main (String[] args) {


        Scanner input = new Scanner (System.in) ;
        

        int n = input.nextInt() ;

        Solution sol = new Solution() ;

        sol.lastdigit(n) ;

    }
}

public class Solution {

    public void lastdigit(int n) {

        while (n != 0) {

            int d = n % 10 ;

            System.out.print(d + " ") ;

            n /= 10 ;

        }
        
    }
}