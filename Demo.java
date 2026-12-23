class Calculator {
    public int sum(int n1, int n2){
        System.out.println("Sum of two numbers");
        int result = n1 +n2;
        return result;
                    }
}

public class Demo {
    public static void main (String args []) 
    {
        int num1 = 10;
        int num2 = 20;
        System.out.println("Sum of two numbers in Demo Class");
        Calculator calc = new Calculator();
        int addi = calc.sum(num1, num2);
        System.out.println("The Sum is " + addi);

    }

}
