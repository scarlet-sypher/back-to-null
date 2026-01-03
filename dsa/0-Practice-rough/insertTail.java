import java.util.Scanner ;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner (System.in) ;

        int n = input.nextInt() ;
        int[] nums = new int[n] ;
        for (int i = 0 ; i < n ; i++) nums[i] = input.nextInt() ;
        int value = input.nextInt() ;



        Solution sol = new Solution(nums , value) ;

        Node head = sol.convert() ;
        sol.show(head) ;

        head = sol.insertHead(head) ;
        sol.show(head) ;
    }
}

class Node {

    int data ;
    Node next ;

    Node(int data) {

        this.data = data ;
        this.next = null ;
    }

    Node(int data , Node next) {

        this.data = data ;
        this.next = next ;
    }
}

class Solution {

    int[] nums ;
    int value ;

    Solution (int[]nums , int value) {

        this.nums = nums ;
        this.value = value ;
    }

    Node convert () {

        Node head = new Node(nums[0]) ;
        Node mover = head ;


        for (int i = 1 ; i < nums.length ; i++) {

            Node temp = new Node(nums[i]) ;
            mover.next = temp ;
            mover = temp ;
        }

        return head ;
    }


    public void show (Node head) {

        Node curr = head ;
        while (curr != null) {

            System.out.print(curr.data + " ") ;

            curr = curr.next ;
        }

        System.out.println();
    }

    Node insertHead (Node head) {

        Node curr = head ;

        if (head == null) return new Node(value) ;

        while (curr.next != null) {

            curr = curr.next ;
        }

        Node temp = new Node(value) ;

        curr.next = temp ;

        return head ;
    }
}