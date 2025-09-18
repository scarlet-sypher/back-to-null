import java.util.* ;


public class Main {

    public static void main (String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;

        Solution sol = new Solution(n) ;


        System.out.println(sol.Armstrong()) ;


    }
}


public class Solution {

    int num ;

    Solution(int num) {

        this.num = num ;
    }

    public boolean Armstrong () {

        int n = num ;

        int len = (int) (Math.log10(Math.abs(n)) + 1) ;

        int newNum = 0  ;

        while (n != 0) {

            int d = n % 10  ;

            newNum += Math.pow(d,len) ;

            n /= 10 ;
        }

        if (newNum == num) return true ;

        else return false ;
        

    }
}