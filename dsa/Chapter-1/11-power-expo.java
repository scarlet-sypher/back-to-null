import java.util.* ;


public class Main {

    public static void main (String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;

        int x = input.nextInt() ; //n ^ x

        Solution sol = new Solution(n,x) ;

        System.out.println(n + " ^ " + x + " = " + sol.powExpo()) ;
        System.out.println(n + " ^ " + x + " = " + sol.powOptimal()) ;

    }
}

public class Solution {

    int num , power;

    Solution (int num , int power) {

        this.num = num ;
        this.power = power ;
    }

    public int powExpo () {

        int expo = 1 ;

        for (int i = 0 ; i < Math.abs(power) ; i++) {

            expo *= num ;

        }

        if (power < 0) return 1/expo;

        return expo ;

    }


    public int powOptimal () {

        int expo = 1 ;

        int temp = power ;

        power = Math.abs(power) ;

        while (num != 0) {

            if (power % 2 == 1) {

                power -= 1 ;
                expo *= num ;

            }

            else {

                power /= 2 ;
                num *= num ;

            }
        }

        if (temp < 0) return 1 / expo ;

        return expo ;

    }
}