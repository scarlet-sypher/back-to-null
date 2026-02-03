import java.util.Scanner ;


public class Main {

    public static void main (String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;


        int[] nums = new int[n] ;
        for (int i = 0 ; i < n ; i++) nums[i] = input.nextInt() ;


        Solution sol = new Solution(nums) ;

        int ans = sol.pivote() ;

        System.out.println(ans) ;


        

    }
}

class Solution {

    int[] nums ;

    Solution (int[] nums) {

        this.nums = nums ;
    }

    int pivote () {

        int[] prefix = new int[nums.length] ;
        int[] suffix = new int[nums.length] ;


        prefix[0] = 0 ;
        suffix[nums.length - 1] = 0 ;


        for (int i = 1 ; i < nums.length ; i++) {

            prefix[i] = prefix[i-1] + nums[i-1] ;
        }

        for (int i = nums.length - 2 ; i >= 0 ; i--) {

            suffix[i] = suffix[i+1] + nums[i+1] ; 
        }

        for (int i = 0 ; i < nums.length ; i++) {

            if (prefix[i] == suffix[i]) return i ;
        }

        return -1 ;
    }
}