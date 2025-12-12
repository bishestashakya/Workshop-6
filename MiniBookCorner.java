public class MiniBookCorner
{
    public static void main(String[] args) 
    {
        String[] categories = {"Fiction", "Nepali"};
        String[][] titles = {{"Asahamati"},{"Seto Bagh"}};
        double[][] prices = {{750.0},{500.0}};
        for (int i = 0; i < categories.length; i++) 
        {
            for (int j = 0; j < titles[i].length; j++)
            {
                System.out.println("------------------------");
                System.out.println("Category: " + categories[i]);
                System.out.println("Title: " + titles[i][j]);
                System.out.println("Price: " + prices[i][j]);
            }
        }
    }
}