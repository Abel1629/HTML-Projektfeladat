import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Delete {
    private File file;
    private String filePath;

    public Delete(String[] args) {
        this.filePath = getFilePath(args); // it gets the file path from the given argument
        this.file = new File(filePath);
        deleteFiles(file);
    }

    private void deleteFiles(File file) {

        if(file.isFile() && file.getAbsolutePath().endsWith(".html")) { // checks if the given path is a file
            try {
                Files.delete(Paths.get(file.getAbsolutePath()));
                System.out.println(file.getAbsolutePath() + " deleted!");
            }
            catch (IOException e){
                System.out.println(e.getMessage());
            }
        }

        else if (file.isDirectory()){ // if the path is a directory
            File[] files = file.listFiles(); // getting the list of sub files
            try{
                for (File file1 : files){
                    deleteFiles(file1); // recursive call
                }
            }
            catch (NullPointerException e){
                System.out.println(e.getMessage());
            }
        }

    }

    private String getFilePath(String[] args){
        String path = "";
        try {
            if (args[0].contains(".")){ // if the path is a pointing to a file
                System.out.println("The given argument needs to contain the file name!");
                System.exit(-1);
            }

            else if (args.length > 1){ // if there are too many arguments
                System.out.println("You passed too many argument(one needed)!");
                System.exit(-1);
            }

            else {
                path = args[0];
            }
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("You need to give only one parameter!");
            System.exit(-1);
        }

        return path;

    }
}
