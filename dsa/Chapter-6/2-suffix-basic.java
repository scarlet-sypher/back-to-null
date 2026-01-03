import java.util.Scanner ;


public class Main {

    public static void main (String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;


        int[] nums = new int[n] ;
        for (int i = 0 ; i < n ; i++) nums[i] = input.nextInt() ;


        Solution sol = new Solution(nums) ;

        int[] ans = sol.suffix() ;

        for (int i = 0 ; i < ans.length ; i++) System.out.print(ans[i] + " ") ;
        System.out.println() ;



    }
}

class Solution {

    int[] nums ;

    Solution (int[] nums) {

        this.nums = nums ;
    }

    int [] suffix () {

        int[] arr = new int[nums.length] ;

        arr[nums.length - 1] = 0 ;

        for (int i = nums.length - 2  ; i>= 0 ; i--) {

            arr[i] = arr[i+1] + nums[i+1] ;
        }

        return arr ;
    }
}