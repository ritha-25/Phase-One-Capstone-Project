package Lab1.service;

import java.io.*;

public class FileService {
    private String filename = "accounts.txt";

    public void save(String accountData) {
        try (FileWriter fw = new FileWriter(filename, true);
             BufferedWriter bw = new BufferedWriter(fw)) {
            bw.write(accountData);
            bw.newLine();
            System.out.println("Saved to file: " + accountData);
        } catch (IOException e) {
            System.out.println("can't save: " + e.getMessage());
        }
    }

    public void readAll() {
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            System.out.println("\n SAVED ACCOUNTS ");
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("No accounts saved ");
        }
    }
}
