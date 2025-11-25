import java.util.* ;


public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;
        int[] nums = new int[n] ;
        for (int i = 0 ; i < n ; i++) nums[i] = input.nextInt() ;
        int k = input.nextInt() ;


        LinkedList ll = new LinkedList(nums) ;

        Node head = ll.convert() ;
        ll.show(head) ;

        head = ll.deleteK(head , k) ;
        ll.show(head) ;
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

    Node deleteK (Node head , int k) {

        if (head == null) return head ;

        if (k == 1) return head.next ;

        Node temp = head ;
        int count = 1 ;

        while (temp != null && count < k-1) {

            temp = temp.next ;
            count += 1;
        }

        if (temp == null || temp.next == null) return head ;

        temp.next = temp.next.next ;

        return head ;

    }
}