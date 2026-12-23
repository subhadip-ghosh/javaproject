class FirstClass
{
    public void display()
    {
        System.out.println ("This is outer class");

    }

    static class SecondClass
    {
        public void show()
        {
            System.out.println("I am in Second Class");

        }
    }

}






public class DemoNew
{
    public static void main(String[] args) {
        System.out.println("Hello, World!");
        FirstClass obj = new FirstClass();
        obj.display();
        FirstClass.SecondClass obj1 = new FirstClass.SecondClass();
        obj1.show();
    }
}