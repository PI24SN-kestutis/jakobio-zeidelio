import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class IterationComparison extends JFrame {

    private static final double EPS = 0.01;

    //================== JAKOBIO METODAS ==================//
    private static DefaultTableModel jacobiTable() {
        String[] cols = {"k", "x₁", "x₂", "x₃", "Δ∞"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        double x1 = 0, x2 = 0, x3 = 0; // pradinis vektorius
        double diff;
        int k = 0;

        do {
            double old1 = x1, old2 = x2, old3 = x3;

            // Paprastųjų iteracijų (Jakobio) formulės
            double nx1 = (-5.2 + 3 * old2 - old3) / 4;
            double nx2 = (12 + old1 + 2 * old3) / 6;
            double nx3 = (-4.6 - 2 * old1 + 3 * old2) / 7;

            diff = Math.max(Math.max(Math.abs(nx1 - old1), Math.abs(nx2 - old2)), Math.abs(nx3 - old3));

            x1 = nx1;
            x2 = nx2;
            x3 = nx3;
            k++;

            model.addRow(new Object[]{
                    k,
                    String.format("%.4f", x1),
                    String.format("%.4f", x2),
                    String.format("%.4f", x3),
                    String.format("%.4f", diff)
            });
        } while (diff > EPS && k < 100);

        return model;
    }

    //================== ZEIDELIO METODAS ==================//
    private static DefaultTableModel zeidelTable() {
        String[] cols = {"k", "x₁", "x₂", "x₃", "Δ∞"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);

        double x1 = 0, x2 = 0, x3 = 0;
        double diff;
        int k = 0;

        do {
            double old1 = x1, old2 = x2, old3 = x3;

            // Zeidelio formulės (Gauss–Seidel)
            x1 = (-5.2 + 3 * x2 - x3) / 4;
            x2 = (12 + x1 + 2 * x3) / 6;
            x3 = (-4.6 - 2 * x1 + 3 * x2) / 7;

            diff = Math.max(Math.max(Math.abs(x1 - old1), Math.abs(x2 - old2)), Math.abs(x3 - old3));
            k++;

            model.addRow(new Object[]{
                    k,
                    String.format("%.4f", x1),
                    String.format("%.4f", x2),
                    String.format("%.4f", x3),
                    String.format("%.4f", diff)
            });
        } while (diff > EPS && k < 100);

        return model;
    }

    //================== LANGO STRUKTŪRA ==================//
    public IterationComparison() {
        setTitle("Paprastųjų iteracijų ir Zeidelio metodai (ε = 0.01)");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(650, 450);
        setLocationRelativeTo(null);

        JTabbedPane tabs = new JTabbedPane();

        JTable jacobi = new JTable(jacobiTable());
        jacobi.setFont(new Font("Consolas", Font.PLAIN, 14));
        jacobi.setRowHeight(24);
        tabs.addTab("Jakobio metodas", new JScrollPane(jacobi));

        JTable zeidel = new JTable(zeidelTable());
        zeidel.setFont(new Font("Consolas", Font.PLAIN, 14));
        zeidel.setRowHeight(24);
        tabs.addTab("Zeidelio metodas", new JScrollPane(zeidel));

        add(tabs);
    }

    //================== MAIN ==================//
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new IterationComparison().setVisible(true));
    }
}
