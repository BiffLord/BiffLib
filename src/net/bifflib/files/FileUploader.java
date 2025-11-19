package net.bifflib.files;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class FileUploader {
    public static void uploadFile(String Filepath, List<String> contents) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(Filepath));
        contents.forEach(x -> {
            try {
                writer.write(x+"\n");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });
        writer.close();
    }
}
