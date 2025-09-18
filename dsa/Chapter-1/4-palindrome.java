import java.util.* ;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;

        Solution sol = new Solution(n) ;

        System.out.println(sol.palindrome()) ;

    }
}


public class Solution {

    int num ;

    Solution(int num) {

        this.num = num ;
    }

    public int reverse (int n) {

        int rev = 0 ;

        while (n != 0) {

            int d = n % 10 ;
            
            rev = rev * 10 + d ;

            n /= 10 ;
        }
        return rev ;
    } 

    public boolean palindrome() {

        int rev = reverse(num) ;

        if (rev == num) return true ;

        else return false ;

    }
}