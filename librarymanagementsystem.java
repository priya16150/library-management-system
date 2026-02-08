import java.util.*;
import java.time.*;
import java.time.format.*;
//interface use pani rule fix panurom
interface FineRule {
    int fineperday = 5;
}
//exception ah customize panura process
class InvalidDataException extends Exception {
    InvalidDataException(String msg) {
        super(msg);
    }
}
//abstraction class create panurom
abstract class LibraryItem {
    protected String bookName;

    LibraryItem(String bookName) {
        this.bookName = bookName;
    }

    abstract int calculateFine(LocalDate duedate, LocalDate returndate)
            throws InvalidDataException;
}
// intha place la inheritance use panurom
class Book extends LibraryItem implements FineRule {

    Book(String bookName) {
        super(bookName);
    }
//polymorphism use panurom 
    int calculateFine(LocalDate duedate, LocalDate returndate)
            throws InvalidDataException {
//isBefore ethuku na Late illa nu confirm panna use panurom
        if (returndate.isBefore(duedate)) {
            return 0;
        }
//toEpochDay convert panu LocalDate ah Numberof days ku
        long lateDays =
                returndate.toEpochDay() - duedate.toEpochDay();
        return (int) lateDays * fineperday;
    }
}

public class librarymanagementsystem {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        try {
            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern("dd/MM/yyyy");

            System.out.print("Enter book name: ");
            String name = in.nextLine();

            System.out.print("Enter due date : ");
            LocalDate duedate =
                    LocalDate.parse(in.nextLine(), formatter);
//parse means text ah read panuro
            System.out.print("Enter return date : ");
            LocalDate returndate =
                    LocalDate.parse(in.nextLine(), formatter);
// again polymorphism use panurom
            LibraryItem item = new Book(name);
            int fine = item.calculateFine(duedate, returndate);

            System.out.println("Book name : " + name);
            System.out.println("Fine amount : " + fine);
        }
        catch (DateTimeParseException e) {
            System.out.println("Invalid date format!");
        }
        catch (InvalidDataException e) {
            System.out.println("Error : " + e.getMessage());
        }
        finally {
            in.close();
        }
    }
}
