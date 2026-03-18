import java.util.LinkedList;

public class t2 {
    public static void main(String[] args) {
        LinkedList linkedList=new LinkedList<>();
        linkedList.add("1");
        linkedList.add("2");
        linkedList.add("3");
        linkedList.add("4");
        linkedList.addFirst(99);
        linkedList.addLast(100);

        for (int i = 0; i < linkedList.size(); i++) {
            System.out.println(linkedList.get(i));
        }
    }
}