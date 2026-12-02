
package smartpark;

import javax.swing.*;
import javax.print.PrintService;
import javax.print.PrintServiceLookup;

import java.awt.*;
import java.awt.print.*;

public class ReceiptForm extends javax.swing.JFrame {

    ReceiptForm(SmartParkSession session, ParkingLot.Receipt receipt) {

        initComponents();

        setLocationRelativeTo(null);

        // DISPLAY RECEIPT
        receiptArea.setText(session.receiptText(receipt));
        receiptArea.setCaretPosition(0);

        // PRINT RECEIPT
        printButton.addActionListener(event -> {

            try {

                messageLabel.setText(" ");

                // FIND INSTALLED POS-58 PRINTER
                PrintService printer = null;

                PrintService[] printers =
                    PrintServiceLookup.lookupPrintServices(null, null);

                for (PrintService p : printers) {

                    String printerName = p.getName().toLowerCase();

                    System.out.println("Detected Printer: " + p.getName());

                    if (printerName.contains("pos")
                            && printerName.contains("58")) {

                        printer = p;
                        break;
                    }
                }

                // CHECK PRINTER
                if (printer == null) {

                    messageLabel.setText("POS-58 printer not found!");
                    return;
                }

                // CREATE PRINTER JOB
                PrinterJob job = PrinterJob.getPrinterJob();

                job.setPrintService(printer);

                // PAPER CONFIGURATION
                PageFormat pageFormat = job.defaultPage();

                Paper paper = new Paper();

                // 58mm paper converted to points
                double paperWidth = 58 * 72.0 / 25.4;

                // Temporary receipt height
                double paperHeight = 800;

                paper.setSize(paperWidth, paperHeight);

                // 3mm margins
                double margin = 3 * 72.0 / 25.4;

                paper.setImageableArea(
                    margin,
                    margin,
                    paperWidth - (margin * 2),
                    paperHeight - (margin * 2)
                );

                pageFormat.setPaper(paper);

                // PRINTABLE CONTENT
                job.setPrintable((graphics, format, pageIndex) -> {

                    if (pageIndex > 0) {
                        return Printable.NO_SUCH_PAGE;
                    }

                    Graphics2D g2d = (Graphics2D) graphics;

                    // Start at printable area
                    g2d.translate(
                        format.getImageableX(),
                        format.getImageableY()
                    );

                    // RECEIPT FONT
                    g2d.setFont(
                        new Font("Monospaced", Font.PLAIN, 9)
                    );

                    FontMetrics metrics = g2d.getFontMetrics();

                    String[] lines =
                        receiptArea.getText().split("\\R");

                    int y = metrics.getAscent();

                    int lineHeight = metrics.getHeight();

                    // PRINT EACH RECEIPT LINE
                    for (String line : lines) {

                        g2d.drawString(line, 0, y);

                        y += lineHeight;
                    }

                    return Printable.PAGE_EXISTS;

                }, pageFormat);

                // SEND TO PRINTER
                job.print();

                messageLabel.setText("Receipt sent to printer!");

            } catch (PrinterException ex) {

                messageLabel.setText(
                    "Printing failed: " + ex.getMessage()
                );

                ex.printStackTrace();
            }

        });

        // DONE BUTTON
        doneButton.addActionListener(event ->
            session.open(this, new ParkingDeskForm(session))
        );

        session.prepare(this, doneButton, doneButton);
    }


    // GENERATED GUI COMPONENTS
    // <editor-fold defaultstate="collapsed" desc="Generated Code">

    private void initComponents() {

        brandLabel = new javax.swing.JLabel();
        headingLabel = new javax.swing.JLabel();
        receiptScroll = new javax.swing.JScrollPane();
        receiptArea = new javax.swing.JTextArea();
        messageLabel = new javax.swing.JLabel();
        printButton = new javax.swing.JButton();
        doneButton = new javax.swing.JButton();

        setDefaultCloseOperation(
            javax.swing.WindowConstants.EXIT_ON_CLOSE
        );

        setTitle("SmartPark | Checkout Complete");

        brandLabel.setText("SmartPark");
        brandLabel.setFont(
            new java.awt.Font("Segoe UI", 1, 19)
        );
        brandLabel.setForeground(
            new java.awt.Color(56, 82, 49)
        );

        headingLabel.setText("Checkout Complete");
        headingLabel.setFont(
            new java.awt.Font("Segoe UI", 1, 34)
        );

        receiptScroll.setViewportView(receiptArea);

        receiptArea.setText("SmartPark Management");
        receiptArea.setEditable(false);
        receiptArea.setLineWrap(true);
        receiptArea.setWrapStyleWord(true);

        messageLabel.setText(" ");
        messageLabel.setForeground(
            new java.awt.Color(155, 38, 44)
        );

        printButton.setText("Print Receipt");
        doneButton.setText("Done");

        javax.swing.GroupLayout layout =
            new javax.swing.GroupLayout(getContentPane());

        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
            layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )

            .addGroup(
                layout.createSequentialGroup()
                    .addGap(28, 28, 28)

                    .addGroup(
                        layout.createParallelGroup(
                            javax.swing.GroupLayout.Alignment.LEADING
                        )

                        .addGroup(
                            layout.createSequentialGroup()
                                .addComponent(brandLabel)
                                .addGap(0, 0, 32767)
                        )

                        .addGroup(
                            layout.createSequentialGroup()
                                .addComponent(headingLabel)
                                .addGap(0, 0, 32767)
                        )

                        .addGroup(
                            layout.createSequentialGroup()
                                .addComponent(
                                    receiptScroll,
                                    0, 640, 32767
                                )
                        )

                        .addGroup(
                            layout.createSequentialGroup()
                                .addComponent(
                                    messageLabel,
                                    0, 640, 32767
                                )
                        )

                        .addGroup(
                            layout.createSequentialGroup()
                                .addGap(0, 0, 32767)
                                .addComponent(printButton)
                                .addGap(12, 12, 12)
                                .addComponent(doneButton)
                        )
                    )

                    .addGap(28, 28, 28)
            )
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )

            .addGroup(
                layout.createSequentialGroup()
                    .addGap(22, 22, 22)

                    .addComponent(brandLabel)
                    .addGap(4, 4, 4)

                    .addComponent(headingLabel)
                    .addGap(12, 12, 12)

                    .addComponent(
                        receiptScroll,
                        120, 240, 32767
                    )

                    .addGap(12, 12, 12)
                    .addComponent(messageLabel)

                    .addGap(12, 12, 12)
                    .addGap(12, 20, 32767)

                    .addGroup(
                        layout.createParallelGroup(
                            javax.swing.GroupLayout.Alignment.LEADING
                        )

                        .addComponent(
                            printButton,
                            38, 40, 40
                        )

                        .addComponent(
                            doneButton,
                            38, 40, 40
                        )
                    )

                    .addGap(22, 22, 22)
            )
        );

        pack();
    }

    // </editor-fold>


    // VARIABLES DECLARATION

    private javax.swing.JLabel brandLabel;
    private javax.swing.JLabel headingLabel;
    private javax.swing.JScrollPane receiptScroll;
    private javax.swing.JTextArea receiptArea;
    private javax.swing.JLabel messageLabel;
    private javax.swing.JButton printButton;
    private javax.swing.JButton doneButton;

}
