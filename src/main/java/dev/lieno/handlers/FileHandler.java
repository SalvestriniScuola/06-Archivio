package dev.lieno.handlers;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;

import dev.lieno.Main;

public class FileHandler {
    
    private final File fileFolder;
    private final Map<String, String> allowedExtentions;

    public FileHandler(String fileFolder) {
        this.fileFolder = new File(fileFolder);
        this.allowedExtentions = Main.getAllowedExtentions();
    }

    private String findFile(String file_name) throws FileNotFoundException{
        for (String extention: allowedExtentions.keySet()) {
            File file = new File(fileFolder, (file_name + "." + extention) );

            if(file.exists())
                return file_name + "." + extention;
        }

        throw new FileNotFoundException();
    }

    public String getFileType(String file_name) throws FileNotFoundException {
        return findFile(file_name).split(".")[1];
    }

    public String readFile(String file_name) throws FileNotFoundException {
        String file_path = findFile(file_name);

        File file = new File(fileFolder, file_path);
        String result = "";

        try (
            BufferedReader fileReader = new BufferedReader(new FileReader(file));
        ) { 
            String line = fileReader.readLine();
            

            while (line != null) {
                result += line + "\n";

                line = fileReader.readLine();
            }


        } catch(IOException e) {
            e.printStackTrace();
        }

        return result;
    }
}