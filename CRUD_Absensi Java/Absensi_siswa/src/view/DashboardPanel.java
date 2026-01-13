package view;

import controller.AbsensiController;
import javax.swing.*;
import java.awt.*;

public class DashboardPanel extends JPanel {

    AbsensiController controller = new AbsensiController();

    BarChartPanel chartPanel;
    JPanel cardPanel;

    JLabel lblTotal, lblHadir, lblIzin, lblSakit, lblAlpha;

    public DashboardPanel(){
        setLayout(new BorderLayout(10,10));

        cardPanel = new JPanel(new GridLayout(1,5,10,10));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(20,20,10,20));

        lblTotal  = new JLabel();
        lblHadir  = new JLabel();
        lblIzin   = new JLabel();
        lblSakit  = new JLabel();
        lblAlpha  = new JLabel();

        cardPanel.add(createCard("TOTAL", lblTotal, new Color(52,152,219)));
        cardPanel.add(createCard("HADIR", lblHadir, new Color(46,204,113)));
        cardPanel.add(createCard("IZIN", lblIzin, new Color(241,196,15)));
        cardPanel.add(createCard("SAKIT", lblSakit, new Color(230,126,34)));
        cardPanel.add(createCard("ALPHA", lblAlpha, new Color(231,76,60)));

        chartPanel = new BarChartPanel();
        chartPanel.setPreferredSize(new Dimension(100, 280));


        add(cardPanel, BorderLayout.NORTH);
        add(chartPanel, BorderLayout.CENTER);

        refreshAll(); 
    }

    public void refreshAll() {
        refreshCards();
        chartPanel.refreshData();
    }

    private void refreshCards() {
        lblTotal.setText(String.valueOf(controller.getTotalAbsensi()));
        lblHadir.setText(String.valueOf(controller.getJumlahByStatus("Hadir")));
        lblIzin.setText(String.valueOf(controller.getJumlahByStatus("Izin")));
        lblSakit.setText(String.valueOf(controller.getJumlahByStatus("Sakit")));
        lblAlpha.setText(String.valueOf(controller.getJumlahByStatus("Alpha")));
    }

    private JPanel createCard(String title, JLabel lblValue, Color color){
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(color);
        card.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        JLabel lblTitle = new JLabel(title);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 14));

        lblValue.setForeground(Color.WHITE);
        lblValue.setFont(new Font("Arial", Font.BOLD, 28));
        lblValue.setHorizontalAlignment(SwingConstants.CENTER);

        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);

        return card;
    }
}
