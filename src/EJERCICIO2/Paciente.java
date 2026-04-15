package EJERCICIO2;

public class Paciente {
    //Atributos públicos
    public String nombre;
    public String id;
    public String tipoSeguro;

    //Atributos privados
    private int edad;
    private double costoConsulta;
    private int numeroConsultas;
    private int prioridad;

    //Constructor
    public Paciente(String nombre, String id, String tipoSeguro,
                    int edad, double costoConsulta, int numeroConsultas, int prioridad) {

        this.nombre = nombre;
        this.id = id;
        this.tipoSeguro = tipoSeguro;

        setEdad(edad);
        setCostoConsulta(costoConsulta);
        setNumeroConsultas(numeroConsultas);
        setPrioridad(prioridad);
    }

    //GETTERS Y SETTERS CON VALIDACIÓN

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;
        } else {
            System.out.println("Error: Edad inválida");
        }
    }

    public double getCostoConsulta() {
        return costoConsulta;
    }

    public void setCostoConsulta(double costoConsulta) {
        if (costoConsulta > 0) {
            this.costoConsulta = costoConsulta;
        } else {
            System.out.println("Error: Costo inválido");
        }
    }

    public int getNumeroConsultas() {
        return numeroConsultas;
    }

    public void setNumeroConsultas(int numeroConsultas) {
        if (numeroConsultas >= 0) {
            this.numeroConsultas = numeroConsultas;
        } else {
            System.out.println("Error: Número de consultas inválido");
        }
    }

    public int getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(int prioridad) {
        if (prioridad >= 1 && prioridad <= 5) {
            this.prioridad = prioridad;
        } else {
            System.out.println("Error: Prioridad debe estar entre 1 y 5");
        }
    }

    //METODOS DE LÓGICA

    public double calcularCostoTotal() {
        return costoConsulta * numeroConsultas;
    }

    public double calcularDescuento() {
        switch (tipoSeguro) {
            case "Basico":
                return calcularCostoTotal() * 0.10;
            case "Premium":
                return calcularCostoTotal() * 0.20;
            default:
                return 0;
        }
    }

    public double calcularCostoFinal() {
        return calcularCostoTotal() - calcularDescuento();
    }

    public String clasificarPrioridad() {
        if (prioridad >= 4) {
            return "Alta prioridad";
        } else if (prioridad >= 2) {
            return "Prioridad media";
        } else {
            return "Prioridad baja";
        }
    }

    public String generarMensaje() {
        String clasificacion = clasificarPrioridad();

        switch (clasificacion) {
            case "Alta prioridad":
                return "Atención inmediata requerida";
            case "Prioridad media":
                return "Seguimiento necesario";
            default:
                return "Control regular";
        }
    }

    //MOSTRAR RESULTADOS

    public void mostrarReporte() {
        System.out.println("=== REPORTE DEL PACIENTE ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("ID: " + id);
        System.out.println("Seguro: " + tipoSeguro);
        System.out.println("Edad: " + edad);
        System.out.println("Consultas: " + numeroConsultas);
        System.out.println("Costo total: " + calcularCostoTotal());
        System.out.println("Descuento: " + calcularDescuento());
        System.out.println("Costo final: " + calcularCostoFinal());
        System.out.println("Prioridad: " + clasificarPrioridad());
        System.out.println("Mensaje: " + generarMensaje());
    }
}

