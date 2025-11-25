import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import static java.nio.file.StandardOpenOption.CREATE;
import javax.swing.*;

public class FileInspector {
    public static void main(String [] args) {

        JFileChooser chooser = new JFileChooser();
        File currentDirectory = new File(System.getProperty("user.dir"));
        chooser.setCurrentDirectory(currentDirectory);

        int charCount = 0;
        int lineCount = 0;
        int wordCount = 0;
        File selectedFile = null;
        if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            selectedFile = chooser.getSelectedFile();
            Path filePath = selectedFile.toPath();
            try {
                InputStream in = new BufferedInputStream(Files.newInputStream(filePath, CREATE));
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));
                String rec;
                while ((rec = reader.readLine()) != null) {
                    lineCount++;
                    charCount += rec.length();
                    String[] words = rec.trim().split("\\s+");
                    wordCount += words.length;
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            JOptionPane.showMessageDialog(null, "please select a file");
        }
        System.out.println("You are viewing " + selectedFile.getName());
        System.out.println("There are " + lineCount + " lines in the code");
        System.out.println("There are " + wordCount + " words in the code");
        System.out.println("There are " + charCount + " charecters in the code");


    }
}
