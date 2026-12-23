// Annonymous Class Example

abstract class FirstClass
{
    public abstract void display();
    

}


public class DemoN
    {
        public static void main (String args[])
        {
            FirstClass obj = new FirstClass()
            {
                public void display()
                    {
                        try
                        {
                         System.out.println(2/0);

                       }

                       catch (Exception e)
                          {
                            System.out.println(e);
                          }
                     }
            };
            obj.display();
        }
    }