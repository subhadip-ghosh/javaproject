public class Sample
    {
        public static void main (String args[])
        {
            int a = 10;
            int b = 0;
            int result=0;

            try
            {
            result = a/b;
            }
            catch(Exception e)
            {
                System.out.println("Can not divide by zero");
            }   
            System.out.println(result);
        }
    }