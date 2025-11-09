import java.util.*;

class Empleado extends Persona {
    private String idEmpleado;
    private String cargo;

    public Empleado(String nombre, String apellido, String dni, String telefono, String correo, String direccion,
                    String idEmpleado, String cargo) {
        super(nombre, apellido, dni, telefono, correo, direccion);
        this.idEmpleado = idEmpleado;
        this.cargo = cargo;

        SistemaBancario.getInstancia().registrarEmpleado(this);
    }
    
    public Empleado() {}

    // Setters con validacion
        // Nombre
    public boolean setNombre(String nombre) {
        if (!Validador.esSoloLetras(nombre) || nombre.length() < 3 || nombre.length() > 16) return false;
        this.nombre = nombre.toUpperCase();
        return true;
    }
        // Apellido
    public boolean setApellido(String apellido) {
        if (!Validador.esSoloLetras(apellido) || apellido.length() < 3 || apellido.length() > 21) return false;
        this.apellido = apellido.toUpperCase();
        return true;
    }
        // DNI
    public boolean setDni(String dni) {
        if (!Validador.esDniValido(dni)) return false;
        this.dni = dni;
        return true;
    }
        // Telefono
    public boolean setTelefono(String telefono) {
        if (!Validador.esTelefonoValido(telefono)) return false;
        this.telefono = telefono;
        return true;
    }
        // Correo
    public boolean setCorreo(String correo) {
        if (!Validador.esCorreoValido(correo)) return false;
        this.correo = correo;
        return true;
    }

    public void setDireccion(String direccion) { this.direccion = direccion; } // Set comun de direccion
    public void setCargo(String cargo) { this.cargo = cargo.toUpperCase(); } // Set comun de cargo

    // Getters
    public String getIdEmpleado() { return idEmpleado; }
    public String getCargo() { return cargo; }
    
    public Transaccion depositar(Cliente cliente, Cuenta cuenta, double monto) {
        return cuenta.depositar(monto, this, cliente);
    }

    public Transaccion retirar(Cliente cliente, Cuenta cuenta, double monto) {
        return cuenta.retirar(monto, this, cliente);
    }

    // Registrar un nuevo cliente
    public void registrarCliente(Empleado empAtiende) {
        Scanner sc = new Scanner(System.in);
        SistemaBancario banco = SistemaBancario.getInstancia(); // Permite trabajar con un solo objeto tipo SistemaBancario

        System.out.println("\n=== REGISTRO DE NUEVO CLIENTE ===");

        Cliente nuevoCliente = new Cliente();

        // Nombre
        String nombre;
        do { 
            System.out.print(empAtiende.getNombre() + ": ¿Cuál es su nombre? ");
            nombre = sc.nextLine().trim().toUpperCase();
        } while (!nuevoCliente.setNombre(nombre));

        // Apellido
        String apellido;
        do { 
            System.out.print(empAtiende.getNombre() + ": ¿Y su apellido? ");
            apellido = sc.nextLine().trim().toUpperCase();
        } while (!nuevoCliente.setApellido(apellido));

        // DNI
        String dni;
        do { 
            System.out.print(empAtiende.getNombre() + ": ¿Su DNI? ");
            dni = sc.nextLine().trim();
            if (banco.buscarClientePorDni(dni) != null) {
                System.out.println("\nYa existe un cliente con ese DNI. Registro cancelado.");
                return;
            }
        } while (!nuevoCliente.setDni(dni));

        // Telefono
        String telefono;
        do { 
            System.out.print(empAtiende.getNombre() + ": ¿Su teléfono (9 dígitos)? ");
            telefono = sc.nextLine().trim();
        } while (!nuevoCliente.setTelefono(telefono));

        // Correo
        String correo;
        do { 
            System.out.print(empAtiende.getNombre() + ": ¿Su correo electrónico? ");
            correo = sc.nextLine().trim();
        } while (!nuevoCliente.setCorreo(correo));

        // Direccion
        System.out.print(empAtiende.getNombre() + ": ¿Dirección? ");
        String direccion = sc.nextLine().trim();
        nuevoCliente.setDireccion(direccion);

        // Crear ID único para cliente
        String idCliente = banco.generarIdCliente();
        nuevoCliente.setIdCliente(idCliente);
        
        // Crear cuenta asociada
        String numeroCuenta = banco.generarNumeroCuenta();
        Cuenta cuenta = new Cuenta(numeroCuenta, "Ahorros", 0.0);
        cuenta.agregarTitular(nuevoCliente); // Se le agrega un titular a la nueva cuenta
        nuevoCliente.agregarCuenta(cuenta); // Se le agrega una cuenta a el nuevo cliente

        // Registrar ambos en el sistema
        banco.registrarCliente(nuevoCliente);
        banco.registrarCuenta(cuenta);

        System.out.println("\nCliente registrado con éxito.");
        System.out.println("ID Cliente: " + idCliente);
        System.out.println("Número de cuenta: " + numeroCuenta);
    }

    @Override
    public String toString() {
        return "Empleado{ " + super.toString() + "\n | idEmpleado=" + idEmpleado + "\n | cargo=" + cargo + " }\n";
    }
}