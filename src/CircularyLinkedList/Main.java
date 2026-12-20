package CircularyLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularyLinkedList<Integer> clist = new CircularyLinkedList<Integer>();
        clist.addFirst(1);
        clist.addFirst(2);
        clist.addFirst(3);
        clist.addLast(5);
        clist.addFirst(6);
        clist.addLast(4); // 6 3 2 1 5 4
        System.out.println(clist.getFirst()); //6
        System.out.println(clist.getLast()); //4
        clist.removeFirst();
        clist.removeLast(); //3 2 1 5
        clist.display(); //3-->2-->1-->5--> Go first 3
        clist.rotate();
        clist.display(); //2-->1-->5-->3--> Go first 2

    }
}

