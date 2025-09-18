import java.util.* ;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;
        int[] nums = new int[n] ;
        for (int i = 0 ; i < nums.length ; i++) nums[i] = input.nextInt() ;

        Solution sol = new Solution(nums) ;

        System.out.println(sol.second_brute()) ;
        System.out.println(sol.second_better()) ;


        int[] result = sol.both_optimal() ;

        for (int num : result) {

            System.out.print(num + " " )  ;
            
        }

    }
}


class Solution {

    int[] nums ;

    Solution (int[] nums) {

        this.nums = nums ;
    }

    int second_brute () {

        Arrays.sort(nums) ;

        for (int i = nums.length - 1; i >= 0 ; i--) {
            
            if (nums[i] != nums[nums.length - 1]) return nums[i] ;
        }

        return 0 ;
    }

    int second_better() {

        int max = nums[0] ;
        int secondMax = Integer.MIN_VALUE ;


        for (int i = 1 ; i < nums.length ; i++) {

            if (max < nums[i]) max = nums[i] ;

        }

        for (int i = 0 ; i < nums.length ; i++) {

            if (secondMax < nums[i] && nums[i] != max) secondMax = nums[i] ;
        }
        return secondMax ;

    }

    int[] both_optimal() {

        int max = Integer.MIN_VALUE ;
        int secondMax = Integer.MIN_VALUE ;

        for (int num : nums) {

            if (num > max) {
            
                secondMax = max ;
                max = num ;
            }

            else if (secondMax < num && num != max) {

                secondMax = num ;
            }
        }


        return new int[] {max , secondMax} ;

    }
}