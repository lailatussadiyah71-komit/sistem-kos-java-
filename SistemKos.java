import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;

// JFrame = Top-level Container
public class SistemKos extends JFrame implements ActionListener {

    // Warna tema pink
    private static final Color PINK_MUDA = new Color(255, 228, 238);
    private static final Color PINK = new Color(255, 182, 208);
    private static final Color PINK_TUA = new Color(194, 24, 91);

    private static final DateTimeFormatter FORMAT_TANGGAL =
            DateTimeFormatter.ofPattern("dd-MM-uuuu").withResolverStyle(ResolverStyle.STRICT);

    // Atomic Component
    private final JComboBox<String> cmbKamar = new JComboBox<>(
            new String[] {"1", "2", "3", "4", "5", "6"});
    private final JTextField txtNama = new JTextField();
    private final JTextField txtMasuk = new JTextField();
    private final JTextField txtTempo = new JTextField();
    private final JTextField txtHarga = new JTextField();
    private final JButton btnTambah = new JButton("Tambah Penghuni");
    private final JButton btnLunas = new JButton("Tandai Lunas");
    private final JButton btnHapus = new JButton("Hapus");

    // Data contoh penghuni kos
    private final DefaultTableModel model = new DefaultTableModel(
            new Object[][] {
                {"1", "Aulia", "05-09-2026", "05-01-2027", "600000", "Lunas"},
                {"2", "Bunga", "15-10-2026", "15-12-2026", "600000", "Belum Bayar"},
                {"3", "Citra", "20-11-2026", "20-12-2026", "750000", "Belum Bayar"}
            },
            new String[] {"Kamar", "Nama Penghuni", "Tanggal Masuk",
                "Jatuh Tempo", "Harga/Bulan (Rp)", "Status"}) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabel = new JTable(model);

    public SistemKos() {
        super("Sistem Kos - Pemilik");
        setSize(760, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));               // Layout 1: BorderLayout
        getContentPane().setBackground(PINK_MUDA);

        JLabel judul = new JLabel("SISTEM KOS PINK", JLabel.CENTER);
        judul.setFont(new Font("SansSerif", Font.BOLD, 22));
        judul.setForeground(PINK_TUA);

        // JPanel = Intermediate Container
        JPanel panelForm = new JPanel(new GridLayout(5, 2, 8, 6)); // Layout 2: GridLayout
        panelForm.setBackground(PINK_MUDA);
        panelForm.add(new JLabel("Nomor Kamar:"));
        panelForm.add(cmbKamar);
        panelForm.add(new JLabel("Nama Penghuni:"));
        panelForm.add(txtNama);
        panelForm.add(new JLabel("Tanggal Masuk (dd-mm-yyyy):"));
        panelForm.add(txtMasuk);
        panelForm.add(new JLabel("Jatuh Tempo (dd-mm-yyyy):"));
        panelForm.add(txtTempo);
        panelForm.add(new JLabel("Harga per Bulan (Rp):"));
        panelForm.add(txtHarga);
        cmbKamar.setBackground(Color.WHITE);

        JPanel panelTombol = new JPanel(new FlowLayout()); // Layout 3: FlowLayout
        panelTombol.setBackground(PINK_MUDA);
        for (JButton tombol : new JButton[] {btnTambah, btnLunas, btnHapus}) {
            tombol.setBackground(PINK);
            tombol.setForeground(PINK_TUA);
            panelTombol.add(tombol);
        }

        JPanel panelAtas = new JPanel(new BorderLayout(0, 10));
        panelAtas.setBackground(PINK_MUDA);
        panelAtas.setBorder(BorderFactory.createEmptyBorder(10, 15, 0, 15));
        panelAtas.add(judul, BorderLayout.NORTH);
        panelAtas.add(panelForm, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        tabel.getTableHeader().setBackground(PINK);
        tabel.getTableHeader().setForeground(PINK_TUA);
        tabel.setSelectionBackground(PINK);
        tabel.setRowHeight(22);

        // JScrollPane = Intermediate Container
        JScrollPane scroll = new JScrollPane(tabel);
        scroll.setBackground(PINK_MUDA);
        scroll.getViewport().setBackground(Color.WHITE);
        scroll.setBorder(BorderFactory.createTitledBorder("Daftar Penghuni"));

        add(panelAtas, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        pasangEventListener();
    }

    private void pasangEventListener() {
        // Event Listener Interface: ActionListener
        btnTambah.addActionListener(this);
        btnLunas.addActionListener(this);
        btnHapus.addActionListener(this);

        // Event Adapter Class: KeyAdapter (harga hanya menerima angka)
        txtHarga.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && !Character.isISOControl(c)) {
                    e.consume();
                }
            }
        });

        // Event Adapter Class: WindowAdapter (konfirmasi sebelum keluar)
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int jawab = JOptionPane.showConfirmDialog(SistemKos.this,
                        "Yakin ingin keluar?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
                if (jawab == JOptionPane.YES_OPTION) {
                    dispose();
                }
            }
        });
    }

    // Event Method Override dari ActionListener
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnTambah) {
            tambah();
        } else if (e.getSource() == btnLunas) {
            tandaiLunas();
        } else if (e.getSource() == btnHapus) {
            hapus();
        }
    }

    private void tambah() {
        String kamar = (String) cmbKamar.getSelectedItem();
        String nama = txtNama.getText().trim();
        String masuk = txtMasuk.getText().trim();
        String tempo = txtTempo.getText().trim();
        String harga = txtHarga.getText().trim();

        if (nama.isEmpty() || masuk.isEmpty() || tempo.isEmpty() || harga.isEmpty()) {
            pesan("Semua data harus diisi!");
            return;
        }
        // Satu kamar hanya untuk satu penghuni
        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 0).equals(kamar)) {
                pesan("Kamar " + kamar + " sudah terisi!");
                return;
            }
        }
        try {
            LocalDate tglMasuk = LocalDate.parse(masuk, FORMAT_TANGGAL);
            LocalDate tglTempo = LocalDate.parse(tempo, FORMAT_TANGGAL);
            if (!tglTempo.isAfter(tglMasuk)) {
                pesan("Jatuh tempo harus setelah tanggal masuk!");
                return;
            }
        } catch (DateTimeParseException ex) {
            pesan("Format tanggal salah! Contoh: 13-12-2026");
            return;
        }

        model.addRow(new Object[] {kamar, nama, masuk, tempo, harga, "Belum Bayar"});
        txtNama.setText("");
        txtMasuk.setText("");
        txtTempo.setText("");
        txtHarga.setText("");
    }

    private void tandaiLunas() {
        int baris = tabel.getSelectedRow();
        if (baris == -1) {
            pesan("Pilih penghuni di tabel dulu.");
            return;
        }
        model.setValueAt("Lunas", baris, 5);
    }

    private void hapus() {
        int baris = tabel.getSelectedRow();
        if (baris == -1) {
            pesan("Pilih penghuni di tabel dulu.");
            return;
        }
        model.removeRow(baris);
    }

    private void pesan(String isi) {
        JOptionPane.showMessageDialog(this, isi);
    }

    public static void main(String[] args) {
        // Warna pink untuk kotak dialog
        UIManager.put("OptionPane.background", PINK_MUDA);
        UIManager.put("Panel.background", PINK_MUDA);
        UIManager.put("Button.background", PINK);
        SwingUtilities.invokeLater(() -> new SistemKos().setVisible(true));
    }
}
