import java.util.* ;

public class Main {

    public static void main (String [] args) {

        Scanner input = new Scanner (System.in) ;


        int n = input.nextInt() ;
        int[] nums = new int[n] ;
        for (int i = 0 ; i < n ; i++) nums[i] = input.nextInt() ;

        int x = input.nextInt() ;

        Solution sol = new Solution(nums , x) ;


        Node head = sol.convert() ;
        sol.show(head) ;

        head = sol.deleteK(head) ;
        sol.show(head) ;

        
    }
}


class Node {

    int data ;
    Node next ;

    Node (int data , Node next) {

        this.data = data ;
        this.next = next ;
    }

    Node(int data) {

        this.data = data ;
        this.next = null ;
    }
}


class Solution {

    int[] nums ;
    int x ;

    
    Solution (int[] nums , int x) {

        this.nums = nums ;
        this.x = x ;


    }

    Node convert() {


        Node head = new Node(nums[0]) ;
        Node mover = head ;

        for (int i = 1 ; i < nums.length ; i++) {

            Node temp = new Node(nums[i]) ;
            mover.next = temp ;
            mover = temp ;

        }

        return head ;

    }


    void show (Node head){

        Node temp = head ;

        while (temp != null) {

            System.out.print(temp.data + " ") ;
            temp = temp.next  ;

        }
        System.out.println() ;

    }
   
   Node deleteK (Node head) {

    Node temp = head ;

    if (head == null  || x <= 0) return head ;

    if (x == 1) return head.next ;

    int count = 1 ;

    while (temp.next != null) {

        if (count  == x - 1 ) break ;
        count += 1;

        temp = temp.next  ;
    }


    if (temp == null || temp.next == null) return head ;

    temp.next = temp.next.next ;

    return head ;

   }

} 