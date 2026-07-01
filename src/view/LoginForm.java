/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import dao.UserDAO;
import model.User;

import javax.swing.*;

public class LoginForm extends JFrame {

    JLabel lblUser = new JLabel("Username");
    JLabel lblPass = new JLabel("Password");

    JTextField txtUser = new JTextField();
    JPasswordField txtPass = new JPasswordField();

    JButton btnLogin = new JButton("Login");

    public LoginForm() {

        setTitle("Login");
        setSize(300, 200);
        setLayout(null);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        lblUser.setBounds(20, 20, 100, 25);
        txtUser.setBounds(120, 20, 120, 25);

        lblPass.setBounds(20, 60, 100, 25);
        txtPass.setBounds(120, 60, 120, 25);

        btnLogin.setBounds(90, 100, 100, 30);

        add(lblUser);
        add(txtUser);
        add(lblPass);
        add(txtPass);
        add(btnLogin);

        btnLogin.addActionListener(e -> login());

    }

    private void login() {

        if (txtUser.getText().isEmpty() || txtPass.getPassword().length == 0) {
            JOptionPane.showMessageDialog(null, "Username dan password tidak boleh kosong");
            return;
        }

        User u = new User();
        u.setUsername(txtUser.getText());
        u.setPassword(new String(txtPass.getPassword()));

        UserDAO dao = new UserDAO();

        if (dao.login(u)) {

            JOptionPane.showMessageDialog(null, "Login berhasil");

            new MenuUtama().setVisible(true);
            dispose();

        } else {

            JOptionPane.showMessageDialog(null, "Username/password salah");

        }

    }

}