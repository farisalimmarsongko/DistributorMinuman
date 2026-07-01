/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import dao.DistributorDAO;
import model.Distributor;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.util.ArrayList;

public class DistributorForm extends JFrame {

    JTextField txtID = new JTextField();

    JTextField txtNama = new JTextField();
    JTextField txtPemilik = new JTextField();
    JTextField txtAlamat = new JTextField();
    JTextField txtKota = new JTextField();
    JTextField txtTelepon = new JTextField();
    JTextField txtJenis = new JTextField();
    JTextField txtCari = new JTextField();

    JButton btnTambah = new JButton("Tambah");
    JButton btnUbah = new JButton("Ubah");
    JButton btnHapus = new JButton("Hapus");
    JButton btnLihat = new JButton("Lihat");

    JTable tabel = new JTable();
    DefaultTableModel model;
    JScrollPane sp;

    public DistributorForm() {

        setTitle("Data Distributor");
        setSize(900, 500);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        buatForm();

    }

    private void buatForm() {

        txtID.setVisible(false);
        add(txtID);

        addLabel("Nama", 10, 20);
        txtNama.setBounds(120, 20, 150, 25);
        add(txtNama);

        addLabel("Pemilik", 10, 50);
        txtPemilik.setBounds(120, 50, 150, 25);
        add(txtPemilik);

        addLabel("Alamat", 10, 80);
        txtAlamat.setBounds(120, 80, 150, 25);
        add(txtAlamat);

        addLabel("Kota", 10, 110);
        txtKota.setBounds(120, 110, 150, 25);
        add(txtKota);

        addLabel("Telepon", 10, 140);
        txtTelepon.setBounds(120, 140, 150, 25);
        add(txtTelepon);

        addLabel("Jenis", 10, 170);
        txtJenis.setBounds(120, 170, 150, 25);
        add(txtJenis);

        btnTambah.setBounds(20, 220, 90, 30);
        btnUbah.setBounds(120, 220, 90, 30);
        btnHapus.setBounds(220, 220, 90, 30);
        add(btnTambah);
        add(btnUbah);
        add(btnHapus);

        btnLihat.setBounds(500, 20, 100, 30);
        add(btnLihat);

        addLabel("Cari", 610, 20);
        txtCari.setBounds(660, 20, 170, 30);
        add(txtCari);

        model = new DefaultTableModel();
        model.addColumn("ID");
        model.addColumn("Distributor");
        model.addColumn("Pemilik");
        model.addColumn("Alamat");
        model.addColumn("Kota");
        model.addColumn("Telepon");
        model.addColumn("Jenis");

        tabel.setModel(model);

        sp = new JScrollPane(tabel);
        sp.setBounds(330, 60, 530, 350);
        sp.setVisible(false);
        add(sp);

        btnTambah.addActionListener(e -> simpan());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());

        btnLihat.addActionListener(e -> {
            sp.setVisible(true);
            loadData();
        });

        txtCari.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                sp.setVisible(true);
                cari();
            }
        });

        tabel.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int baris = tabel.getSelectedRow();
                if (baris == -1) return;

                txtID.setText(model.getValueAt(baris, 0).toString());
                txtNama.setText(model.getValueAt(baris, 1).toString());
                txtPemilik.setText(model.getValueAt(baris, 2).toString());
                txtAlamat.setText(model.getValueAt(baris, 3).toString());
                txtKota.setText(model.getValueAt(baris, 4).toString());
                txtTelepon.setText(model.getValueAt(baris, 5).toString());
                txtJenis.setText(model.getValueAt(baris, 6).toString());
            }
        });

    }

    private void addLabel(String text, int x, int y) {
        JLabel l = new JLabel(text);
        l.setBounds(x, y, 100, 25);
        add(l);
    }

    private boolean validasi() {
        if (txtNama.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nama distributor tidak boleh kosong");
            return false;
        }
        if (txtPemilik.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nama pemilik tidak boleh kosong");
            return false;
        }
        return true;
    }

    private Distributor ambilInput() {
        Distributor d = new Distributor();
        d.setNamaDistributor(txtNama.getText());
        d.setNamaPemilik(txtPemilik.getText());
        d.setAlamat(txtAlamat.getText());
        d.setKota(txtKota.getText());
        d.setTelepon(txtTelepon.getText());
        d.setJenisMinuman(txtJenis.getText());
        return d;
    }

    private void kosongkanForm() {
        txtID.setText("");
        txtNama.setText("");
        txtPemilik.setText("");
        txtAlamat.setText("");
        txtKota.setText("");
        txtTelepon.setText("");
        txtJenis.setText("");
    }

    private void simpan() {
        if (!validasi()) return;

        Distributor d = ambilInput();
        new DistributorDAO().simpan(d);

        JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan");
        kosongkanForm();

        if (sp.isVisible()) loadData();
    }

    private void ubah() {
        if (txtID.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Pilih data dari tabel terlebih dahulu");
            return;
        }
        if (!validasi()) return;

        Distributor d = ambilInput();
        d.setId(Integer.parseInt(txtID.getText()));

        new DistributorDAO().update(d);

        JOptionPane.showMessageDialog(null, "Data berhasil diubah");
        kosongkanForm();
        loadData();
    }

    private void hapus() {
        if (txtID.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Pilih data dari tabel terlebih dahulu");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                null,
                "Yakin hapus data ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION
        );

        if (konfirmasi == JOptionPane.YES_OPTION) {
            new DistributorDAO().hapus(Integer.parseInt(txtID.getText()));
            JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
            kosongkanForm();
            loadData();
        }
    }

    private void cari() {
        model.setRowCount(0);

        ArrayList<Distributor> list = new DistributorDAO().cari(txtCari.getText());

        for (Distributor d : list) {
            model.addRow(new Object[]{
                    d.getId(), d.getNamaDistributor(), d.getNamaPemilik(),
                    d.getAlamat(), d.getKota(), d.getTelepon(), d.getJenisMinuman()
            });
        }
    }

    private void loadData() {
        model.setRowCount(0);

        ArrayList<Distributor> list = new DistributorDAO().tampil();

        for (Distributor d : list) {
            model.addRow(new Object[]{
                    d.getId(), d.getNamaDistributor(), d.getNamaPemilik(),
                    d.getAlamat(), d.getKota(), d.getTelepon(), d.getJenisMinuman()
            });
        }
    }

}