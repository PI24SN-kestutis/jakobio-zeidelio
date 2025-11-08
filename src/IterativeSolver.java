import java.util.Arrays;

public class IterativeSolver {

    // Sistema
    private static final double[][] A0 = {
            {-1, 6, -2},
            { 4,-3,  1},
            { 2,-3,  7}
    };
    private static final double[] F0 = {12, -5.2, -4.6};

    // Permutacija (2,1,3)
    private static final boolean USE_PERMUTED = true;
    private static final int[] PERM = {1, 0, 2};

    private static final double EPS = 0.01;
    private static final int MAX_ITERS = 1000;

    public static void main(String[] args) {
        double[][] A = A0;
        double[] F = F0;

        if (USE_PERMUTED) {
            A = permuteRows(A0, PERM);
            F = permuteVec(F0, PERM);
            System.out.println("Naudojama eiluciu permutacija (2,1,3) – geresnis konvergavimas.");
        } else {
            System.out.println("Be permutacijos Jakobio metodas diverguoja.");
        }

        // Jakobis
        System.out.println("\n=== Paprastuju iteraciju (Jakobio) metodas ===");
        double[] xJacobi = solveJacobi(A, F, EPS, MAX_ITERS);

        double[] zJacobi = residualVector(A, xJacobi, F);
        System.out.println("→ Netikciu vektorius Z (Jakobis):");
        printVector(zJacobi, "Z");
        System.out.printf("||Z||∞ = %.6f%n", infinityNorm(zJacobi));

        // Zeidelis
        System.out.println("\n=== Zeidelio (Gauss–Seidel) metodas ===");
        double[] xSeidel = solveSeidel(A, F, EPS, MAX_ITERS);

        double[] zSeidel = residualVector(A, xSeidel, F);
        System.out.println("→ Netikciu vektorius Z (Zeidelis):");
        printVector(zSeidel, "Z");
        System.out.printf("||Z||∞ = %.6f%n", infinityNorm(zSeidel));
    }

    // Jakobio metodas
    private static double[] solveJacobi(double[][] A, double[] F, double eps, int maxIters) {
        int n = F.length;
        double[] xOld = new double[n];
        double[] xNew = new double[n];
        Arrays.fill(xOld, 0.0);
        int iter = 0;

        while (iter < maxIters) {
            iter++;
            for (int i = 0; i < n; i++) {
                double sum = 0;
                for (int j = 0; j < n; j++)
                    if (j != i) sum += A[i][j] * xOld[j];
                xNew[i] = (F[i] - sum) / A[i][i];
            }
            double diff = infinityNorm(diffVector(xNew, xOld));

            if (iter == 1 || iter % 5 == 0 || diff < eps)
                System.out.printf("Iteracija %2d: %s  Δ∞ = %.5f%n", iter, Arrays.toString(xNew), diff);

            if (diff < eps) {
                System.out.println("→ Tikslumas pasiektas po " + iter + " iteracijų.");
                return xNew;
            }
            System.arraycopy(xNew, 0, xOld, 0, n);
        }
        System.out.println("× Pasiekta MAX_ITERS be Δ∞ < ε.");
        return xNew;
    }

    // Zeidelio metodas
    private static double[] solveSeidel(double[][] A, double[] F, double eps, int maxIters) {
        int n = F.length;
        double[] x = new double[n];
        Arrays.fill(x, 0.0);
        int iter = 0;

        while (iter < maxIters) {
            iter++;
            double[] prev = Arrays.copyOf(x, n);

            for (int i = 0; i < n; i++) {
                double sum = 0;
                for (int j = 0; j < n; j++)
                    if (j != i) sum += A[i][j] * x[j];
                x[i] = (F[i] - sum) / A[i][i];
            }

            double diff = infinityNorm(diffVector(x, prev));

            if (iter == 1 || iter % 5 == 0 || diff < eps)
                System.out.printf("Iteracija %2d: %s  Δ∞ = %.5f%n", iter, Arrays.toString(x), diff);

            if (diff < eps) {
                System.out.println("→ Tikslumas pasiektas po " + iter + " iteracijų.");
                return x;
            }
        }
        System.out.println("× Pasiekta MAX_ITERS be Δ∞ < ε.");
        return x;
    }

    // --- Pagalbinės ---
    private static double[][] permuteRows(double[][] A, int[] p) {
        double[][] B = new double[p.length][A[0].length];
        for (int i = 0; i < p.length; i++)
            B[i] = Arrays.copyOf(A[p[i]], A[0].length);
        return B;
    }

    private static double[] permuteVec(double[] v, int[] p) {
        double[] w = new double[p.length];
        for (int i = 0; i < p.length; i++)
            w[i] = v[p[i]];
        return w;
    }

    private static double[] diffVector(double[] a, double[] b) {
        double[] d = new double[a.length];
        for (int i = 0; i < a.length; i++) d[i] = a[i] - b[i];
        return d;
    }

    private static double infinityNorm(double[] v) {
        double m = 0;
        for (double t : v) m = Math.max(m, Math.abs(t));
        return m;
    }

    private static double[] residualVector(double[][] A, double[] X, double[] F) {
        int n = F.length;
        double[] Z = new double[n];
        for (int i = 0; i < n; i++) {
            double s = 0;
            for (int j = 0; j < n; j++) s += A[i][j] * X[j];
            Z[i] = s - F[i];
        }
        return Z;
    }

    private static void printVector(double[] v, String name) {
        System.out.print(name + " = [");
        for (int i = 0; i < v.length; i++) {
            System.out.printf("%.6f", v[i]);
            if (i < v.length - 1) System.out.print(", ");
        }
        System.out.println("]");
    }
}
