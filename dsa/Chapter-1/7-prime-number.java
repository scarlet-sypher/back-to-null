import java.util.* ;

public class Main {

    public static void main (String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;

        Solution sol = new Solution(n) ;

        if (sol.primeFunction()) System.out.println("This is prime") ;
        else System.out.println("its not prime") ;

        if (sol.primeSingle()) System.out.println("This is the prime hehehehe") ;
        else System.out.println("This is not prime") ;

    }
}

public class Solution {

    int num ;
    
    Solution (int num) {
        this.num = num ;
    }
    public boolean primeFunction () { //Following the logic that 
    // all prime number has exactly 2 factors

        int count = 0 ;

        for (int i = 1 ; i * i <= num ; i++) {

            if (num % i == 0) {
                count += 1 ;
                if ((num/i) != i) count += 1 ;
            }
        }

        if (count == 2) return true ;
        else return false ;

    }

    public boolean primeSingle() {

        if (num < 2) return false ;

        for (int i = 2 ; i * i <= num ; i++) {

            if (num % i == 0) return false ;
        }

        return true ;
    }
}