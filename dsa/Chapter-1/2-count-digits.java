import java.util.* ;

public class Main {

    public static void main (String[] args) {

        Scanner input = new Scanner (System.in) ;

        int n = input.nextInt() ;

        Solution sol = new Solution(n) ;

        System.out.println("Total digits is : " + sol.countLoop()) ;

        System.out.println("Total digits is : " + sol.countLog()) ;

    }
}


public class Solution {

    int num ;
    Solution (int num) {

        this.num = num ;
    }


    public int countLoop () {

        int count  = 0 ;
        int n =  num ;
        while (n != 0 ) {

            count += 1 ;
            n /= 10 ;
        }
        return count ;
    }


    public int countLog() {


        if (num == 0) return 1;
        
        return (int)(Math.log10(Math.abs(num)) + 1);
    }

}