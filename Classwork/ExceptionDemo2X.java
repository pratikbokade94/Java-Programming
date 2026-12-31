import java.util.*;
class ExceptionDemo2X
{
    public static void main(String A[])
    {

        Scanner sobj = new Scanner(System.in);
        
        int Arr[] = {11, 21,51, 101,111};

        int index = 0;

        try
        {

        
        System.out.println("Enter index: ");

        index = sobj.nextInt();

         
       

         System.out.println("element is : "+Arr[index]);
        }
        catch(ArrayIndexOutOfBoundsException aobj)
        {   
            System.out.println("inside catch :"+aobj);

        }

         System.out.println("Ent of main");


        



    }
}