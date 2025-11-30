class Fruit
{
    double fprice;
    String fname;
    Fruit(double fprice, String fname)
    {
        this.fprice = fprice;
        this.fname = fname;
    }
    Fruit(Fruit f)
    {
        System.out.println("After invoking the copy constructor");
        fprice=f.fprice;
        fname=f.fname;
    }
    double showprice()
    {
        return fprice;
    }
    String showname()
    {
        return fname;
    }
    public static void main (String args[])
    {
        Fruit f = new Fruit(1000,"apple");
        System.out.println("name of first fruit " + f.showname());
        System.out.println("price of first fruit " + f.showprice());
        Fruit f1 = new Fruit(f);
        System.out.println("name of first fruit " + f1.showname());
        System.out.println("price of first fruit " + f1.showprice());
    }
}