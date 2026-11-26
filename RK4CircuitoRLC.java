
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Locale;

public class RK4CircuitoRLC {

    public static double[] evaluarSistema(double t, double[] Y) {
        double y1 = Y[0];
        double y2 = Y[1];

        // TODO 1: Sistema equivalente
        double dy1 = y2;
        double dy2 = -0.4 * y2 - y1;

        return new double[]{dy1, dy2};
    }

    public static double[] sumaEscalada(
            double[] A, double factor, double[] B) {

        double[] res = new double[A.length];

        for (int i = 0; i < A.length; i++) {
            res[i] = A[i] + factor * B[i];
        }

        return res;
    }

    public static double solucionExacta(double t) {
        double wd = Math.sqrt(0.96);

        return Math.exp(-0.2 * t) *
                (Math.cos(wd * t) +
                (0.2 / wd) * Math.sin(wd * t));
    }

    public static void simular(double h) throws IOException {

        int nPuntos = 25;
        double[] Y = {1.0, 0.0};
        double t = 0.0;
        double errorMaximo = 0.0;

        String archivo = "resultados_h_" + h + ".csv";

        try (PrintWriter csv = new PrintWriter(archivo)) {

            System.out.println("\n========================================");
            System.out.println("CIRCUITO RLC - METODO RK4 VECTORIAL");
            System.out.println("Tamano de paso h = " + h);
            System.out.println("========================================");

            System.out.printf(
                "%-4s %-8s %-12s %-12s %-12s %-14s%n",
                "n", "Tiempo", "Carga", "Corriente",
                "Exacta", "Error absoluto"
            );

            csv.println("n,Tiempo,Carga,Corriente,Exacta,Error");

            for (int i = 0; i <= nPuntos; i++) {

                double exacta = solucionExacta(t);
                double error = Math.abs(exacta - Y[0]);

                errorMaximo = Math.max(errorMaximo, error);

                System.out.printf(
                    "%-4d %-8.2f %-12.6f %-12.6f %-12.6f %-14.8f%n",
                    i, t, Y[0], Y[1], exacta, error
                );

                csv.printf(
                    "%d,%.2f,%.10f,%.10f,%.10f,%.12f%n",
                    i, t, Y[0], Y[1], exacta, error
                );

                if (i == nPuntos) {
                    break;
                }

                double[] k1 = evaluarSistema(t, Y);

                double[] k2 = evaluarSistema(
                    t + h / 2.0,
                    sumaEscalada(Y, h / 2.0, k1)
                );

                double[] k3 = evaluarSistema(
                    t + h / 2.0,
                    sumaEscalada(Y, h / 2.0, k2)
                );

                // TODO 2: Calcular k4
                double[] k4 = evaluarSistema(
                    t + h,
                    sumaEscalada(Y, h, k3)
                );

                // TODO 3: Actualizar el vector Y
                for (int j = 0; j < Y.length; j++) {
                    Y[j] = Y[j] + (h / 6.0) *
                        (k1[j] + 2 * k2[j] +
                         2 * k3[j] + k4[j]);
                }

                t = (i + 1) * h;
            }

            System.out.printf(
                "%nError maximo: %.10f%n", errorMaximo
            );

            System.out.println("Archivo generado: " + archivo);
        }
    }

    public static void main(String[] args) throws IOException {

        Locale.setDefault(Locale.US);

        simular(0.2);
        simular(0.1);
        simular(0.05);

        System.out.println("\nSIMULACION FINALIZADA CORRECTAMENTE");
    }
}
