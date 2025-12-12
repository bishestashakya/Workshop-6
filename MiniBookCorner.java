public class MiniBookCorner
{
    public static void main(String[] args) 
    {
        String[] categories = {"Fiction", "Nepali"};
        String[][] titles = {{"Asahamati"},{"Yodha"}};
        double[][] prices = {{900},{500}};
        for (int i = 0; i < categories.length; i++) 
        {
            for (int j = 0; j < titles[i].length; j++)
            {
                System.out.println("------------------------");
                System.out.println("Category: " + categories[i]);
                System.out.println("Title: " + titles[i][j]);
                System.out.printf("Price: %.2f \n" , prices[i][j]);
            }

        }
        System.out.println("------------------------");
    }
}