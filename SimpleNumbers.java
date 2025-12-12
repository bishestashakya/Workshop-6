import java.util.Scanner;

/**
 * Write a description of class SimpleNumbers here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SimpleNumbers
{
    public static void main(String[] args)
    {
        int[] num= {10,20,30,40,50};
        int sum=0;
        double avg=0;
        int high=num[0];
        int low=num[0];
        System.out.println("Score of a student in five subject:"); 
        for (int i=0; i<num.length; i++)
        {
          System.out.println(num[i]);  
          sum=sum+num[i];
          avg=sum/5;
          if (num[i]>high)
          {
              high=num[i];
          }
          if (num[i]<low)
          {
              low=num[i];
          }
        }
        System.out.println("Highest number:" + high); 
        System.out.println("Lowest number:" + low); 
        System.out.println("Sum of all numbers:" + sum); 
        System.out.println("Average of all numbers:" + avg); 
        
        Scanner scan= new Scanner(System.in);
        System.out.println("Enter the number of subjects:");
        int n= scan.nextInt();
        
        int marks []= new int[n];
        System.out.println("Enter the scores:");
        for (int i=0; i<n; i++)
        {
            marks[i]= scan.nextInt();
        }
        System.out.println("Updated Scores:");
        for (int i=0; i<n; i++)
        {
            System.out.println(marks[i]);
        }
    }
}