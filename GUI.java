import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class GUI extends JFrame {
    JLabel lbJudul, lbTugas, lbKuis, lbUTS, lbUAS, lbHasil;
    JTextField txtTugas, txtKuis, txtUTS, txtUAS, txtHasil;
    JTextArea areaHasil;
    JButton btnHitung, btnTampil;
    JRadioButton rbPemlan, rbASD, rbMatkomlan, rbProbstat;
    ButtonGroup group;
    double nPemlan = 0, nASD = 0, nMatkomlan = 0, nProbstat = 0;

    public GUI() {
        setTitle("Hitung Nilai Akhir GUI");
        setSize(420, 580);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        lbJudul = new JLabel("Hitung Nilai Akhir");
        lbJudul.setFont(new Font("Arial", Font.BOLD, 16));
        lbJudul.setBounds(130, 20, 200, 20);
        getContentPane().add(lbJudul);

        rbASD = new JRadioButton("ASD"); rbASD.setBounds(20, 60, 70, 20);
        rbPemlan = new JRadioButton("Pemlan"); rbPemlan.setBounds(100, 60, 80, 20);
        rbMatkomlan = new JRadioButton("Matkomlan"); rbMatkomlan.setBounds(190, 60, 100, 20);
        rbProbstat = new JRadioButton("Probstat"); rbProbstat.setBounds(300, 60, 100, 20);

        group = new ButtonGroup();
        group.add(rbASD); group.add(rbPemlan); group.add(rbMatkomlan); group.add(rbProbstat);
        getContentPane().add(rbASD); getContentPane().add(rbPemlan); 
        getContentPane().add(rbMatkomlan); getContentPane().add(rbProbstat);

        lbTugas = new JLabel("Tugas : "); lbTugas.setBounds(80, 110, 80, 20);
        txtTugas = new JTextField(); txtTugas.setBounds(170, 110, 100, 20);
        lbKuis = new JLabel("Kuis : "); lbKuis.setBounds(80, 150, 80, 20);
        txtKuis = new JTextField(); txtKuis.setBounds(170, 150, 100, 20);
        lbUTS = new JLabel("UTS : "); lbUTS.setBounds(80, 190, 80, 20);
        txtUTS = new JTextField(); txtUTS.setBounds(170, 190, 100, 20);
        lbUAS = new JLabel("UAS : "); lbUAS.setBounds(80, 230, 80, 20);
        txtUAS = new JTextField(); txtUAS.setBounds(170, 230, 100, 20);
        lbHasil = new JLabel("Hasil : "); lbHasil.setBounds(80, 270, 80, 20);
        txtHasil = new JTextField(); txtHasil.setBounds(170, 270, 100, 20);
        txtHasil.setEditable(false);

        getContentPane().add(lbTugas); getContentPane().add(txtTugas);
        getContentPane().add(lbKuis); getContentPane().add(txtKuis);
        getContentPane().add(lbUTS); getContentPane().add(txtUTS);
        getContentPane().add(lbUAS); getContentPane().add(txtUAS);
        getContentPane().add(lbHasil); getContentPane().add(txtHasil);

        btnHitung = new JButton("Hitung");
        btnHitung.setBounds(130, 320, 120, 25);
        getContentPane().add(btnHitung);

        areaHasil = new JTextArea();
        JScrollPane scroll = new JScrollPane(areaHasil);
        scroll.setBounds(70, 370, 250, 100);
        getContentPane().add(scroll);

        btnTampil = new JButton("Tampilkan Nilai Semua Matkul");
        btnTampil.setBounds(80, 490, 240, 25);
        getContentPane().add(btnTampil);

        ItemListener kosongkan = e -> {
            txtTugas.setText(""); txtKuis.setText("");
            txtUTS.setText(""); txtUAS.setText(""); txtHasil.setText("");
        };
        rbASD.addItemListener(kosongkan); rbPemlan.addItemListener(kosongkan);
        rbMatkomlan.addItemListener(kosongkan); rbProbstat.addItemListener(kosongkan);

        btnHitung.addActionListener(e -> {
            try {
                double t = Double.parseDouble(txtTugas.getText());
                double k = Double.parseDouble(txtKuis.getText());
                double ut = Double.parseDouble(txtUTS.getText());
                double ua = Double.parseDouble(txtUAS.getText());
                double hasil = 0;

                if (rbPemlan.isSelected()) {
                    nPemlan = new Pemlan(t, k, ut, ua).hitungNilai();
                    hasil = nPemlan;
                } else if (rbASD.isSelected()) {
                    nASD = new ASD(t, k, ut, ua).hitungNilai();
                    hasil = nASD;
                } else if (rbMatkomlan.isSelected()) {
                    nMatkomlan = new MatKomlan(t, k, ut, ua).hitungNilai();
                    hasil = nMatkomlan;
                } else if (rbProbstat.isSelected()) {
                    nProbstat = new Probstat(t, k, ut, ua).hitungNilai();
                    hasil = nProbstat;
                }
                txtHasil.setText(String.format("%.2f", hasil));
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Input harus angka dan Matkul harus dipilih!");
            }
        });

        btnTampil.addActionListener(e -> {
            areaHasil.setText("HASIL NILAI SEMUA MATA KULIAH\n\n"
                + "Pemlan      : " + nPemlan + "\n"
                + "ASD           : " + nASD + "\n"
                + "Matkomlan : " + nMatkomlan + "\n"
                + "Probstat     : " + nProbstat);
        });
        setVisible(true);
    }

    public static void main(String[] args) {
        new GUI();
    }
}
