import java.util.* ;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner (System.in) ;
        int n = input.nextInt() ;
        int[] nums = new int[n] ;
        for (int i = 0 ; i < n ; i++) nums[i] = input.nextInt() ;


        Solution sol = new Solution(nums) ;

        System.out.println(sol.largest_brute()) ;
        System.out.println(sol.largest_optimal()) ;

    }
}

class Solution {

    int[] nums ;

    Solution (int[] nums) {

        this.nums = nums ;
    }

    int largest_brute() {

        Arrays.sort(nums) ;
        
        return nums[nums.length - 1] ;
    }

    int largest_optimal () {

        int max = nums[0] ;

        for (int i = 1 ; i < nums.length ; i++) {

            if (max < nums[i]) max = nums[i] ;

        }

        return max ;
    }


}