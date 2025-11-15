import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.io.*;
import java.util.Scanner;

class MyArithmeticException extends ArithmeticException {
    public MyArithmeticException(String message) {
        super(message);
    }
}

public class Lab62 extends JFrame {
    private JTable tableA;
    private JTable tableB;
    private JTable tableX;
    private JButton loadButton;
    private JLabel statusLabel;

    private int[][] matrixA;
    private int[][] matrixB;
    private int[] vectorX;
    private int n; // розмір матриць

    public Lab62() {
        setTitle("Matrices");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(800, 600);
        setLayout(new BorderLayout());

        // панель верхніх кнопок
        JPanel topPanel = new JPanel();
        loadButton = new JButton("Load Matrices from File");
        topPanel.add(loadButton);
        add(topPanel, BorderLayout.NORTH);

        // статус
        statusLabel = new JLabel("Status: Waiting for file...");
        add(statusLabel, BorderLayout.SOUTH);

        // панель таблиць
        JPanel centerPanel = new JPanel(new GridLayout(1,3));

        tableA = new JTable();
        tableB = new JTable();
        tableX = new JTable();

        centerPanel.add(new JScrollPane(tableA));
        centerPanel.add(new JScrollPane(tableB));
        centerPanel.add(new JScrollPane(tableX));

        add(centerPanel, BorderLayout.CENTER);

        // обробка натискання кнопки
        loadButton.addActionListener(e -> loadMatrices());

        setVisible(true);
    }

    private void loadMatrices() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);
        if(result == JFileChooser.APPROVE_OPTION) {
            File file = fileChooser.getSelectedFile();
            try {
                Scanner sc = new Scanner(file);
                n = sc.nextInt();
                if(n <= 0 || n > 20) throw new MyArithmeticException("Matrix size must be between 1 and 20");

                matrixA = new int[n][n];
                matrixB = new int[n][n];
                vectorX = new int[n];

                // зчитування матриці A
                for(int i=0;i<n;i++) {
                    for(int j=0;j<n;j++) {
                        if(!sc.hasNextInt()) throw new NumberFormatException("Invalid number format in matrix A");
                        matrixA[i][j] = sc.nextInt();
                        if(matrixA[i][j] == 999) throw new MyArithmeticException("Value 999 is not allowed");
                    }
                }

                // зчитування матриці B
                for(int i=0;i<n;i++) {
                    for(int j=0;j<n;j++) {
                        if(!sc.hasNextInt()) throw new NumberFormatException("Invalid number format in matrix B");
                        matrixB[i][j] = sc.nextInt();
                        if(matrixB[i][j] == 999) throw new MyArithmeticException("Value 999 is not allowed");
                    }
                }

                sc.close();

                // обчислення вектора X
                for(int i=0;i<n;i++) {
                    int negA = 0, negB = 0;
                    for(int j=0;j<n;j++) {
                        if(matrixA[i][j] < 0) negA++;
                        if(matrixB[i][j] < 0) negB++;
                    }
                    vectorX[i] = (negA == negB)? 1 : 0;
                }

                // відображення у таблицях
                tableA.setModel(createTableModel(matrixA));
                tableB.setModel(createTableModel(matrixB));
                tableX.setModel(createVectorModel(vectorX));

                statusLabel.setText("Status: Matrices loaded successfully");

            } catch (FileNotFoundException ex) {
                JOptionPane.showMessageDialog(this, "File not found: " + ex.getMessage());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid number format: " + ex.getMessage());
            } catch (MyArithmeticException ex) {
                JOptionPane.showMessageDialog(this, "Custom exception: " + ex.getMessage());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Unknown error: " + ex.getMessage());
            }
        }
    }

    private DefaultTableModel createTableModel(int[][] matrix) {
        String[] columns = new String[matrix.length];
        for(int i=0;i<columns.length;i++) columns[i] = "C"+(i+1);

        DefaultTableModel model = new DefaultTableModel(columns, 0);
        for(int i=0;i<matrix.length;i++) {
            Object[] row = new Object[matrix.length];
            for(int j=0;j<matrix.length;j++) {
                row[j] = matrix[i][j];
            }
            model.addRow(row);
        }
        return model;
    }

    private DefaultTableModel createVectorModel(int[] vector) {
        String[] columns = {"X"};
        DefaultTableModel model = new DefaultTableModel(columns,0);
        for(int i=0;i<vector.length;i++) {
            Object[] row = {vector[i]};
            model.addRow(row);
        }
        return model;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Lab62::new);
    }
}
