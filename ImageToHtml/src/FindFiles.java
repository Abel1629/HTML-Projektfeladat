import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;

public class FindFiles {
    private File file;
    private String filePath;

    public FindFiles(String[] args) {
        this.filePath = getFilePath(args); // it gets the file path from the given argument
        this.file = new File(filePath);
        generateFiles(); // it generates the html files
    }

    private void generateFiles(){
        System.out.println("Generating files...");
        findFile(file, 0);
        System.out.println("File generation complete!");
    }

    private void generateIndex(String path, int depth){
        try{
            PrintWriter writer = new PrintWriter(String.format("%s/index.html", path), StandardCharsets.UTF_8);

            String html = HtmlCodeGenerator.generateIndex(path, depth);
            writer.print(html);

            writer.close();
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }
    }

    private void generateHtml(String path, int depth){
        try{
            String[] paths = path.split("\\."); // to delete the .jpg or .jpeg
            PrintWriter writer = new PrintWriter(String.format("%s.html", paths[0]), StandardCharsets.UTF_8); // generating the file

            String html = HtmlCodeGenerator.generateHtml(path, depth);
            writer.print(html);

            writer.close();
        }
        catch (IOException e){
            System.out.println(e.getMessage());
        }
    }

    private void findFile(File file, int depth){
        if(file.isFile() && (file.getAbsolutePath().endsWith(".jpg") || file.getAbsolutePath().endsWith(".jpeg"))) { // checks if the given path is a file
            generateHtml(file.getAbsolutePath(), depth - 1);
        }

        else if (file.isFile()){ // if the file is already a .html, it will not multiply

        }

        else if (file.isDirectory()){ // if the path is a directory
            generateIndex(file.getAbsolutePath(), depth); // generating the index.html
            System.out.println(file.getAbsolutePath() + ": changes made");
            File[] files = file.listFiles(); // getting the list of sub files
            try{
                for (File file1 : files){
                    findFile(file1, depth + 1); // recursive call
                }

            }
            catch (NullPointerException e){
                System.out.println(e.getMessage());
            }
        }

        else { // if the path is wrong
            System.out.println("The given path is not found!");
            System.exit(-1);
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
