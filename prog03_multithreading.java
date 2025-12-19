// import java.util.*;
// import java.io.*;

class myData{
    synchronized void display(String str)
    {
        for(int i=0; i<str.length(); i++){ System.out.print(str.charAt(i));}
    }
}

class Th1 extends Thread
{
    myData d1;
    public Th1(myData dat){d1=dat;}
    public void run()
    {
        d1.display("Hello");
    }
}

class Th2 extends Thread
{
    myData d2;
    public Th2(myData dat)
    {
        d2 = dat;
    }
    public void run()
    {
        d2.display("World");
    }
}

public class prog03_multithreading
{
    public static void main(String[] args) {
        myData dat = new myData();
        Th1 t1 = new Th1(dat);
        Th2 t2 = new Th2(dat);
        t1.start();
        t2.start();
        // System.out.println("Before join: "+ t1.isAlive());
        // try{t1.join();}
        // System.out.println("After join: "+t1.isAlive());
        //t2.start();
        // catch(InterruptedException ie)
        // {
            // System.out.println(ie);
        // }
    }
}