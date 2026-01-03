import java.util.* ;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in) ;
        int n = input.nextInt() ;
        int[] nums = new int[n] ;
        for (int i = 0 ; i < n ; i++) nums[i] = input.nextInt()  ;
        int position = input.nextInt() ;
        int value = input.nextInt() ;

        Solution sol = new Solution(nums , value) ;

        Node head = sol.convert() ;
        sol.show(head) ;

        head = sol.insertPosition(head ,  position) ;
        sol.show(head) ;


    }
}

class Node {

    int data ;
    Node next ;


    Node(int data , Node next) {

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
    int value; 


    Solution(int[] nums, int value) {

        this.nums = nums ;
        this.value = value ;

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

    void show(Node head) {

        Node temp = head ;

        while (temp != null) {

            System.out.print(temp.data + " ") ;
            temp = temp.next ;
        }
        System.out.println() ;

    }

    Node insertPosition(Node head , int position) {

        Node element = new Node(value) ;

        if (head == null) return element ;

        if (head.next == null || position == 1) {

            element.next = head  ;
            return head ;

        }  

        int count = 1 ;
        Node current = head ;

        while (current.next != null) {

            if (position == count - 1) break ;
            count += 1;

            current = current.next  ;

        }
        Node temp = current.next ;
        current.next = element ;
        element.next = temp ;

        return head ;

    }
}