import java.util.Scanner;
import java.util.Locale;

public class TeoriaDeColas {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        // Datos del sistema
        int bombas = 3;
        double tiempoServicio = 7.0;
        double mu = 60.0 / tiempoServicio;

        System.out.println("  Teoria de colas");

        System.out.print("Cuantas horas deseas analizar ");

        int horas = sc.nextInt();

        if (horas <= 0) {
            System.out.println("Las horas deben ser mayores que cero.");
            return;
        }

        double sumaLlegadas = 0;

        for (int i = 1; i <= horas; i++) {
            System.out.println("Hora " + i);

            double lambda;

            while (true) {
                System.out.print(
                    "Tasa de llegada (autos por hora): "
                );
                lambda = sc.nextDouble();

                if (!Double.isFinite(lambda) || lambda < 0) {
                    System.out.println("La tasa debe ser un número finito y no negativo.");
                } else {
                    break;
                }
            }
            
            sumaLlegadas += lambda;

            // Utilizacion de las bombas
            double rho = lambda / (bombas * mu);

            if (rho >= 1) {
                System.out.println(
                        "El sistema no es estable con esta llegada.");
                System.out.println(
                        "La tasa de llegada debe ser menor que "
                                + (bombas * mu) + " autos por hora.");
                continue;
            }

            // Calculo de P0
            double a = lambda / mu;

            double suma = 0;

            for (int n = 0; n < bombas; n++) {
                suma += Math.pow(a, n) / factorial(n);
            }

            double termino = Math.pow(a, bombas) /
                    (factorial(bombas) * (1 - rho));

            double P0 = 1 / (suma + termino);

            // Probabilidad de esperar
            double Pw = termino * P0;

            // Tiempo promedio de espera
            double Wq = Pw / (bombas * mu - lambda);

            // Automoviles promedio en la fila
            double Lq = lambda * Wq;

            // Tiempo total en el sistema
            double W = Wq + (1 / mu);

            // Resultados
            System.out.println("\nResultados M/M/3");

            System.out.printf(
                    "Utilizacion de bombas: %.2f%%%n",
                    rho * 100);

            System.out.printf(
                    "Probabilidad de esperar: %.2f%%%n",
                    Pw * 100);

            System.out.printf(
                    "Espera promedio: %.2f minutos%n",
                    Wq * 60);

            System.out.printf(
                    "Tiempo total en el sistema: %.2f minutos%n",
                    W * 60);

            System.out.printf(
                    "Autos promedio en la fila: %.3f%n",
                    Lq);

            System.out.printf(
                    "Probabilidad de sistema vacio: %.2f%%%n",
                    P0 * 100);
        }

        System.out.println("       Fin del analisis");

        System.out.printf(
                "Total de llegadas ingresadas: %.0f autos%n",
                sumaLlegadas);

        sc.close();
    }

    // Funcion para calcular factorial
    public static double factorial(int n) {

        double resultado = 1;

        for (int i = 1; i <= n; i++) {
            resultado *= i;
        }

        return resultado;
    }
}