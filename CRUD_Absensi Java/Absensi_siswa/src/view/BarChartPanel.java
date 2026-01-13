package view;

import controller.AbsensiController;
import javax.swing.*;
import java.awt.*;

public class BarChartPanel extends JPanel{
    AbsensiController controller = new AbsensiController();

    int hadir, izin, sakit, alpha;

    public BarChartPanel(){
        setPreferredSize(new Dimension(600, 300));
        refreshData();
    }

    public void refreshData() {
        hadir = controller.getJumlahByStatus("Hadir");
        izin  = controller.getJumlahByStatus("Izin");
        sakit = controller.getJumlahByStatus("Sakit");
        alpha  = controller.getJumlahByStatus("Alpha");
        repaint(); 
    }

    @Override
    protected void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        int width = getWidth();
        int height = getHeight();

        int max = Math.max(Math.max(hadir, izin), Math.max(sakit, alpha));
        if(max == 0) max = 1;

        int barWidth = 80;
        int gap = 40;
        int baseY = height - 50;

        drawBar(g2, 100, baseY, hadir, max, barWidth, Color.GREEN, "Hadir");
        drawBar(g2, 100 + (barWidth + gap), baseY, izin, max, barWidth, Color.YELLOW, "Izin");
        drawBar(g2, 100 + 2*(barWidth + gap), baseY, sakit, max, barWidth, Color.ORANGE, "Sakit");
        drawBar(g2, 100 + 3*(barWidth + gap), baseY, alpha, max, barWidth, Color.RED, "Alpha");

        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString("Grafik Absensi Siswa", width/2 - 90, 30);
    }

    private void drawBar(Graphics2D g2, int x, int baseY, int value, int max,
        int width, Color color, String label){
            int barHeight = (int) ((double) value / max * 180);

            g2.setColor(color);
            g2.fillRect(x, baseY - barHeight, width, barHeight);

            g2.setColor(Color.BLACK);
            g2.drawRect(x, baseY - barHeight, width, barHeight);

            g2.drawString(label, x + 10, baseY + 15);
            g2.drawString(String.valueOf(value), x + 30, baseY - barHeight - 5);
        }
}
