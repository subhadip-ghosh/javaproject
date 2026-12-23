class SimpleClass

{
    public SimpleClass(int x , int y)
    {
        System.out.println("This is a simple class");
        //int sum = x+y;
        System.out.println(x+y);
    }
}
class AdvanceCalc extends SimpleClass
    { 

    public AdvanceCalc(int a , int b)
    {
        super(a,b);
        System.out.println("This is an advance class");
        int diff = a-b;
        System.out.println(diff); 
    }


}
public class Calculator 
{
    public static void main(String args[])
    {
        //SimpleClass sc = new SimpleClass();
        AdvanceCalc ac = new AdvanceCalc(30,10);
        //int result1 = ac.sum();
        //System.out.println("The Sum is " + result1);

        //int result2 = ac.operation();
        //System.out.println("The Difference is " + result2);
    }
}
