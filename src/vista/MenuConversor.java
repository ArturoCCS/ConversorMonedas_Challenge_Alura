package vista;
import modelo.Conversor;
import java.util.Scanner;

public class MenuConversor {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion = 0;
        Conversor conversor = new Conversor();

        while (opcion != 7) {
            System.out.println("""
            ****************************************************
            Sea bienvenido/a al Conversor de Moneda =]
            ----------------------------------------------------
            1) Dólar           ==> Peso argentino
            2) Peso argentino  ==> Dólar
            3) Dólar           ==> Real brasileño
            4) Real brasileño  ==> Dólar
            5) Dólar           ==> Peso colombiano
            6) Peso colombiano ==> Dólar
            7) Salir
            Elija una opción válida:
            ****************************************************
            """);

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número del 1 al 7.");
                continue;
            }

            String base = "";
            String destino = "";
            String nombreBase = "";
            String nombreDestino = "";

            switch (opcion) {
                case 1:
                    base = "USD"; destino = "ARS";
                    nombreBase = "Dólar"; nombreDestino = "Peso argentino";
                    break;
                case 2:
                    base = "ARS"; destino = "USD";
                    nombreBase = "Peso argentino"; nombreDestino = "Dólar";
                    break;
                case 3:
                    base = "USD"; destino = "BRL";
                    nombreBase = "Dólar"; nombreDestino = "Real brasileño";
                    break;
                case 4:
                    base = "BRL"; destino = "USD";
                    nombreBase = "Real brasileño"; nombreDestino = "Dólar";
                    break;
                case 5:
                    base = "USD"; destino = "COP";
                    nombreBase = "Dólar"; nombreDestino = "Peso colombiano";
                    break;
                case 6:
                    base = "COP"; destino = "USD";
                    nombreBase = "Peso colombiano"; nombreDestino = "Dólar";
                    break;
                case 7:
                    System.out.println("¡Hasta luego!");
                    continue;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
                    continue;
            }

            System.out.printf("Seleccionaste: %s ==> %s%n", nombreBase, nombreDestino);
            System.out.print("Ingrese el monto en " + nombreBase + " (" + base + "): ");
            double monto = 0.0;
            try {
                monto = Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Monto inválido. Intente de nuevo.");
                continue;
            }

            try {
                double tasa = conversor.getValorMonetario(base, destino);
                double resultado = monto * tasa;
                System.out.printf("%.2f %s equivalen a %.2f %s (Tasa: %.4f)%n", monto, base, resultado, destino, tasa);
            } catch (Exception e) {
                System.out.println("No se pudo obtener la tasa de conversión. Verifique los datos o la conexión.");
            }
        }
        scanner.close();
    }
}