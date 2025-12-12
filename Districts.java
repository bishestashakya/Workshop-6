import java.util.Scanner;

/**
 * Write a description of class Districts here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Districts
{
    public static void main(String[] args)
    {
        String[] name= {"Morang", "Kathmandu", "Kaski", "Sindhuli"};
        for (int i=0; i<name.length; i++)
        {
            System.out.println(i+1 + "." + name[i]);
        }
        Scanner scan= new Scanner(System.in);
        System.out.println("Enter the number of districts:");
        int n= scan.nextInt();
        scan.nextLine();
        String upd[] = new String[n];
        System.out.println("Enter the names of districts:");
        for (int i=0; i<n; i++)
        {
           upd[i]= scan.nextLine();
        }
        System.out.println("Updated Districts:");
        for (int i=0; i<n; i++)
        {
            System.out.println(i+1 + "." + upd[i]);
        }
    }
}
