import java.util.ArrayList;
import java.util.Scanner;
import javax.swing.*;
import java.io.*;
public class DataSaver {
    public static void main(String[] args) {
        boolean result;
        ArrayList<String> ArrList = new ArrayList<>(); // <-- moved here
        Scanner in = new Scanner(System.in);
        do {
            String firstName = "";
            String lastName = "";
            String id = "";
            String email = "";
            String yob = "";

                firstName = SafeInput.getNonZeroLenString(in, "Enter a name");
                lastName = SafeInput.getNonZeroLenString(in, "Enter a last name");
                id = SafeInput.getRegExString(in, "Enter your ID", "\\d{6}");
                email = SafeInput.getRegExString(in, "Enter your email", "^(.+)@(\\S+)$");
                yob = SafeInput.getRegExString(in, "Enter your Year of Birth", "\\d{4}");

            String test = String.format("%-8s %-15s %-15s %-25s %-6s", id, firstName, lastName, email, yob);
            ArrList.add(test);
            result = SafeInput.getYNConfirm(in, "Are you finished?");
        } while (!result);
        System.out.printf("\n%-8s %-15s %-15s %-25s %-6s\n", "ID", "First", "Last", "Email", "YOB");
        for (String rec : ArrList) {
            System.out.println(rec);
        }
        try (PrintWriter out = new PrintWriter(new FileWriter("Data.txt"))) {
            out.printf("%-8s %-15s %-15s %-25s %-6s\n", "ID", "First", "Last", "Email", "YOB");
            for (String rec : ArrList) {
                out.println(rec);
            }
            System.out.println("\nData successfully saved to UserData.txt");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}