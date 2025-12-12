
/**
 * Write a description of class MiniSeating2D here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MiniSeating2D
{
    public static void main(String[] args)
    {
        String[][] seat= new String[2][3];
        seat[0][0]= "Bishesta";
        seat[0][1]= "Prapti";
        seat[0][2]= "James";
        for (int i=0; i<2; i++)
        {
            for (int j=0; j<3; j++)
            {
                if (seat[i][j]==null || seat[i][j].isEmpty())
                {
                    System.out.print("[Empty]" + " ");
                }
                else
                {
                    System.out.print(seat[i][j] + " ");
                }
            }
            System.out.println();
        }
    }
}