package com.apps.addressbookapp.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class AddressBook {

	// UC - 5: Use collection class to store multiple contacts
    private List<Contact> contacts = new ArrayList<>();

    // UC - 2: Ability to create contact in address book
    public void addContact(Contact contact) {
        contacts.add(contact);
    }

    // UC - 3: Edit existing contact using first name
    public void editContact(String firstName) {
        for (Contact contact : contacts) {
            if (contact.getFirstName().equals(firstName)) {
                Scanner scanner = new Scanner(System.in);

                System.out.println("Enter new address:");
                contact.setAddress(scanner.nextLine());

                System.out.println("Enter new city:");
                contact.setCity(scanner.nextLine());

                System.out.println("Enter new state:");
                contact.setState(scanner.nextLine());

                System.out.println("Enter new zip:");
                contact.setZip(scanner.nextLine());

                System.out.println("Enter new phone:");
                contact.setPhoneNumber(scanner.nextLine());

                System.out.println("Enter new email:");
                contact.setEmail(scanner.nextLine());

                System.out.println("Contact updated.");
                return;
            }
        }

        System.out.println("Contact not found.");
    }
    
    // UC - 4
    public void deleteContact(String firstName) {

        Contact contactToDelete = null;

        for (Contact contact : contacts) {
            if (contact.getFirstName().equals(firstName)) {
                contactToDelete = contact;
                break;
            }
        }

        if (contactToDelete != null) {
            contacts.remove(contactToDelete);
            System.out.println("Contact deleted successfully.");
        } else {
            System.out.println("Contact not found.");
        }
    }
    
    public void displayContacts() {
        for (Contact contact : contacts) {
            System.out.println(contact);
        }
    }
}