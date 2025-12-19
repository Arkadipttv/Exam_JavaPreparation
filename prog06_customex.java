class AgeException extends Exception
{
    public String toString()
    {
        return "Wrong Age";
    }
}

public class prog06_customex {
    static void ageCheck(int age) throws Exception
    {
        if(age<18 || age>60){ throw new AgeException();}
        else System.out.println("Valid Age");
    }
    public static void main(String[] args) throws Exception
    {
        try{
        //prog06_customex p = new prog06_customex();
        ageCheck(Integer.parseInt(args[0]));
        }
        catch(AgeException ae)
        {
            System.out.println(ae);
        }
    }
}
