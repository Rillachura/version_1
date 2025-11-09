import java.util.ArrayList;

class SistemaBancario {
    private ArrayList<Cuenta> cuentas;
    private ArrayList<Cliente> clientes;
    private ArrayList<Empleado> empleados;
    private String nombre;

    private static SistemaBancario instancia;

    // Contadores para IDs unicos
    private static int contadorClientes = 1;
    private static int contadorCuentas = 1000;
    private static int contadorEmpleados = 4;

    // Constructor privado
    private SistemaBancario(String nombre) {
        this.nombre = nombre;
        this.cuentas = new ArrayList<>();
        this.clientes = new ArrayList<>();
        this.empleados = new ArrayList<>();
    }


    public static SistemaBancario getInstancia() {
        if (instancia == null){
            instancia = new SistemaBancario("Banco BCP");
        }
        return instancia;
    }

    // Metodos de registro ( agregacion a las listas )
    public void registrarCliente(Cliente cliente) { 
        if (cliente != null && buscarClientePorDni(cliente.getDni()) == null) {
            clientes.add(cliente);   
        }
    }
    public void registrarEmpleado(Empleado empleado) { 
        if (empleado != null && buscarEmpleadoPorId(empleado.getIdEmpleado()) == null) {
            empleados.add(empleado);
        }
    }
    public void registrarCuenta(Cuenta cuenta) { 
        if (cuenta != null && buscarCuenta(cuenta.getNumeroCuenta()) == null) {
            cuentas.add(cuenta);
        }
    }

    // Metodos de busqueda
    public Cliente buscarClientePorDni(String dni) {
        for (Cliente c : clientes) {
            if (c.getDni().equals(dni)) return c;
        }
        return null;
    }

    public Cliente buscarClientePorId(String id) {
        for (Cliente c : clientes) {
            if (c.getIdCliente().equals(id)) return c;
        }
        return null;
    }

    public Empleado buscarEmpleadoPorId(String id) {
        for (Empleado e : empleados) if (e.getIdEmpleado().equals(id)) return e;
        return null;
    }

    public Cuenta buscarCuenta(String numero) {
        for (Cuenta c : cuentas) if (c.getNumeroCuenta().equals(numero)) return c;
        return null;
    }

    // Generadores de IDs
    public String generarIdCliente() {
        return String.format("CLI-%04d", contadorClientes++); // Ej: CLI-0001
    }

    public String generarNumeroCuenta() {
        return String.format("CTA-%06d", contadorCuentas++); // Ej: CTA-001000
    }

    public String generarIdEmpleado() {
        return String.format("EMP-%04d", contadorClientes++); // Ej: EMP-0004
    }

    // ArrayLits de cliente, cuentas, empleados
    public ArrayList<Cliente> listarClientes() { return new ArrayList<>(clientes); }
    public ArrayList<Empleado> listarEmpleados() { return new ArrayList<>(empleados); }
    public ArrayList<Cuenta> listarCuentas() { return new ArrayList<>(cuentas); }

    // Fondo total del banco (suma de saldo de todas las cuentas)
    public double calcularTotalFondos() {
        double total = 0;
        for (Cuenta c : cuentas) total += c.getSaldo();
        return total;
    }

    // Nombre del banco :v
    public String getNombre() {
        return nombre;
    }
}