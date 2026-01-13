package view;

import controller.AbsensiController;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;

public class AbsensiPanel extends JPanel {

    JTextField tfNis, tfNama, tfKelas, tfTanggal;
    JComboBox<String> cbStatus;
    JTable table;

    JButton btnTambah, btnUpdate, btnHapus, btnReset;

    AbsensiController controller = new AbsensiController();
    DashboardPanel dashboard;
    int selectedId = 0;

    public AbsensiPanel(DashboardPanel dashboard) {
        this.dashboard = dashboard;
        setLayout(new BorderLayout(10, 10));

        tfNis = new JTextField();
        tfNama = new JTextField();
        tfKelas = new JTextField();
        tfTanggal = new JTextField(LocalDate.now().toString());
        tfTanggal.setEditable(false);

        cbStatus = new JComboBox<>(new String[]{
                "Hadir", "Izin", "Sakit", "Alpha"
        });

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Input Absensi"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.weightx = 1;

        gbc.gridy = 0;
        gbc.gridx = 0;
        gbc.weightx = 0;
        form.add(new JLabel("NIS"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        form.add(tfNis, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0;
        form.add(new JLabel("Nama"), gbc);

        gbc.gridx = 3;
        gbc.weightx = 1;
        form.add(tfNama, gbc);

        gbc.gridy = 1;
        gbc.gridx = 0;
        gbc.weightx = 0;
        form.add(new JLabel("Kelas"), gbc);

        gbc.gridx = 1;
        gbc.weightx = 1;
        form.add(tfKelas, gbc);

        gbc.gridx = 2;
        gbc.weightx = 0;
        form.add(new JLabel("Tanggal"), gbc);

        gbc.gridx = 3;
        gbc.weightx = 1;
        form.add(tfTanggal, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        gbc.weightx = 0;
        form.add(new JLabel("Status"), gbc);

        gbc.gridx = 1;
        gbc.gridwidth = 3;
        gbc.weightx = 1;
        form.add(cbStatus, gbc);

        gbc.gridwidth = 1;

        btnTambah = new JButton("Tambah");
        btnUpdate = new JButton("Update");
        btnHapus  = new JButton("Hapus");
        btnReset  = new JButton("Reset");

        btnUpdate.setEnabled(false);
        btnHapus.setEnabled(false);

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        tombol.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        tombol.add(btnTambah);
        tombol.add(btnUpdate);
        tombol.add(btnHapus);
        tombol.add(btnReset);

        table = new JTable();
        controller.tampilData(table);

        JScrollPane tableScroll = new JScrollPane(table);

        add(form, BorderLayout.NORTH);
        add(tableScroll, BorderLayout.CENTER);
        add(tombol, BorderLayout.SOUTH);

        table.getSelectionModel().addListSelectionListener(e -> {
            int row = table.getSelectedRow();
            if (row >= 0) {
                selectedId = Integer.parseInt(table.getValueAt(row, 0).toString());
                tfNis.setText(table.getValueAt(row, 1).toString());
                tfNama.setText(table.getValueAt(row, 2).toString());
                tfKelas.setText(table.getValueAt(row, 3).toString());
                tfTanggal.setText(table.getValueAt(row, 4).toString());
                cbStatus.setSelectedItem(table.getValueAt(row, 5).toString());

                btnUpdate.setEnabled(true);
                btnHapus.setEnabled(true);
            }
        });

        btnTambah.addActionListener(e -> {
            if (tfNis.getText().isEmpty()
                    || tfNama.getText().isEmpty()
                    || tfKelas.getText().isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "NIS, Nama, dan Kelas tidak boleh kosong!",
                        "Peringatan",
                        JOptionPane.WARNING_MESSAGE
                );
                return;
            }

            controller.tambah(
                    tfNis.getText(),
                    tfNama.getText(),
                    tfKelas.getText(),
                    tfTanggal.getText(),
                    cbStatus.getSelectedItem().toString()
            );

            controller.tampilData(table);
            dashboard.refreshAll();
            reset();
        });

        btnUpdate.addActionListener(e -> {
            if (selectedId == 0) return;

            controller.update(
                    selectedId,
                    tfNis.getText(),
                    tfNama.getText(),
                    tfKelas.getText(),
                    tfTanggal.getText(),
                    cbStatus.getSelectedItem().toString()
            );

            controller.tampilData(table);
            dashboard.refreshAll();
            reset();
        });

        btnHapus.addActionListener(e -> {
            if (selectedId == 0) return;

            int confirm = JOptionPane.showConfirmDialog(
                    this,
                    "Yakin ingin menghapus data ini?",
                    "Konfirmasi",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirm == JOptionPane.YES_OPTION) {
                controller.hapus(selectedId);
                controller.tampilData(table);
                dashboard.refreshAll();
                reset();
            }
        });

        btnReset.addActionListener(e -> reset());
    }

    private void reset() {
        tfNis.setText("");
        tfNama.setText("");
        tfKelas.setText("");
        tfTanggal.setText(LocalDate.now().toString());
        cbStatus.setSelectedIndex(0);
        selectedId = 0;

        table.clearSelection();
        btnUpdate.setEnabled(false);
        btnHapus.setEnabled(false);
    }
}
