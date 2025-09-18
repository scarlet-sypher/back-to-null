import java.util.* ;

public class Main {

    public static void main (String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;

        Solution sol = new Solution(n) ;

        sol.divisor() ;
        System.out.println() ;
        sol.sqDivisor() ;
    }
}


public class Solution {

    int num ;

    Solution (int num) {

        this.num = num ;
    }

    public void divisor() {

        for (int i = 1 ; i <= num ; i++) {

            if (num % i == 0) System.out.print(i + " ") ;
        }
    }

    public void sqDivisor() {

        for (int i = 1 ; i * i <= num ; i++) {

            if (num % i == 0) {

                System.out.print(i + " ") ;

                if ((num/i) != i) System.out.print((num/i) + " ") ;
            }
        }

        //just put it in a ds and sort them ezzzzi......
    }
}