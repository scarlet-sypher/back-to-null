// find the max length of the sub array that with sum = k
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

        int len2 = sol.slidingWindowBetter() ;
        System.out.println(len2) ;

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

            for (int j = i ; j < nums.length ; j++) {

                sum += nums[j] ;

                

                if (sum == k) {
                    
                    len = Math.max(len , j - i + 1) ;
                }
            }
        }

        return len ;
    }

    int slidingWindowBetter() {

        Map <Integer , Integer> map = new HashMap <> () ;

        int len = 0 , sum = 0 ;

        for (int i = 0 ; i < nums.length ; i++) {

            sum += nums[i] ;


            if (sum == k) len = i + 1 ;


            if (map.containsKey(sum - k)) {

                len = Math.max(len ,i - map.get(sum - k)) ;
            }

            if (!map.containsKey(sum)) {
                
                map.put(sum , i) ;

            }

        }
        return len ;
        
    }

    int slidingWindowoptimal() {

        Map <Integer , Integer> map = new HashMap <> () ;

        int len = 0 , sum = 0 ;

        for (int i = 0 ; i < nums.length ; i++) {

            sum += nums[i] ;


            if (sum == k) len = i + 1 ;


            if (map.containsKey(sum - k)) {

                len = Math.max(len ,i - map.get(sum - k)) ;
            }

            if (!map.containsKey(sum)) {
                
                map.put(sum , i) ;

            }

        }
        return len ;
        
    }
}

