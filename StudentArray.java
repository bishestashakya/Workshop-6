import java.util.Scanner;

/**
 * Write a description of class StudentArray here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class StudentArray
{
    public static void main(String[] args)
    {
        String[] arg= {"Saroj","Sushant","Ujjwal","Rabina","Sandesh"};
        for (int i=0; i<arg.length; i++)
        {
            System.out.println("Current array:" + arg[i]);
        }
        System.out.println(arg[2]);
        arg[4]="Bishesta";
        System.out.println(arg[4]);
        Scanner scan= new Scanner(System.in);
        System.out.println("Enter an index you want to update:");
        int index= scan.nextInt();
        System.out.println("Enter a name you want to update:");
        scan.nextLine();
        arg[index]= scan.nextLine();
        for (int i=0; i<arg.length; i++)
        {
          System.out.println("Updated Array:" + arg[i]);
        }
        
    }
}