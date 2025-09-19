import java.util.* ;

public class Main {

    public static void main (String[] args ) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;
        int[] nums = new int[n] ;
        for (int i = 0 ; i < nums.length ; i++) nums[i] = input.nextInt() ;

        Solution sol = new Solution(nums) ;

        int[] arr = sol.rotate() ;
        for (int i = 0 ; i < arr.length ; i++) System.out.print(arr[i] + " ") ;



    }
}

class Solution {

    int[] nums ;

    Solution(int[] nums) {
        this.nums = nums ;
    }

    int[] rotate() {

        int temp = nums[0] ;

        for (int i = 1 ; i < nums.length ; i++) {

            nums[i-1] = nums[i] ;
        }

        nums[nums.length - 1] = temp ;

        return nums ;
    }
}