class MyException extends Exception{
    public String toString(){
        return "Chal Nikal";
    }
}

public class prog04_rethrowexception
{
    public void f() throws MyException
    {
        throw new MyException();
    }

    public void g() throws MyException
    {
        try{
            f();
        }
        catch(MyException e)
        {
            throw e;
        }
    }

    public static void main(String[] args) {
        try{new prog04_rethrowexception().g();}
        catch(MyException m){System.out.println("Exception rethrown and caught");}

    }
}