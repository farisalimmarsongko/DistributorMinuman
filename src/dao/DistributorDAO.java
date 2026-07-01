/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import koneksi.Koneksi;
import model.Distributor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

public class DistributorDAO {

    public void simpan(Distributor d) {

        String sql = """
                INSERT INTO distributor
                (nama_distributor, nama_pemilik, alamat, kota, telepon, jenis_minuman)
                VALUES (?,?,?,?,?,?)
                """;

        try (
                Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)
        ) {

            ps.setString(1, d.getNamaDistributor());
            ps.setString(2, d.getNamaPemilik());
            ps.setString(3, d.getAlamat());
            ps.setString(4, d.getKota());
            ps.setString(5, d.getTelepon());
            ps.setString(6, d.getJenisMinuman());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void update(Distributor d) {

        String sql = """
                UPDATE distributor
                SET nama_distributor=?, nama_pemilik=?, alamat=?, kota=?, telepon=?, jenis_minuman=?
                WHERE id=?
                """;

        try (
                Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)
        ) {

            ps.setString(1, d.getNamaDistributor());
            ps.setString(2, d.getNamaPemilik());
            ps.setString(3, d.getAlamat());
            ps.setString(4, d.getKota());
            ps.setString(5, d.getTelepon());
            ps.setString(6, d.getJenisMinuman());
            ps.setInt(7, d.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void hapus(int id) {

        String sql = "DELETE FROM distributor WHERE id=?";

        try (
                Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)
        ) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public ArrayList<Distributor> tampil() {

        ArrayList<Distributor> list = new ArrayList<>();

        String sql = "SELECT * FROM distributor";

        try (
                Connection c = Koneksi.getConnection();
                Statement st = c.createStatement();
                ResultSet rs = st.executeQuery(sql)
        ) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;

    }

    public ArrayList<Distributor> cari(String keyword) {

        ArrayList<Distributor> list = new ArrayList<>();

        String sql = "SELECT * FROM distributor WHERE nama_distributor LIKE ?";

        try (
                Connection c = Koneksi.getConnection();
                PreparedStatement ps = c.prepareStatement(sql)
        ) {

            ps.setString(1, "%" + keyword + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;

    }

    private Distributor mapRow(ResultSet rs) throws java.sql.SQLException {

        Distributor d = new Distributor();

        d.setId(rs.getInt("id"));
        d.setNamaDistributor(rs.getString("nama_distributor"));
        d.setNamaPemilik(rs.getString("nama_pemilik"));
        d.setAlamat(rs.getString("alamat"));
        d.setKota(rs.getString("kota"));
        d.setTelepon(rs.getString("telepon"));
        d.setJenisMinuman(rs.getString("jenis_minuman"));

        return d;

    }

}