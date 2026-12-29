import java.util.*;
public class ElseIf_Example {

    public static void main(String A[]){

        int age = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Age :");
         age = sc.nextInt();
        if(age<18){
            System.out.println("your child");
        }

        else if(age>=18 && age<=30){
            System.out.println("your Adult");

        }

        else if(age>31 && age<=100){
            System.out.println("your buddha");
        }


        else{
            System.out.println("Not valid Age");
        }


    }
    
}
