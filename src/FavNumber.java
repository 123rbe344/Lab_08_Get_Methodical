import java.util.Scanner;
public class FavNumber
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int favInt = SafeInput.getInt(in, "Enter fav int --> ");
        double favDouble = SafeInput.getDouble(in, "Enter fav double --> ");
        System.out.println("\nYour fav int -->" + favInt);
        System.out.println("Your fav double -->" + favDouble);
        in.close();
    }
}