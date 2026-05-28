import java.util.Scanner;

public class TurisWeb {

    static final double FACTOR_TURISTICO = 1.30;

    // Matriz bidimensional de destinos [Destino][CostoBase, Popularidad]
    static String[] destinos = {"Guatapé", "Medellín", "Cartagena", "Bogotá", "Santa Marta"};
    static double[][] datosDestino = {
            {120000, 9},   // Guatapé
            {150000, 8},   // Medellín
            {300000, 10},  // Cartagena
            {100000, 7},   // Bogotá
            {280000, 9}    // Santa Marta
    };

    public String validarViajero(String nombre, int edad, double presupuesto, int dias) {
        if (nombre.isEmpty() || edad <= 0 || presupuesto <= 0 || dias <= 0) {
            return "⚠ ERROR: Datos del viajero inválidos.";
        }
        return "Viajero validado correctamente.";
    }

    public double calcularIndiceTuristico(double presupuesto, int dias, double popularidad) {
        return (presupuesto * FACTOR_TURISTICO * popularidad) / dias;
    }

    public String evaluarExperiencia(double indice) {
        if (indice >= 500000) {
            return "Experiencia TURISMO PREMIUM.";
        } else if (indice >= 250000) {
            return "Experiencia TURISMO CONFORT.";
        } else {
            return "Experiencia TURISMO ECONOMICO.";
        }
    }

    public void mostrarDestinos() {
        System.out.println("\n--- DESTINOS DISPONIBLES ---");
        for (int i = 0; i < destinos.length; i++) {
            System.out.println((i + 1) + ". " + destinos[i] +
                    " | Costo Base: $" + datosDestino[i][0] +
                    " | Popularidad: " + datosDestino[i][1]);
        }
    }

    public String generarReporteFinal(String nombre, String destino, double indice, String experiencia) {
        return "\n========= REPORTE TURISWEB =========" +
                "\nViajero: " + nombre +
                "\nDestino Seleccionado: " + destino +
                "\nÍndice Turístico Calculado: " + indice +
                "\nTipo de Experiencia Recomendada: " + experiencia +
                "\n====================================";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        TurisWeb sistema = new TurisWeb();

        System.out.println("Nombre del viajero: ");
        String nombre = sc.nextLine();

        System.out.println("Edad: ");
        int edad = sc.nextInt();

        System.out.println("Presupuesto disponible: ");
        double presupuesto = sc.nextDouble();

        System.out.println("Días disponibles para viajar: ");
        int dias = sc.nextInt();

        String estado = sistema.validarViajero(nombre, edad, presupuesto, dias);

        if (estado.contains("ERROR")) {
            System.out.println(estado);
            return;
        }

        sistema.mostrarDestinos();

        System.out.println("\nSeleccione el número del destino: ");
        int opcion = sc.nextInt();

        if (opcion < 1 || opcion > destinos.length) {
            System.out.println("⚠ Opción inválida.");
            return;
        }

        String destinoElegido = destinos[opcion - 1];
        double costoBase = datosDestino[opcion - 1][0];
        double popularidad = datosDestino[opcion - 1][1];

        double indice = sistema.calcularIndiceTuristico(presupuesto - costoBase, dias, popularidad);
        String experiencia = sistema.evaluarExperiencia(indice);

        System.out.println(sistema.generarReporteFinal(nombre, destinoElegido, indice, experiencia));
    }
}