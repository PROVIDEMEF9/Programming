public class UserProgArrayList {
    public static void main(String[] args) {
        ArrayList  l=new ArrayList();
        l.add(10);
        l.add(20);
        l.add(30);
        l.add(40);

        l.display();
        System.out.println("-----------------------------");
        System.out.println(l.size());
        System.out.println("-----------------------------");
        l.addIndex(60,2);
        l.display();
        l.set(50,3);
        System.out.println("-----------------------------");
        l.display();
        l.remove(3);
        System.out.println("-----------------------------");
        l.display();

    }
}
