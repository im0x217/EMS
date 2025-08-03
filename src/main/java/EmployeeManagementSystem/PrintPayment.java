package EmployeeManagementSystem;

import javax.swing.*;
import java.awt.*;
import java.awt.print.*;

public class PrintPayment extends JFrame {
    
    public PrintPayment(String name, String salary, String cuts, String bonuses, JTable table,String sum) {
        PrinterJob job = PrinterJob.getPrinterJob();
        
        job.setPrintable(new Printable() {
            @Override
            public int print(Graphics graphics, PageFormat pageFormat, int pageIndex) throws PrinterException {
                if (pageIndex > 0) {
                    return NO_SUCH_PAGE;
                }

                Graphics2D g2d = (Graphics2D) graphics;
                g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());
                g2d.setFont(new Font("Arial", Font.BOLD, 18));
                g2d.setColor(Color.BLACK);

                int y = 50;
                g2d.drawString("اسم الموظف: " + name, 400, y);
                y += 40;
                g2d.drawString("الراتب: " + salary+" "+"دينار", 450, y);
                y += 40;
                g2d.drawString("حصيلة الشهر: " + sum+" "+"دينار", 400, y);
                y = 50;
                g2d.drawString("مجموع الخصومات: " + cuts+"- "+"دينار", 50, y);
                y += 40;
                g2d.drawString("مجموع المكافئات: " + bonuses+" "+"دينار", 50, y);
                y += 60;

                // Print Table Manually (Draw Each Cell)
                int startX = 1;
                int startY = y;
                int cellPadding = 5;
                int rowHeight = 30;
                int columnWidth = 150;

                // Get Table Model Data
                int rowCount = table.getRowCount();
                int columnCount = table.getColumnCount();

                // Draw Column Headers
                g2d.setFont(new Font("Arial", Font.BOLD, 14));
                g2d.setColor(Color.GRAY);
                for (int col = 0; col < columnCount; col++) {
                    g2d.drawRect(startX + (col * columnWidth), startY, columnWidth, rowHeight);
                    g2d.drawString(table.getColumnName(col), startX + (col * columnWidth) + cellPadding, startY + 20);
                }

                // Draw Table Rows
                g2d.setFont(new Font("Arial", Font.PLAIN, 14));
                g2d.setColor(Color.BLACK);
                for (int row = 0; row < rowCount; row++) {
                    for (int col = 0; col < columnCount; col++) {
                        int cellX = startX + (col * columnWidth);
                        int cellY = startY + ((row + 1) * rowHeight);
                        g2d.drawRect(cellX, cellY, columnWidth, rowHeight);
                        g2d.drawString(table.getValueAt(row, col).toString(), cellX + cellPadding, cellY + 20);
                    }
                }

                return PAGE_EXISTS;
            }
        });

        if (job.printDialog()) {
            try {
                job.print();
            } catch (PrinterException e) {
                JOptionPane.showMessageDialog(null, "تعذر اتمام العملية");
            }
        }
    }

}
