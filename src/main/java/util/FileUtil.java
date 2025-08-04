package util;

import java.io.*;
import java.util.*;

public class FileUtil {
    private static final String FILE_NAME = "data.txt";

    public static void writeLine(String line) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            bw.write(line);
            bw.newLine();
        }
    }

    public static List<String> readLines() throws IOException {
        List<String> lines = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) file.createNewFile();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null)
                lines.add(line);
        }
        return lines;
    }
}
