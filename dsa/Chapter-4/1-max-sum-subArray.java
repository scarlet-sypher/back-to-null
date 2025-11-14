import java.util.* ;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;
        int[] nums = new int [n]  ;
        for (int i = 0 ; i < n ; i++) nums[i] = input.nextInt() ;

        int target = input.nextInt() ;

        Solution sol = new Solution(nums , target) ;

        System.out.println(sol.generateAllSubArray()) ;


    }
}


class Solution {

    int[] nums ;
    int target ;


    Solution (int[] nums , int target) {

        this.nums = nums ;
        this.target = target ;

    }

    int generateAllSubArray() {

        int max = 0 ;
    
        for (int i = 0 ; i < nums.length ; i++) {

            int sum = 0 ;

            for (int j = i + 1 ; j < nums.length ; j++) {

                sum += nums[j] ;

                max = Math.max(max , sum) ;
            }
        }

        return max ;
    }




}