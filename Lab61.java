import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

// Клас для зберігання інформації про лінію
class Line {
    ArrayList<Point> points;
    Color color;
    int thickness;

    public Line(Color color, int thickness) {
        this.points = new ArrayList<>();
        this.color = color;
        this.thickness = thickness;
    }
}

// Панель для малювання
class DrawPanel extends JPanel {
    private ArrayList<Line> lines = new ArrayList<>();
    private Line currentLine;
    private Color currentColor = Color.BLACK;
    private int currentThickness = 2;

    public DrawPanel() {
        setBackground(Color.WHITE);

        // Обробка миші
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                currentLine = new Line(currentColor, currentThickness);
                currentLine.points.add(e.getPoint());
                lines.add(currentLine);
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                currentLine = null;
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (currentLine != null) {
                    currentLine.points.add(e.getPoint());
                    repaint();
                }
            }
        });
    }

    // Малювання ліній
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Line line : lines) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setColor(line.color);
            g2.setStroke(new BasicStroke(line.thickness, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            for (int i = 0; i < line.points.size() - 1; i++) {
                Point p1 = line.points.get(i);
                Point p2 = line.points.get(i + 1);
                g2.drawLine(p1.x, p1.y, p2.x, p2.y);
            }
        }
    }

    // Методи для зміни кольору і товщини
    public void setCurrentColor(Color color) {
        this.currentColor = color;
    }

    public void setCurrentThickness(int thickness) {
        this.currentThickness = thickness;
    }
}

// основний клас програми
public class Lab61 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Simple Paint Application");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);

            DrawPanel drawPanel = new DrawPanel();
            frame.add(drawPanel, BorderLayout.CENTER);

            // --- Меню
            JMenuBar menuBar = new JMenuBar();

            // Меню кольорів
            JMenu colorMenu = new JMenu("Color");
            JMenuItem blackItem = new JMenuItem("Black");
            blackItem.addActionListener(e -> drawPanel.setCurrentColor(Color.BLACK));
            JMenuItem redItem = new JMenuItem("Red");
            redItem.addActionListener(e -> drawPanel.setCurrentColor(Color.RED));
            JMenuItem blueItem = new JMenuItem("Blue");
            blueItem.addActionListener(e -> drawPanel.setCurrentColor(Color.BLUE));
            JMenuItem greenItem = new JMenuItem("Green");
            greenItem.addActionListener(e -> drawPanel.setCurrentColor(Color.GREEN));
            colorMenu.add(blackItem);
            colorMenu.add(redItem);
            colorMenu.add(blueItem);
            colorMenu.add(greenItem);

            // Меню товщини
            JMenu thicknessMenu = new JMenu("Thickness");
            JMenuItem thinItem = new JMenuItem("2 px");
            thinItem.addActionListener(e -> drawPanel.setCurrentThickness(2));
            JMenuItem mediumItem = new JMenuItem("5 px");
            mediumItem.addActionListener(e -> drawPanel.setCurrentThickness(5));
            JMenuItem thickItem = new JMenuItem("10 px");
            thickItem.addActionListener(e -> drawPanel.setCurrentThickness(10));
            thicknessMenu.add(thinItem);
            thicknessMenu.add(mediumItem);
            thicknessMenu.add(thickItem);

            menuBar.add(colorMenu);
            menuBar.add(thicknessMenu);

            frame.setJMenuBar(menuBar);

            frame.setVisible(true);
        });
    }
}
