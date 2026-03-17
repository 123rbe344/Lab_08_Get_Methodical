import java.util.Scanner;
public class BirthDateTime
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int y;
        int mo;
        int d;
        int h;
        int m;
        int maxD;
        y = SafeInput.getRangedInt(in, "Enter birth year", 1950, 2015);
        mo = SafeInput.getRangedInt(in, "Enter birth month", 1, 12);
        switch(mo)
        {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                maxD = 31;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                maxD = 30;
                break;
            case 2:
                maxD = 29;
                break;
            default:
                maxD = 31;
        }
        d = SafeInput.getRangedInt(in, "Enter birth day --> ", 1, maxD);
        h = SafeInput.getRangedInt(in, "Enter birth hour --> ", 1, 24);
        m = SafeInput.getRangedInt(in, "Enter birth minute --> ", 1, 59);
        System.out.println("\nBirth Date and Time:");
        System.out.println(mo + "/" + d + "/" + y + " " + h + ":" + m);
        in.close();
    }
}