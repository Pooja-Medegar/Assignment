package FileHandling;

import java.io.*;
import java.util.*;

enum Type { FRIEND, FAMILY, WORK, OTHER }

class Contact {
    String name, number;
    Type type;

    Contact(String n, Type t, String num) {
        name = n;
        type = t;
        number = num;
    }

    public String toString() {
        return name + "," + type + "," + number;
    }
}

public class PhoneBook {
    static final String FILE = "contacts.txt";
    static ArrayList<Contact> list = new ArrayList<>();

    public static void main(String[] args) {
        load();
        Scanner sc = new Scanner(System.in);
        int ch;

        do {
            System.out.println("\n1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Display All Contacts");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1:
                    System.out.print("Enter name: ");
                    String n = sc.nextLine();
                    System.out.print("Enter type (FRIEND/FAMILY/WORK/OTHER): ");
                    Type t = Type.valueOf(sc.nextLine().toUpperCase());
                    System.out.print("Enter number: ");
                    String num = sc.nextLine();
                    list.add(new Contact(n, t, num));
                    save();
                    System.out.println("Contact added successfully.");
                    break;

                case 2:
                    System.out.print("Enter name to search: ");
                    String s = sc.nextLine();
                    boolean found = false;
                    for (Contact c : list) {
                        if (c.name.equalsIgnoreCase(s)) {
                            System.out.println(c.name + " (" + c.type + "): " + c.number);
                            found = true;
                        }
                    }
                    if (!found) System.out.println("Contact not found.");
                    break;

                case 3:
                    System.out.print("Enter name to delete: ");
                    String d = sc.nextLine();
                    list.removeIf(c -> c.name.equalsIgnoreCase(d));
                    save();
                    System.out.println("Contact deleted (if it existed).");
                    break;

                case 4:
                    System.out.println("\nAll Contacts:");
                    if (list.isEmpty()) System.out.println("No contacts available.");
                    else {
                        for (Contact c : list)
                            System.out.println(c.name + " (" + c.type + "): " + c.number);
                    }
                    break;

                case 5:
                    System.out.println("Exiting Phone Book...");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (ch != 5);
        sc.close();
    }

    static void save() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE))) {
            for (Contact c : list)
                bw.write(c + "\n");
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    static void load() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] p = line.split(",");
                list.add(new Contact(p[0], Type.valueOf(p[1]), p[2]));
            }
        } catch (FileNotFoundException e) {
            // file not yet created, ignore
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage());
        }
    }
}

