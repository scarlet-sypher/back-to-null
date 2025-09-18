import java.util.* ;

public class Main {

    public static void main (String[] args) {


        Scanner input = new Scanner(System.in) ;

        int a = input.nextInt() ; 

        int b = input.nextInt() ;


        Solution sol = new Solution(a , b) ;

        System.out.println("The gcd of a : " + a + " and b: " + b + " is -> " + sol.gcdNormal()) ;

        System.out.println("The gcd ecd of a : " + a + " and b: " + b + " is -> " + sol.gcdEcd()) ;
    }
}

public class Solution {

    int a , b ;

    Solution (int a , int b) {

        this.a = a ;
        this.b = b ;

    }
    public int gcdNormal() {

        int gcd = 1 ;

        int n = Math.min(a,b) ;

        for (int i = 1 ; i <= n ; i++) {

            if (a % i == 0 && b  % i == 0) {
                gcd = i ;
            }
        }
        return gcd ;

    }

    public int gcdEcd() {

        while (b != 0) {

            int temp = b ;
            b = a % b ;
            a = temp ;

        }

        return a ;

    }
}