import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SistemaBancario banco = SistemaBancario.getInstancia(); // Permite trabajar con un solo objeto tipo SistemaBancario

        // Crear empleados iniciales
        Empleado emp1 = new Empleado(
            "Carlos", "Ramirez", "45678912", "987654321",
            "carlos.ramirez@banco.com", "Av. Arequipa 123, Lima",
            "EMP-0001", "Cajero"
        );

        Empleado emp2 = new Empleado(
            "Lucia", "Torres", "47891234", "976543210",
            "lucia.torres@banco.com", "Jr. Los Pinos 450, Trujillo",
            "EMP-0002", "Asesora de Clientes"
        );

        Empleado emp3 = new Empleado(
            "Miguel", "Santos", "41234567", "965432187",
            "miguel.santos@banco.com", "Calle Central 98, Arequipa",
            "EMP-0003", "Gerente de Sucursal"
        );

        // Menu principal (Crear Empleado, Crear Cliente)
        while (true) {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Registrarse como empleado");
            System.out.println("2. Ser cliente del banco");
            System.out.println("3. Ver empleados, clientes y cuentas");
            System.out.println("4. Salir");
            System.out.print("Opción: ");
            String opcion = sc.nextLine().trim();

            switch (opcion) {
                case "1": 
                // Todo esto sera reemplazado por un metodo de SistemaBancario (Emj: contratarEmpleado(...) )
                    // Registrar un nuevo empleado
                    System.out.println("\n=== REGISTRO DE EMPLEADO ===");
                    System.out.print("Nombre: ");
                    String nombre = sc.nextLine().trim().toUpperCase();
                    System.out.print("Apellido: ");
                    String apellido = sc.nextLine().trim().toUpperCase();
                    System.out.print("DNI: ");
                    String dni = sc.nextLine().trim();
                    System.out.print("Teléfono: ");
                    String telefono = sc.nextLine().trim();
                    System.out.print("Correo: ");
                    String correo = sc.nextLine().trim();
                    System.out.print("Dirección: ");
                    String direccion = sc.nextLine().trim();
                    System.out.print("Cargo: ");
                    String cargo = sc.nextLine().trim().toUpperCase();

                    String idEmpleado = "EMP-" + (banco.listarEmpleados().size() + 1);
                    Empleado nuevoEmpleado = new Empleado(
                        nombre, apellido, dni, telefono, correo, direccion, idEmpleado, cargo
                    );
                    System.out.println("Empleado registrado: " + nuevoEmpleado);
                    break;

                case "2": // Registrar un cliente a través de un empleado
                    if (banco.listarEmpleados().isEmpty()) { // isEmpty() -> verifica si la lista esta vacia
                        System.out.println("No hay empleados disponibles. Registra al menos uno primero.");
                        break;
                    }

                    // Imprime lista de empleados disponibles
                    System.out.println("\nEmpleados disponibles:");
                    int i = 1;
                    for (Empleado e : banco.listarEmpleados()) {
                        System.out.println(i + ". " + e.getNombre() + " (" + e.getIdEmpleado() + ")");
                        i++;
                    }

                    // El cliente selecciona a un empleado que lo atienda
                    System.out.print("Seleccione el numero del empleado que lo atendera: ");
                    int empIndex = Integer.parseInt(sc.nextLine().trim()) - 1;
                    Empleado empleadoAtiende = banco.listarEmpleados().get(empIndex);

                    // Interaccion con el empleado para volverse Cliente
                    System.out.println("\nEl empleado " + empleadoAtiende.getNombre() + " lo atenderá ahora.");
                    empleadoAtiende.registrarCliente(empleadoAtiende); // Metodo de empleado para registrar un nuevo Cliente
                    break;

                case "3": // Case temporal para seguimiento de creacion de Empleado, Cliente y Cuenta
                    System.out.println("\n=== Empleados ===");
                    for (Empleado e : banco.listarEmpleados()) System.out.println(e);

                    System.out.println("\n=== Clientes ===");
                    for (Cliente c : banco.listarClientes()) System.out.println(c);

                    System.out.println("\n=== Cuentas ===");
                    for (Cuenta c : banco.listarCuentas()) System.out.println(c);

                    break;

                case "4": // Case para salir del programa
                    System.out.println("Saliendo del programa...");
                    sc.close();
                    return; // Linea que permite salir del switch y while (salir del programa)

                default:
                    System.out.println("Opción no válida, intente de nuevo.");
                    break;
            }
        }
    }
}
