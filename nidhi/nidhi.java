import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class nidhi{
    public static void main(String [] args){
LocalDateTime myobj = LocalDateTime.now();
DateTimeFormatter formatobj = DateTimeFormatter.ofPattern("E, dd-MMM-YY  hh:mm:ms");
String form = myobj.format(formatobj);
        System.out.println(myobj);
     System.out.println(form);

    }
}