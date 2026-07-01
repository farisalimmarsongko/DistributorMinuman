/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import koneksi.Koneksi;
import model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public boolean login(User u) {

        if (u.getUsername() == null || u.getUsername().isEmpty()
                || u.getPassword() == null || u.getPassword().isEmpty()) {
            return false;
        }

        String sql = "SELECT id FROM users WHERE username=? AND password=?";

        try (
                Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)
        ) {

            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;

    }

}