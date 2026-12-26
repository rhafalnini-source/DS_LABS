package DoublyLinkedList;

public class Main {
    public static void main(String[] args){
        DoublyLinkedList<Integer> dlist=new DoublyLinkedList<Integer>();
        dlist.addFirst(1);
        dlist.addFirst(5);
        dlist.addLast(6);
        dlist.addLast(2);
        dlist.addLast(7); // 1 6 2
        System.out.println(dlist.getFirst()); // 5
        System.out.println(dlist.getLast()); // 7
        dlist.removeLast();
        dlist.removeFirst();
        dlist.display(); // nul<-->header<-->1<-->6<-->2<-->trailer-->null

    }
}
