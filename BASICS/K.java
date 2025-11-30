class K {
    public static void main(String[]args)
    {
        System.out.println("main starts");
        K.m1();
        J.m1();
        m1();
        System.out.println("main ends");
    }
    public static void m1()
    {
        System.out.println("m1() method in k class");
    }
}
