
public class Main {

    public static void main(String[] args) {

        int[] arr = {2,3,4,5} ;
        Node x = new Node(arr[3]) ;
        Node y = new Node (arr[3],null) ;

        System.out.println(y) ;
        System.out.println(y.data) ;
    }
}

class Node {

    int data ;
    Node next ;


    Node (int data) {

        this.data = data ;
        this.next = null ;
    }

    Node (int data , Node next) {

        this.data = data ;
        this.next = next ;
    }

}

