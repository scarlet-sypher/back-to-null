import java.util.* ;

public class Main {

    public static void main (String[] args) {

        Scanner input = new Scanner (System.in) ;

        int n = input.nextInt() ;
        int[] nums = new int[n] ;
        for (int i = 0 ; i < nums.length ; i++) nums[i] = input.nextInt() ;

        Solution sol = new Solution(nums) ;

        System.out.println(sol.check()) ;


    }
}

class Solution {

    int[] nums ;

    Solution(int[] nums) {
        this.nums = nums ;
    }

    boolean check() {

        boolean asc = true ,
                desc = true ;


        for (int i = 1 ; i < nums.length ; i++) {

            if (nums[i] < nums[i-1]) asc = false ;

            if (nums[i] > nums[i-1]) desc = false ;
            
        }


        return asc || desc ;

/* retuen type stirng

        if (asc) return "Sorted in asc" ;
        if (desc) return "Soreted in desc" ;
        return "not sorted" ;

*/

    }
}