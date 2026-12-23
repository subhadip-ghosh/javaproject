class A extends Thread{

    public void run()
    {
        int i = 1;
        while (i<=100){
            System.out.println("Hello");
            i++;
        }
        
    }

}

class B extends Thread{

    public void run()
    {
        int i = 1;
        while (i<=100)
        {
            System.out.println("Hi");
            i++;
    
        }
    }

}





public class DemoThread {
    public static void main (String args[]){
        A obj = new A();
        B obj2 = new B();

        obj.start();
        obj2.start();
    }
}
