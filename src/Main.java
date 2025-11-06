import java.io.FileNotFoundException;

public class Main
{
    public static void main(String[] args) throws FileNotFoundException
    {
        System.out.println(APCalendar.numberOfLeapYears(2000, 2025));
        System.out.println(APCalendar.dayOfWeek(1,5,2019));
        System.out.println(APCalendar.dayOfWeek(1,10,2019));
    }
}
