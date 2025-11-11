import java.util.*  ;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in) ;


        int n = input.nextInt() ;
        int[] nums = new int[n] ;
        for (int i = 0 ; i < n ; i++) nums[i] = input.nextInt() ;


        // for (int i = 0 ; i < nums.length ; i++) System.out.print(nums[i] + " ") ;


        Solution sol = new Solution (nums) ;

        System.out.println("this is the length of the new unique array : " + sol.removeDuplicatesSet()) ;
    }

}


class Solution {

    int[] nums ;

    Solution (int[] nums) {

        this.nums = nums ;

    }

    int removeDuplicatesSet() {

        HashSet <Integer> set = new LinkedHashSet <> () ;

        int x = 0 ;

        for (int num : nums) {

            if (set.add(num)) nums[x++] = num ;     
        }

        for (int i = 0 ; i < nums.length ; i++) System.out.print(nums[i] + " ") ;

        return x ;
    } 


}