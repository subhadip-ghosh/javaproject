
class student
    {
        //private int age = 5;
        //private String name = "Subhadip";

        private int age;
        private String name;

        public student()
        {
            age = 5;
            name = "John";

        }

        public int getage()
        {
            return age;
        }

        public String getname()
        {
            return name;
        }

        public void setname(String name)
        {
            this.name = name;
        }

        public void setage (int age)
        {
            this.age = age;
        }


    }





public class Age {
    public static void main (String args[])
        {
            student s1 = new student ();
            //s1.setname("Subhadip");
            //s1.setage(40);
            System.out.println(s1.getname() + ":" + s1.getage());
        }
    }
