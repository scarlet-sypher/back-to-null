import java.util.* ;

public class Main {

    public static void main (String[] args) {

        Scanner input = new Scanner(System.in) ;

        int place = input.nextInt() ;
        int n = input.nextInt() ;
        int[] nums = new int[n] ;
        for (int i = 0 ; i < nums.length ; i++) nums[i] = input.nextInt() ;

        Solution sol = new Solution(nums , place) ;

        // sol.leftReverse_brute() ;
        // for (int i = 0 ; i < nums.length ; i++) System.out.print(nums[i] + " ") ;

        System.out.println() ;

        sol.leftReverse_optimal() ;
        for (int i = 0 ; i < nums.length ; i++) System.out.print(nums[i] + " ") ;
    }
}

class Solution {

    int[] nums ;
    int place ;

    Solution(int[] nums , int place) {
        this.nums = nums ;
        this.place = place ;
    }

    void leftReverse_brute() {

        place %= nums.length ;

        int[] temp = new int[place] ;
        for (int i = 0 ; i < place ; i++) temp[i] = nums[i] ;


        for (int i = place ; i < nums.length ; i++) {

            nums[i - place] = nums[i] ;
        }

        int j = 0 ;

        for (int i = nums.length - place ; i < nums.length ; i++) {

            nums[i] = temp[j++] ;
        }

        return ;
    }

    void reverse(int[] nums , int left , int right) {

        while (left < right) {

            int temp = nums[left] ;
            nums[left++] = nums[right] ;
            nums[right--] = temp ;

        }
    }
    
    void leftReverse_optimal() {

        place = place % nums.length ;

        reverse(nums , 0 , place - 1) ;
        reverse(nums , place , nums.length - 1) ;
        reverse(nums , 0 , nums.length - 1) ;
        

        return ;
    }
}