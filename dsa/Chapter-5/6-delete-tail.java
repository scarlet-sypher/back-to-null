import java.util.* ;


public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;
        int[] nums = new int[n] ;
        for (int i = 0 ; i < n ; i++) nums[i] = input.nextInt() ;

        LinkedList ll = new LinkedList(nums) ;

        Node head = ll.convert() ;
        ll.show(head) ;

        head = ll.deleteTail(head) ;
        ll.show(head) ;
    }
}

class Node {

    int data ;
    Node next ;

    Node(int data) {
        this.data = data ;
        this.next = next ;
    }

    Node(int data , Node next) {

        this.data = data ;
        this.next = next ;

    }
}

class LinkedList {

    int[] nums;

    LinkedList(int[] nums) {
        this.nums = nums ;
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

        return ;
    }

    Node deleteTail (Node head) {

        Node temp = head ;

        if (head == null || head.next == null) return head ;

        while (temp.next.next != null) {

            temp = temp.next ;
        }

        temp.next = null ;

        return head  ;
        
    }
}