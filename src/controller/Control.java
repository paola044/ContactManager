/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.util.ArrayList;
import models.Contact;
import models.ContactDirectory;
import persistence.ManagerContacts;
import utils.Utilities;
import views.IoManager;
import views.MainFrame;

/**
 *
 * @author Paola
 */
public class Control {

    private ContactDirectory contactDirectory;
    private IoManager io;
    private MainFrame frame;
    private ActionListener listener;

    public void init() {
        contactDirectory = new ContactDirectory();
        io = new IoManager();
        initListener();
        frame = new MainFrame(listener);

        try {
            loadContactsFromJSON();
            io.showGraphicMessage(Utilities.CONFIRMATION_LOAD_MESSAGE);
        } catch (IOException ex) {
            io.showErrorMessage(Utilities.ERROR_LOAD_MESSAGE + "\n" + ex.getMessage());
        }
    }

    public void initListener() {
        this.listener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String command = e.getActionCommand();
                switch (command) {
                    case "ADD_CONTACT":
                        addContact();
                        break;
                    case "SAVE_JSON": {
                        try {
                            saveContactsToJSON();
                            io.showGraphicMessage(Utilities.CONFIRMATION_SAVE_MESSAGE);
                        } catch (IOException ex) {
                            io.showErrorMessage(Utilities.ERROR_SAVE_MESSAGE + "\n" + ex.getMessage());
                        }
                    }
                    break;
                }
            }
        };
    }

    private void addContact() {
        Contact contact = new Contact(frame.getFirstPanel().getNameInput(), frame.getFirstPanel().getPhoneNumberInput(), frame.getFirstPanel().getEmailInput());
        contactDirectory.addContact(contact); //acá se agrega a la lista
        frame.getCenterPanel().updateTable(contactDirectory.getContacts()); //entonces, se pasa la lista a la tabla, porque ya está agregado el nuevo contacto
        frame.getFirstPanel().clearInputs();
    }

    private void saveContactsToJSON() throws IOException {
        ArrayList<Contact> contacts = contactDirectory.getContacts();
        ManagerContacts.saveContactsToJson(contacts, Utilities.FILE_PATH);
    }

    private void loadContactsFromJSON() throws IOException {
        ArrayList<Contact> contacts = ManagerContacts.readContactsFromJson(Utilities.FILE_PATH);
        contactDirectory.setContacts(contacts);
        frame.getCenterPanel().updateTable(contactDirectory.getContacts());
    }
}
