import java.util.* ;

public class Main {

    public static void main (String[] agrs) {

        Scanner input = new Scanner(System.in) ;

        int a = input.nextInt() ;

        int b = input.nextInt() ;

        Solution sol = new Solution(a ,b) ;

        System.out.println("Lcm using normal method: " + sol.lcmNormal()) ;


        System.out.println("Lcm using gcd method: " + sol.lcmEdu()) ;

    }
}

public class Solution {

    int a , b ;
    
    Solution(int a , int b) {

        this.a = a ;
        this.b = b ;

        

    }

    public int lcmNormal () {

        int n = Math.max(a,b) ;

        int lcm = a * b ;

        for (int i = n ; i <= a * b ; i++) {

            if (i % a == 0 && i % b == 0) {

                lcm = i ;
                break ;
            }
        }
        return lcm ;
    }

    public int gcdforLcm(int a , int b) {



        while (b != 0) {

            int temp = b ;
            b = a % b ;
            a = temp ;
        }
        return a ;

    }


    public int lcmEdu() {

        return (Math.abs(a*b) / gcdforLcm(a,b)) ;

    }
}