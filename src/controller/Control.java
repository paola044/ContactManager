/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import models.ContactDirectory;
import views.MainFrame;

/**
 *
 * @author Paola
 */
public class Control {

    private ContactDirectory contactDirectory;
    private MainFrame frame;
    private ActionListener listener;
    
     public void init() {
        initListener();
        frame = new MainFrame(listener);
    }

    public void initListener() {
        this.listener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String command = e.getActionCommand();
                switch (command) {
                    case "ADD_CONTACT":

                        break;
                    case "SAVE_JSON":

                        break;
                    case "LOAD_JSON":

                        break;
                }
            }
        };
    }
    
    private void addContact(){
       // contactDirectory.addContact(); falta pasar el parámetro de tipo Contact
    }
}
