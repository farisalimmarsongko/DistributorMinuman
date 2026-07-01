/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import javax.swing.*;

public class MenuUtama extends JFrame {

    JButton btnDistributor = new JButton("Data Distributor");
    JButton btnLogout = new JButton("Logout");

    public MenuUtama() {

        setTitle("Menu Utama");
        setSize(300, 200);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        btnDistributor.setBounds(50, 30, 180, 30);
        btnLogout.setBounds(50, 80, 180, 30);

        add(btnDistributor);
        add(btnLogout);

        btnDistributor.addActionListener(e -> {
            new DistributorForm().setVisible(true);
        });

        btnLogout.addActionListener(e -> {
            dispose();
            new LoginForm().setVisible(true);
        });

    }

}