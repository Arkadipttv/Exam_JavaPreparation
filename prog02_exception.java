// import java.util.*;
import java.io.*;

class Test
{
    Test() throws IOException
    {
        throw new IOException("Checked Exc from Constructor");
    }
}

public class prog02_exception{
    public static void main(String[] args) {
        try{
            new Test();
        }
        catch(IOException e)
        {
            System.out.println(e);
        }
    }
}