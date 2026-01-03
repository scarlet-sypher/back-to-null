import java.util.Scanner ;


public class Main {

    public static void main (String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;


        int[] nums = new int[n] ;
        for (int i = 0 ; i < n ; i++) nums[i] = input.nextInt() ;


        Solution sol = new Solution(nums) ;

        int[] ans = sol.prefix() ;

        for (int i = 0 ; i < ans.length ; i++) System.out.print(ans[i] + " ") ;
        System.out.println() ;


        int[] ansII =sol.prefixII() ;

        for (int i = 0 ; i < ansII.length ; i++) System.out.print(ansII[i] + " ") ;

    }
}

class Solution {

    int[] nums ;

    Solution (int[] nums) {

        this.nums = nums ;
    }

    int[] prefix () {

        int[] arr = new int[nums.length] ;

        int sum = 0 ;

        for (int i = 0 ; i < nums.length ; i++) {

            arr[i] = sum ;
            sum += nums[i] ;
        }

        return arr ;
    }

    int[] prefixII () {

        int[] arr = new int[nums.length] ;

        arr[0] = 0 ;

        for (int i = 1 ; i < nums.length ; i++) {

            arr[i] = arr[i-1] + nums[i-1] ;
        }

        return arr ;
    }
}