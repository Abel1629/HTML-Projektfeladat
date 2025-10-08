import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class HtmlCodeGenerator {

    /**
     * It changes the .jpg/.jpeg to .html
     * @param path - path of the photo
     * @return
     */
    private static String photoToHtml(String path){
        String partToDelete = path.substring(path.lastIndexOf("\\")); // this is the part of the path we delete to get the folder
        String fileName = partToDelete.replace("\\", "");
        String[] file = fileName.split("\\.");
        fileName = String.format("%s.html",file[0]);

        return fileName;
    }

    /**
     * It gives back an array containing every photo inside the given folder
     * @param folderPath - path of the folder
     * @return
     */
    private static List<String> getPhotos(String folderPath){
        File file = new File(folderPath);
        File[] files = file.listFiles(); // this is the list of all the files in that folder
        List<String> photoFiles = new ArrayList<>(); // we need only the files which are .jpg/.jpeg

        for (int i = 0; i < files.length; i++){
            if (files[i].getAbsolutePath().contains(".jpg") || files[i].getAbsolutePath().contains(".jpeg")){
                photoFiles.add(files[i].getAbsolutePath()); // we save the path of all the photo files in the folder
            }
        }
        return photoFiles;
    }

    /**
     * It gives back an array containing every folder inside the given folder
     * @param folderPath - path of the folder
     * @return
     */
    private static List<String> getFolders(String folderPath){
        File file = new File(folderPath);
        File[] files = file.listFiles();
        List<String> folderFiles = new ArrayList<>();

        for (int i = 0; i < files.length; i++){
            if (files[i].isDirectory()){
                folderFiles.add(files[i].getAbsolutePath()); // we save the path of all the photo files in the folder
            }
        }

        return folderFiles;
    }

    public static String generateHtml(String path, int depth){
        String partToDelete = path.substring(path.lastIndexOf("\\")); // this is the part of the path we delete to get the folder
        String fileName = partToDelete.replace("\\", ""); // this is the name of the current .jpg/.jpeg file
        String folderPath = path.replace(partToDelete, ""); // this is the folder path where the .jpg/.jpeg file is

        List<String> photoFiles = getPhotos(folderPath);

        String before = ""; // this is the photo alphabetically before the current photo
        String after = ""; // this is the photo alphabetically after the current photo

        for (int i = 0; i < photoFiles.toArray().length; i++) {
            if (photoFiles.get(i).contains(fileName)){
                if (i==0 && i == photoFiles.toArray().length - 1){ // if the folder contains only one photo
                    before = path;
                    after = path;
                }
                else if (i==0){ // if the current photo is the first one in the folder alphabetically
                    before = path;
                    after = photoFiles.get(i+1);
                }
                else if (i == photoFiles.toArray().length - 1) { // if the current photo is the last one in the folder alphabetically
                    before = photoFiles.get(i-1);
                    after = path;
                }
                else {
                    before = photoFiles.get(i-1);
                    after = photoFiles.get(i+1);
                }
            }
        }

        before = photoToHtml(before); // converting the .jpg/.jpeg to .html
        after = photoToHtml(after);

        return htmlScript(fileName, before, after, depth);
    }

    public static String generateIndex(String folderPath, int depth){
        List<String> photoFiles = getPhotos(folderPath);
        List<String> folderFiles = getFolders(folderPath);

        return indexScript(photoFiles, folderFiles, depth);
    }

    private static String htmlScript(String fileName, String before, String after, int depth){
        return "<!DOCTYPE html>\n" +
                "<html lang=\"en\">\n" +
                "  <head>\n" +
                "    <meta charset=\"UTF-8\" />\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\" />\n" +
                "    <title>Photos</title>\n" +
                "<style>\n" +
                "        /* Style for resizing the image */\n" +
                "        .resized-image {\n" +
                "            width: 30%; /* Resize the image to 30% of its original width */\n" +
                "            height: auto; /* Maintain aspect ratio */\n" +
                "        }\n" +
                "        body {\n" +
                "            margin: 0px;\n" +
                "            padding: 10px;\n" +
                "        }\n" +
                "    </style>" +
                "  </head>\n" +
                "  <body>\n" +
                startPage(depth) +
                "    <div>\n" +
                "      <p><a href=\"./index.html\">^^</a></p>\n" +
                "      <p>\n" +
                "        <a href=\"./" + before + "\">&lt;&lt;</a>\n" + fileName +
                "        <a href=\"./" + after + "\">&gt;&gt;</a>\n" +
                "      </p>\n" +
                "      <a href=\"" + after + "\">" +
                "        <img src=\"./" + fileName + "\" alt=\"image\" class=\"resized-image\"/>\n" +
                "      </a>" +
                "    </div>\n" +
                "  </body>\n" +
                "</html>";
    }

    private static String indexScript(List<String> photoFiles, List<String> folderFiles, int depth){
        String back = "";

        if (depth != 0)
            back = back.concat(
                    "        <li>\n" +
                        "          <a href=\"../index.html\">&lt;&lt;</a>\n" +
                        "        </li\n>"
            );

        String html =
                "<!DOCTYPE html>\n" +
                "<html lang=\"en\">\n" +
                "  <head>\n" +
                "    <meta charset=\"UTF-8\" />\n" +
                "    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\" />\n" +
                "    <title>Photos</title>\n" +
                "    <style>\n" +
                "      ul {\n" +
                "        list-style-type: circle;\n" +
                "      }\n" +
                "      .lined-div {\n" +
                "            border-bottom: 2px solid black; /* Bottom border */\n" +
                "            padding: 10px; /* Inner spacing */\n" +
                "        }\n" +

                "       body {\n" +
                "           margin: 0; /* Avoid body margin interference */\n" +
                "           padding: 10px; /* Optional: add space around all elements */\n" +
                "       }\n" +
                "    </style>\n" +
                "  </head>\n" +
                "  <body>\n" +
                startPage(depth) +
                "    <div class=\"lined-div\">\n" +
                "      <h1>Directories:</h1>\n" +
                "      <ul>\n" +
                back;

        for (String folder : folderFiles){

            String innerFolder = folder.substring(folder.lastIndexOf("\\"));
            innerFolder = innerFolder.replace("\\","");

            html = html.concat(
                    "<li>\n" +
                        "  <a href=\"./" + innerFolder + "/index.html\">" +  innerFolder + "</a>\n" +
                        "</li>\n"
            );
        }

        html = html.concat(
                "</ul>\n" +
                    "    </div>\n" +
                    "    <div class=\"lined-div\">\n" +
                    "      <h1>Images2</h1>\n" +
                    "      <ul>\n"
        );

        for (String photo : photoFiles){

            String innerPhoto = photoToHtml(photo);

            String partToDelete = photo.substring(photo.lastIndexOf("\\")); // this is the part of the path we delete to get the folder
            String fileName = partToDelete.replace("\\", "");

            html = html.concat(
                    "<li>\n" +
                            "  <a href=\"./" + innerPhoto + "\">" +  fileName + "</a>\n" +
                            "</li>"
            );
        }

        html = html.concat(
                "</ul>\n" +
                    "    </div>\n" +
                    "  </body>\n" +
                    "</html>\n"
        );

        return html;
    }

    private static String startPage(int depth){
        String back = "";

        for (int i=0;i<depth;i++){
            back = back.concat("../");
        }

        return
                "<div class=\"lined-div\">\n" +
                "  <a href=\"" + back + "index.html\"><h1>Start page</h1></a>\n" +
                "</div>\n";
    }
}
