import java.util.* ;


public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;

        Solution sol = new Solution(n) ;

        sol.primeFactorNormal() ;

        System.out.println() ;

        sol.primeFactorOptimal() ;



    }
}

public class Solution {

    int num ;

    Solution (int num) {

        this.num = num ;
    }

    public boolean isPrime(int n) {

        if (n < 2) return false ;

        for (int i = 2 ; i * i <= n ; i++) {

            if (n % i == 0) return false ;
        }

        return true ;

    }


    public void primeFactorNormal () {

        int n = num ;

        for (int i = 1 ; i * i <= n ; i++) {

            if (n % i == 0) {

                if (isPrime(i)) System.out.print(i + " ") ;

                if ((n/i) != i) {

                    if (isPrime(n/i)) System.out.print(n/i + " ") ;
                }
            }
        }


    }


    public void primeFactorOptimal () {

        int n = num ;

        for (int i = 2 ; i * i <= n ; i++) {

            if (n % i == 0) {

                System.out.print(i + " ") ; //if you only want one time to print it

                while (n % i == 0) {
                    // System.out.print(i + " ") ; //if you want output like 2 2 3 5 13  (show all pf then use this and comment the above sop)

                    n /= i ;

                }
            }
        }

        if (n != 1) System.out.print(n + " ") ;
    }
}