
/**
 * Write a description of class SmallMarks here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class SmallMarks
{
    public static void main(String[] args)
    {
        int [][] marks= {{80,90}, {40,50}};
        System.out.println("Student  English  Nepali");
        for (int i=0; i< marks.length; i++)
        {
            System.out.print("Student" + i + ": ");
            for (int j=0; j< marks[i].length; j++)
            {
                System.out.print(marks[i][j] + "       ");
            }
            System.out.println();
        }
        int sum=0;
        for (int i=0; i<marks.length; i++)
        {
           for (int j=0; j<marks[i].length; j++)
           {
               sum=sum+marks[i][j];
           }
           System.out.println("Student" + i+ ": " + sum);
        }
    }
}