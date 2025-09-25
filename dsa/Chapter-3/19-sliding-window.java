import java.util.*  ;


public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;
        int[] nums = new int[n] ;
        for (int i = 0 ; i < nums.length ; i++) nums[i] = input.nextInt() ;
        int k = input.nextInt() ;

        Solution sol = new Solution(nums , k) ;

        int len = sol.slidingWindowBruteForce() ;
        System.out.println(len) ;

    }
}

class Solution {

    int[] nums ;
    int k ;

    Solution(int[] nums , int k) {

        this.nums = nums ;
        this.k = k ;

    }

    public int slidingWindowBruteForce () {

        int len = 0 ;

        for (int i = 0 ; i < nums.length ; i++) {

            int sum = 0 ;

            for (int j = 0 ; j < nums.length ; j++) {

                sum += nums[j] ;

                // System.out.print("Subarray: ");
                // for (int x = i ; x <= j ; x++) {
                //     System.out.print(nums[x] + " ");
                // }
                // System.out.println(" | Sum = " + sum);

                if (sum == k) {
                    
                    len = Math.max(len , j - i + 1) ;
                }
            }
        }

        return len ;
    }
}

