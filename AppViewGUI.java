import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AppViewGUI {

    // DAO
    private HeroDAO heroDAO = new HeroDAO();

    // Komponen Input
    private JTextField txtNama = new JTextField(15);
    private JTextField txtLevel = new JTextField(15);

    // Tombol
    private JButton btnSimpan = new JButton("Simpan ke DB");
    private JButton btnHapus = new JButton("Hapus Data");

    // JTable
    private DefaultTableModel tableModel;
    private JTable tableHero;

    public static void main(String[] args) {
        new AppViewGUI().buildUI();
    }

    public void buildUI() {

        JFrame frame = new JFrame("Database Guild Manager");
        frame.setSize(500, 400);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ================= PANEL INPUT =================
        JPanel panelInput = new JPanel(new GridLayout(3, 2, 5, 5));

        panelInput.add(new JLabel("Nama Hero"));
        panelInput.add(txtNama);

        panelInput.add(new JLabel("Level"));
        panelInput.add(txtLevel);

        panelInput.add(btnSimpan);
        panelInput.add(btnHapus);

        // ================= TABEL =================
        String[] kolom = {"ID", "Nama Hero", "Level"};

        tableModel = new DefaultTableModel(kolom, 0);

        tableHero = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(tableHero);

        frame.add(panelInput, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);

        initListeners();
        loadDataTabel();

        frame.setVisible(true);
    }

    // ================= REFRESH TABEL =================
    private void loadDataTabel() {

        tableModel.setRowCount(0);

        List<Hero> daftarHero = heroDAO.ambilSemuaHero();

        for (Hero h : daftarHero) {

            Object[] data = {
                    h.getId(),
                    h.getNama(),
                    h.getLevel()
            };

            tableModel.addRow(data);
        }

    }

    // ================= EVENT =================
    private void initListeners() {

        // Tombol Simpan
        btnSimpan.addActionListener(e -> {

            try {

                String nama = txtNama.getText();

                int level = Integer.parseInt(txtLevel.getText());

                Hero heroBaru = new Hero(nama, level);

                heroDAO.simpanPahlawan(heroBaru);

                JOptionPane.showMessageDialog(
                        null,
                        "Data berhasil disimpan!");

                txtNama.setText("");
                txtLevel.setText("");

                loadDataTabel();

            } catch (NumberFormatException ex) {

                JOptionPane.showMessageDialog(
                        null,
                        "Level harus berupa angka!");

            }

        });

        // Tombol Hapus
        btnHapus.addActionListener(e -> {

            // Mengambil indeks baris yang dipilih
            int baris = tableHero.getSelectedRow();

            if (baris == -1) {

                JOptionPane.showMessageDialog(
                        null,
                        "Pilih baris yang mau dihapus dulu!");

            } else {

                // Mengambil ID Hero pada kolom pertama JTable
                Object obj = tableHero.getValueAt(baris, 0);

                // getValueAt() menghasilkan Object.
                // Object diubah menjadi String menggunakan toString(),
                // kemudian dikonversi menjadi int menggunakan
                // Integer.parseInt() agar sesuai dengan parameter
                // hapusHero(int id).

                int idTarget = Integer.parseInt(obj.toString());

                heroDAO.hapusHero(idTarget);

                loadDataTabel();

                JOptionPane.showMessageDialog(
                        null,
                        "Data berhasil dihapus!");

            }

        });

    }

}