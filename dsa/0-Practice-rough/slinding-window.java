import java.util.* ;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;

        int[] nums = new int[n] ;

        for (int i = 0 ; i < n ; i++) nums[i] = input.nextInt() ;

        int target = input.nextInt() ;

        Solution sol = new Solution(nums , target) ;

        System.out.println(sol.slidingWindow()) ;

        System.out.println(sol.shrinkingWindow()) ;


    }
}

class Solution {

    int[] nums  ;
    int target ;

    Solution(int[] nums , int target ) {

        this.nums = nums ;
        this.target = target ;
    }


    int slidingWindow() {

        Map <Integer , Integer> map = new HashMap <> () ;


        int prefixSum = 0 , 
            maxLen = 0 ;


        for (int i = 0 ; i < nums.length ; i++) {

            prefixSum += nums[i] ;

            if (prefixSum == target) {

                maxLen = i + 1  ;
            }


            if (map.containsKey(prefixSum - target)) {

                maxLen = Math.max(maxLen , i - map.get(prefixSum - target)) ;
            }

            map.putIfAbsent(prefixSum , i) ;
        }


        return maxLen ;
    }




    int slidingWindowII() {

        Map <Integer , Integer> map = new HashMap<> () ;


        int sum = 0 , 
            maxLen = 0 ;



        for (int i = 0 ; i < nums.length ; i++) {

            sum += nums[i] ;

            if (sum == target) maxLen = i + 1 ;



            if (map.containsKey(sum - target)) maxLen = Math.max(maxLen , i - map.get(sum - target)) ;


            map.putIfAbsent(sum , i) ;
        }


        return maxLen ;
    }

    int shrinkingWindow() {

        int left = 0 , 
            right = 0 , 
            maxLen = 0 ,
            sum = 0 ;


        while (right < nums.length) {

            sum += nums[right] ;


            while (sum > target && left <= right) {

                sum -= nums[left++] ;
            }

            if (sum == target) maxLen = Math.max(maxLen , right - left + 1) ;


            right++ ;


        }

        return maxLen ;
    }


    
}