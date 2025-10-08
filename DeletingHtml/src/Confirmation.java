import java.util.Scanner;

public class Confirmation {
    public static void confirm(String path){
        System.out.println("Are you sure you want to delete recursively all the .html files inside the folder: " + path + " ?");
        System.out.println("(yes/no)");
        Scanner scanner = new Scanner(System.in);

        String answer = scanner.next();

        if (answer.equals("yes"))
            System.out.println("File deletion...");

        else {
            System.out.println("File deletion aborted");
            System.exit(0);
        }
    }
}
