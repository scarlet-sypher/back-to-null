import java.util.* ;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner (System.in) ;

        int n1 = input.nextInt() ;
        int[] nums1 = new int[n1] ;
        for (int i = 0 ; i < nums1.length ; i++) nums1[i] = input.nextInt() ;

        int n2 = input.nextInt() ;
        int[] nums2 = new int[n2] ;
        for (int i = 0 ; i < nums2.length ; i++) nums2[i] = input.nextInt() ;


        Solution sol = new Solution(nums1 , nums2) ;

        int[] merge = sol.mergeArray() ;
        for (int i = 0 ; i < merge.length ; i++) System.out.print(merge[i] + " ") ; 

    }
}

class Solution {

    int[] nums1 ;
    int[] nums2 ;

    Solution (int[] nums1 , int[] nums2) {

        this.nums1 = nums1 ;
        this.nums2 = nums2 ;

    }

    int[] mergeArray () {

        int n1 = nums1.length  , n2 = nums2.length ;

        int[] merge = new int[n1 + n2] ;

        
        int a = 0 , b = 0 , c = 0 ;

        while (a < n1 && b < n2) {

            if (nums1[a] < nums2[b]) merge[c++] = nums1[a++] ;

            else merge[c++] = nums2[b++] ;
        }

        while (a < n1) {

            merge[c++] = nums1[a++] ;
        }

        while (b < n2) {

            merge[c++] = nums2[b++] ;
        }

        return merge ;

    }
}