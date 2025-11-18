import java.util.* ;


public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in) ;

        int n = input.nextInt() ;
        int[] nums = new int[n] ;
        for (int i = 0 ; i < n ; i++) nums[i] = input.nextInt() ;

        LinkedList node = new LinkedList(nums) ;

        Node head = node.convert() ;
        node.show(head) ;

        System.out.println() ;
        System.out.println(node.length(head)) ; 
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

    int[] nums ;

    LinkedList(int[] nums) {
        this.nums = nums ;
    }

    Node convert() {

        Node head = new Node(nums[0] , null) ;
        Node mover = head ;

        for (int i = 1 ; i < nums.length ; i++) {

            Node temp = new Node(nums[i]) ;
            mover.next = temp  ;
            mover = temp ;
        }

        return head ;
    }


    void show(Node head) {

        Node temp = head ;

        while (temp != null) {

            System.out.print(temp.data) ;
            temp = temp.next ;
        } 

        return ;
    }

    int length (Node  head)  {

        Node temp = head ;

        int count = 0 ;

        while (temp != null) {

            count += 1 ;
            temp = temp.next ;

        }

        return count ;
    }
}