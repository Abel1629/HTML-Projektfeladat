public class Main {
    public static void main(String[] args) {
        try {
            Confirmation.confirm(args[0]);
            var delete = new Delete(args);
            System.out.println("All files deleted succesfully!");
        }
        catch (Exception e){
            System.out.println("Some error occured!");
        }
    }
}