import java.util.Scanner;
public class Reggie
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        String ssn;
        String mNumber;
        String menuChoice;
        ssn = SafeInput.getRegExString(in,
                "Enter SSN in 123-45-6789 Form --> ",
                "^\\d{3}-\\d{2}-\\d{4}$");
        mNumber = SafeInput.getRegExString(in,
                "Enter UC Student M num --> ",
                "^(M|m)\\d{8}$");
        menuChoice = SafeInput.getRegExString(in,
                "Enter menu choice O,S,V,Q --> ",
                "^[OoSsVvQq]$");
        System.out.println("\nSSN --> " + ssn);
        System.out.println("M Number --> " + mNumber);
        System.out.println("Menu Choice --> " + menuChoice);
        in.close();
    }
}