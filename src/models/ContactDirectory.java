/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

import java.util.ArrayList;

/**
 *
 * @author Paola
 */
public class ContactDirectory {
    private ArrayList<Contact>contacts;

    public ContactDirectory(ArrayList<Contact> contacts) {
        this.contacts = contacts;
    }

    public ContactDirectory() {
        contacts = new ArrayList<Contact>();
    }
    
    public void addContact(Contact contact){
        contacts.add(contact);
    }

    public ArrayList<Contact> getContacts() {
        return contacts;
    }

    public void setContacts(ArrayList<Contact> contacts) {
        this.contacts = contacts;
    }
    
}
