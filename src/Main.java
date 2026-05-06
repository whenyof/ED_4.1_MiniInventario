import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void buscarProducto(ArrayList<String> productos, String nombreBuscado) {
        boolean encontrado = false;
        for (String producto : productos) {
            if (producto.equalsIgnoreCase(nombreBuscado)) {
                encontrado = true;
                break;
            }
        }
        if (encontrado) {
            System.out.println("Producto encontrado en el inventario.");
        } else {
            System.out.println("El producto no existe en el inventario.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> productos = new ArrayList<>();
        int opcion;

        System.out.println("MiniInventario iniciado correctamente.");
        System.out.println("Version inicial con gestion basica de productos.");

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Anadir producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Buscar producto");
            System.out.println("4. Salir");
            System.out.print("Opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del producto: ");
                    productos.add(sc.nextLine());
                    System.out.println("Producto anadido.");
                    break;
                case 2:
                    if (productos.isEmpty()) {
                        System.out.println("No hay productos.");
                    } else {
                        for (int i = 0; i < productos.size(); i++) {
                            System.out.println((i + 1) + ". " + productos.get(i));
                        }
                    }
                    break;
                case 3:
                    System.out.print("Nombre a buscar: ");
                    buscarProducto(productos, sc.nextLine());
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 4);

        sc.close();
    }
}