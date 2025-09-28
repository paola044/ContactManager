/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package views;

import java.awt.BorderLayout;
import java.awt.event.ActionListener;
import javax.accessibility.AccessibleContext;
import javax.swing.JFrame;

/**
 *
 * @author Paola
 */
public class MainFrame extends JFrame {

    private ActionListener listener;
    private FirstPanel firstPanel;
    private CenterPanel centerPanel;
    private LowerPanel lowerPanel;

    public MainFrame(ActionListener listener) {
        super("Contact Manager");
        this.listener = listener;
        this.setSize(600, 500);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        initComponents();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    private void initComponents() {
    firstPanel = new FirstPanel(listener);
    centerPanel = new CenterPanel();
    lowerPanel = new LowerPanel(listener);

    // Por ejemplo con BorderLayout
    this.setLayout(new BorderLayout());
    this.add(firstPanel, BorderLayout.NORTH);
    this.add(centerPanel, BorderLayout.CENTER);
    this.add(lowerPanel, BorderLayout.SOUTH);
    }

    public FirstPanel getFirstPanel() {
        return firstPanel;
    }

    public CenterPanel getCenterPanel() {
        return centerPanel;
    }

    public LowerPanel getLowerPanel() {
        return lowerPanel;
    }
}
