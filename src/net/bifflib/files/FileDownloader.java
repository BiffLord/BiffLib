package net.bifflib.files;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class FileDownloader {
    public static List<String> loadFile(String Filepath){
        try {
            List<String> contents = new ArrayList<>();
            String line;
            BufferedReader reader = new BufferedReader(new FileReader(Filepath));
            while ((line = reader.readLine()) != null) {
                contents.add(line);
            }
            reader.close();
            return contents;
        } catch (IOException ioe){
            throw new RuntimeException(ioe);
        }

    }
}