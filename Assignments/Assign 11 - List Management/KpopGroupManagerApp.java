
import java.io.*;
import java.util.*;
import javax.crypto.SecretKey;

/*♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪

    File: KpopGroupManagerApp.java
    Date: Mar 17, 2025
 Purpose: 
  Author: Tanushka Nandanapalli

♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪❤❤❤♪♪♪*/
public class KpopGroupManagerApp {

    //instance variables
    private ArrayList<KpopGroup> groups;
    private Scanner scanner;
    private boolean dataChanged;
    private SecretKey secretKey;

    public KpopGroupManagerApp() throws Exception {
        groups = new ArrayList<>();
        scanner = new Scanner(System.in);
        dataChanged = false;
        loadSecretKey();
    }

    public void run() throws Exception {
        loadFromFile();
        boolean running = true;
        while (running) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); //consume newline
            switch (choice) {
                case 1 ->
                    displayGroups();
                case 2 ->
                    addGroup();
                case 3 ->
                    editGroup();
                case 4 ->
                    deleteGroup();
                case 5 ->
                    sortGroups();
                case 6 ->
                    saveToFile();
                case 7 ->
                    running = false;
                default ->
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        promptSaveBeforeExit();
    }

    private void displayMenu() {
        System.out.println("K-POP Groups Manager by Tanushka Nandanapalli");
        System.out.println("1. Display Groups");
        System.out.println("2. Add group");
        System.out.println("3. Edit group");
        System.out.println("4. Delete group");
        System.out.println("5. Sort Groups");
        System.out.println("6. Save to File");
        System.out.println("7. Exit");
    }

    public void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("kpopgroups.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    String decryptedData = BlowfishEncryption.decrypt(line, secretKey);
                    String [] data = decryptedData.split("\\|");
                    if (data.length == 5) {
                        KpopGroup group = new KpopGroup (data[0], Integer.parseInt(data[1]), Integer.parseInt(data[2]), data[3], Integer.parseInt(data[4]));
                        groups.add(group);
                    }
                } catch (Exception e) {
                    System.out.println("Skipping corrupted line: " + e.getMessage());
                    System.out.println("Loaded and Decrypted " + groups.size() + " K-POP groups.");
                }
            }
            System.out.println("Loaded " + groups.size() + " K-POP groups from file.");
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }

    public void displayGroups() {
        System.out.println("\nK-POP Groups List: ");
        System.out.format("%-5s %-20s %-10s %-10s %-20s %10s%n", "No.", "Name", "Debut Year", "Members", "Company", "Popularity");
        System.out.println("-".repeat(85));

        for (int i = 0; i < groups.size(); i++) {
            KpopGroup group = groups.get(i);
            System.out.format("%-5d %s%n", (i + 1), group.toString());
        }
    }

    public void addGroup() {
        System.out.println("\nEnter details for the new K-POP group: ");

        System.out.print("Group Name: ");
        String name = scanner.nextLine();

        System.out.print("Debut Year: ");
        int debutYear = scanner.nextInt();
        scanner.nextLine(); // consume nextline

        System.out.print("Number of Members: ");
        int memberCount = scanner.nextInt();
        scanner.nextLine(); //consume nextline

        System.out.print("Company: ");
        String company = scanner.nextLine();

        System.out.print("Popularity Score (0 - 100): ");
        int popularityScore = scanner.nextInt();
        scanner.nextLine(); // consume nextline

        //create new group with given info
        KpopGroup newGroup = new KpopGroup(name, debutYear, memberCount, company, popularityScore);
        groups.add(newGroup);
        dataChanged = true;

        System.out.println("K-POP group added successfully!");
    }

    public void editGroup() {
        System.out.println("\nEnter the number of the group to edit: ");
        int groupNumber = scanner.nextInt();
        scanner.nextLine(); //consume nextline

        if (groupNumber > 0 && groupNumber <= groups.size()) {
            KpopGroup groupToEdit = groups.get(groupNumber - 1);

            System.out.println("Editing group: " + groupToEdit.getName());
            System.out.print("Enter new Group Name (or press Enter to keep current): ");
            String name = scanner.nextLine();
            if (!name.isEmpty()) {
                groupToEdit.setName(name);
            }

            System.out.print("Enter new Debut Year (or press Enter to keep current): ");
            String debutYearStr = scanner.nextLine();
            if (!debutYearStr.isEmpty()) {
                groupToEdit.setDebutYear(Integer.parseInt(debutYearStr));
            }

            System.out.print("Enter new Number of Members (or press Eneter to keep current): ");
            String memberCountStr = scanner.nextLine();
            if (!memberCountStr.isEmpty()) {
                groupToEdit.setMemberCount(Integer.parseInt(memberCountStr));
            }

            System.out.print("Enter new Company (or press Enter to keep current): ");
            String company = scanner.nextLine();
            if (!company.isEmpty()) {
                groupToEdit.setCompany(company);
            }

            System.out.print("Enter new Popularity Score (0 - 100) (or press Enter to keep current): ");
            String popularityScoreStr = scanner.nextLine();
            if (!popularityScoreStr.isEmpty()) {
                groupToEdit.setPopularityScore(Integer.parseInt(popularityScoreStr));
            }

            dataChanged = true;

            System.out.println("Group updated successfully!");
        } else {
            System.out.println("Invalid group number.");
        }
    }

    public void deleteGroup() {
        System.out.print("\nEnter the number of the group to delete: ");
        int groupNumber = scanner.nextInt();
        scanner.nextLine(); //consume nextline

        if (groupNumber > 0 && groupNumber <= groups.size()) {
            KpopGroup groupToDelete = groups.remove(groupNumber - 1);
            dataChanged = true;

            System.out.println("Group " + groupToDelete.getName() + " delated successfully!");
        } else {
            System.out.println("Invalid group number.");
        }
    }

    public void sortGroups() {
        System.out.println("\nHow do you want to sort the K-POP groups?");
        System.out.println("1. By Default");
        System.out.println("2. By Debut Year");
        System.out.println("3. By Name");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        switch (choice) {
            case 1 -> {
                Collections.sort(groups);
                groups.sort(Comparator.reverseOrder());
                System.out.println("Sorted by Default");
            }
            case 2 -> {
                groups.sort(Comparator.comparingInt(KpopGroup::getDebutYear));
                System.out.println("Sorted by Debut Year.");
            }
            case 3 -> {
                groups.sort(Comparator.comparing(KpopGroup::getPopularityScore));
                System.out.println("Sorted by Name.");
            }
            default -> {
                System.out.println("Invalid choice. Sorting by default (Popularity Score, Debut Year, and Name).");
                Collections.sort(groups);
            }
        }
    }

    public void saveToFile() throws Exception {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("kpopgroups.txt"))) {
            for (KpopGroup group : groups) {
                String encryptedData = BlowfishEncryption.encrypt(group.toStringForEncrypt(), secretKey);
                writer.write(encryptedData);
                writer.newLine();
            }
            dataChanged = false;
            System.out.println("Saved and encrypted " + groups.size() + " K-POP groups to file.");
        } catch (Exception e) {
            System.out.println("Error saving file: " + e.getMessage());
        }

        // Archive the list to a separate file for safety
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("kpopgroups.bak"))) {
            for (KpopGroup group : groups) {
                String encryptedData = BlowfishEncryption.encrypt(group.toStringForEncrypt(), secretKey);
                writer.write(encryptedData);
                writer.newLine();
            }
            dataChanged = false;
            System.out.println("Saved and encrypted " + groups.size() + " K-POP groups to backup.");
        } catch (Exception e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }
    
    private void loadSecretKey() throws Exception {
        File keyFile = new File("blowfish.key");
        if (keyFile.exists()) {
            BufferedReader reader = new BufferedReader(new FileReader(keyFile));
            String keyString = reader.readLine();
            reader.close();
            secretKey = BlowfishEncryption.stringToKey(keyString);
            System.out.println("Encryption key loaded.");
        } else {
            secretKey = BlowfishEncryption.generateKey(128); // BF uses 32 - 448-bit keys
            saveSecretKey();
            System.out.println("New encryption key generated.");
        }
    }
    
    private void saveSecretKey() throws Exception {
        BufferedWriter writer = new BufferedWriter(new FileWriter("blowfish.key"));
        
        writer.write(BlowfishEncryption.keyToString(secretKey));
        writer.close();
        System.out.println("Encryption key saved.");
    }

    public void promptSaveBeforeExit() throws Exception {
        if (dataChanged) {
            System.out.print("Do you want to save changes before exiting? (y/n): ");
            String choice = scanner.nextLine();
            if (choice.equalsIgnoreCase("y")) {
                saveToFile();
            }
        }
        System.out.println("Exiting program. Goodbye!");
    }

    public static void main(String[] args) throws Exception {
        KpopGroupManagerApp app = new KpopGroupManagerApp();
        app.run();
    }

}
