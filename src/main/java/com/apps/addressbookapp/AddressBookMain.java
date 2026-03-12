package com.apps.addressbookapp;

import java.util.Scanner;
import com.apps.addressbookapp.model.AddressBook;
import com.apps.addressbookapp.model.Contact;

public class AddressBookMain {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        AddressBook addressBook = new AddressBook();

        boolean running = true;

        while (running) {

            System.out.println("\nAddress Book Menu");
            System.out.println("1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. View Contacts");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            String input = scanner.nextLine();
            int choice = Integer.parseInt(input); 

            switch (choice) {

                case 1:
                    System.out.println("Enter First Name:");
                    String firstName = scanner.nextLine();

                    System.out.println("Enter Last Name:");
                    String lastName = scanner.nextLine();

                    System.out.println("Enter Address:");
                    String address = scanner.nextLine();

                    System.out.println("Enter City:");
                    String city = scanner.nextLine();

                    System.out.println("Enter State:");
                    String state = scanner.nextLine();

                    System.out.println("Enter Zip:");
                    String zip = scanner.nextLine();

                    System.out.println("Enter Phone Number:");
                    String phone = scanner.nextLine();

                    System.out.println("Enter Email:");
                    String email = scanner.nextLine();

                    Contact contact = new Contact(firstName, lastName, address, city, state, zip, phone, email);
                    addressBook.addContact(contact);

                    System.out.println("Contact added successfully.");
                    break;

                case 2:
                    System.out.println("Enter First Name of contact to edit:");
                    String nameToEdit = scanner.nextLine();
                    addressBook.editContact(nameToEdit);
                    break;

                case 3:
                    System.out.println("Enter First Name of contact to delete:");
                    String nameToDelete = scanner.nextLine();
                    addressBook.deleteContact(nameToDelete);
                    break;

                case 4:
                    addressBook.displayContacts();
                    break;

                case 5:
                    running = false;
                    System.out.println("Exiting Address Book...");
                    break;

                default:
                    System.out.println("Invalid option.");
            }
        }

        scanner.close();
    }
}