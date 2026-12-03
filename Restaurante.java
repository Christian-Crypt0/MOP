import java.util.ArrayList;
import java.util.Scanner;

public class Restaurante {
    static class Plato {
        String nombre;
        double precio;

        Plato(String nombre, double precio) {
            this.nombre = nombre;
            this.precio = precio;
        }
    }

    static class LineaPedido {
        Plato plato;
        int cantidad;

        LineaPedido(Plato plato, int cantidad) {
            this.plato = plato;
            this.cantidad = cantidad;
        }

        double getSubtotal() {
            return plato.precio * cantidad;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<LineaPedido> pedido = new ArrayList<LineaPedido>();

        ArrayList<Plato> entradas = new ArrayList<Plato>();
        entradas.add(new Plato("Pan de ajo", 3.50));
        entradas.add(new Plato("Croquetas caseras", 6.00));
        entradas.add(new Plato("Ensalada mediterranea", 7.50));
        entradas.add(new Plato("Sopa del dia", 5.50));

        ArrayList<Plato> principales = new ArrayList<Plato>();
        principales.add(new Plato("Paella valenciana", 14.50));
        principales.add(new Plato("Hamburguesa completa", 12.00));
        principales.add(new Plato("Pollo a la brasa", 11.50));
        principales.add(new Plato("Pasta boloñesa", 10.50));
        principales.add(new Plato("Merluza a la plancha", 13.50));
        principales.add(new Plato("Ensalada cesar con pollo", 9.50));

        ArrayList<Plato> postres = new ArrayList<Plato>();
        postres.add(new Plato("Tarta de chocolate", 5.50));
        postres.add(new Plato("Helado", 4.00));
        postres.add(new Plato("Tiramisu", 5.00));
        postres.add(new Plato("Fruta del tiempo", 3.50));

        ArrayList<Plato> bebidas = new ArrayList<Plato>();
        bebidas.add(new Plato("Agua", 1.50));
        bebidas.add(new Plato("Refresco", 2.50));
        bebidas.add(new Plato("Cerveza", 3.00));
        bebidas.add(new Plato("Vino de la casa", 4.50));
        bebidas.add(new Plato("Cafe", 1.80));

        boolean abierto = true;

        while (abierto) {
            System.out.println("\n=================================");
            System.out.println("   BIENVENIDO A SABOR DEL SOL");
            System.out.println("=================================");
            System.out.println("1. Ver entradas");
            System.out.println("2. Ver platos principales");
            System.out.println("3. Ver postres");
            System.out.println("4. Ver bebidas");
            System.out.println("5. Ver mi pedido");
            System.out.println("6. Finalizar pedido");
            System.out.println("7. Vaciar pedido");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opcion: ");

            int opcion = leerEntero(scanner);

            switch (opcion) {
                case 1:
                    seleccionarPlato(scanner, entradas, pedido);
                    break;
                case 2:
                    seleccionarPlato(scanner, principales, pedido);
                    break;
                case 3:
                    seleccionarPlato(scanner, postres, pedido);
                    break;
                case 4:
                    seleccionarPlato(scanner, bebidas, pedido);
                    break;
                case 5:
                    mostrarPedido(pedido);
                    break;
                case 6:
                    finalizarPedido(scanner, pedido);
                    pedido.clear();
                    abierto = preguntarContinuar(scanner);
                    break;
                case 7:
                    pedido.clear();
                    System.out.println("\nEl pedido se ha vaciado.");
                    break;
                case 8:
                    abierto = false;
                    System.out.println("\nGracias por visitar Sabor del Sol.");
                    break;
                default:
                    System.out.println("\nOpcion no valida.");
            }
        }

        scanner.close();
    }

    static void seleccionarPlato(Scanner scanner, ArrayList<Plato> platos,
                                ArrayList<LineaPedido> pedido) {
        System.out.println("\n-------------------------------");

        for (int i = 0; i < platos.size(); i++) {
            Plato plato = platos.get(i);
            System.out.printf("%d. %-25s %.2f EUR%n",
                    i + 1, plato.nombre, plato.precio);
        }

        System.out.println("0. Volver al menu");
        System.out.print("Seleccione un plato: ");

        int opcion = leerEntero(scanner);

        if (opcion == 0) {
            return;
        }

        if (opcion < 1 || opcion > platos.size()) {
            System.out.println("Opcion no valida.");
            return;
        }

        System.out.print("Cantidad: ");
        int cantidad = leerEntero(scanner);

        if (cantidad < 1) {
            System.out.println("La cantidad debe ser al menos 1.");
            return;
        }

        Plato plato = platos.get(opcion - 1);
        agregarAlPedido(pedido, plato, cantidad);
        System.out.printf("%d x %s añadido al pedido.%n",
                cantidad, plato.nombre);
    }

    static void agregarAlPedido(ArrayList<LineaPedido> pedido,
                                Plato plato, int cantidad) {
        for (LineaPedido linea : pedido) {
            if (linea.plato.nombre.equals(plato.nombre)) {
                linea.cantidad += cantidad;
                return;
            }
        }

        pedido.add(new LineaPedido(plato, cantidad));
    }

    static void mostrarPedido(ArrayList<LineaPedido> pedido) {
        System.out.println("\n============== MI PEDIDO ==============");

        if (pedido.isEmpty()) {
            System.out.println("El pedido esta vacio.");
            return;
        }

        double subtotal = 0;

        for (LineaPedido linea : pedido) {
            subtotal += linea.getSubtotal();
            System.out.printf("%d x %-25s %.2f EUR%n",
                    linea.cantidad,
                    linea.plato.nombre,
                    linea.getSubtotal());
        }

        System.out.println("---------------------------------------");
        System.out.printf("Subtotal:                    %.2f EUR%n", subtotal);
    }

    static void finalizarPedido(Scanner scanner,
                                ArrayList<LineaPedido> pedido) {
        if (pedido.isEmpty()) {
            System.out.println("\nNo hay productos en el pedido.");
            return;
        }

        double subtotal = 0;
        System.out.println("\n=========== RESUMEN DE COMPRA ==========");

        for (LineaPedido linea : pedido) {
            double importe = linea.getSubtotal();
            subtotal += importe;
            System.out.printf("%d x %-25s %.2f EUR%n",
                    linea.cantidad, linea.plato.nombre, importe);
        }

        double iva = subtotal * 0.10;
        double totalSinPropina = subtotal + iva;

        System.out.println("---------------------------------------");
        System.out.printf("Subtotal:                    %.2f EUR%n", subtotal);
        System.out.printf("IVA (10%%):                   %.2f EUR%n", iva);

        System.out.print("Propina (0 para ninguna): ");
        double propina = leerDecimal(scanner);
        if (propina < 0) {
            propina = 0;
        }

        double total = totalSinPropina + propina;
        System.out.printf("Propina:                     %.2f EUR%n", propina);
        System.out.printf("TOTAL A PAGAR:               %.2f EUR%n", total);

        System.out.println("\nForma de pago:");
        System.out.println("1. Tarjeta");
        System.out.println("2. Efectivo");
        System.out.print("Seleccione una opcion: ");
        int pago = leerEntero(scanner);

        if (pago == 1) {
            System.out.println("Pago realizado con tarjeta.");
        } else if (pago == 2) {
            System.out.print("Dinero entregado: ");
            double entregado = leerDecimal(scanner);

            if (entregado < total) {
                System.out.println("Dinero insuficiente. Pago cancelado.");
                return;
            }

            System.out.printf("Cambio a devolver:           %.2f EUR%n",
                    entregado - total);
        } else {
            System.out.println("Forma de pago no valida. Pedido cancelado.");
            return;
        }

        System.out.println("\n¡Pedido confirmado!");
        System.out.println("Tiempo estimado: 25-35 minutos.");
    }

    static boolean preguntarContinuar(Scanner scanner) {
        System.out.print("\n¿Hacer otro pedido? (s/n): ");
        String respuesta = scanner.next();
        return respuesta.equalsIgnoreCase("s");
    }

    static int leerEntero(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Introduzca un numero valido: ");
        }
        return scanner.nextInt();
    }

    static double leerDecimal(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            scanner.next();
            System.out.print("Introduzca un importe valido: ");
        }
        return scanner.nextDouble();
    }
}
