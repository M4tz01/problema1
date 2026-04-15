package EJERCICIO1;

public class clase {
    //Atributos públicos
    public String nombre;
    public String area;

    //Atributos privados (encapsulados)
    private double montoVendido;
    private double porcentajeComision;
    private int cumplimientoMeta;

    //Constructor
    public clase(String nombre, String area, double montoVendido, double porcentajeComision, int cumplimientoMeta) {
        this.nombre = nombre;
        this.area = area;
        setMontoVendido(montoVendido);
        setPorcentajeComision(porcentajeComision);
        setCumplimientoMeta(cumplimientoMeta);
    }

    //GETTERS Y SETTERS CON VALIDACIÓN

    public double getMontoVendido() {
        return montoVendido;
    }

    public void setMontoVendido(double montoVendido) {
        if (montoVendido > 0) {
            this.montoVendido = montoVendido;
        } else {
            System.out.println("Error: El monto vendido debe ser mayor a 0");
        }
    }

    public double getPorcentajeComision() {
        return porcentajeComision;
    }

    public void setPorcentajeComision(double porcentajeComision) {
        if (porcentajeComision >= 0) {
            this.porcentajeComision = porcentajeComision;
        } else {
            System.out.println("Error: El porcentaje no puede ser negativo");
        }
    }

    public int getCumplimientoMeta() {
        return cumplimientoMeta;
    }

    public void setCumplimientoMeta(int cumplimientoMeta) {
        if (cumplimientoMeta >= 0 && cumplimientoMeta <= 100) {
            this.cumplimientoMeta = cumplimientoMeta;
        } else {
            System.out.println("Error: El cumplimiento debe estar entre 0 y 100");
        }
    }

    //LOGICA

    public double calcularComision() {
        return montoVendido * porcentajeComision / 100;
    }

    public double calcularIngresoTotal() {
        return montoVendido + calcularComision();
    }

    public String obtenerEstadoCumplimiento() {
        if (cumplimientoMeta >= 90) {
            return "Excelente";
        } else if (cumplimientoMeta >= 70) {
            return "Aceptable";
        } else {
            return "Bajo";
        }
    }

    public String generarMensajeDesempeno() {
        String estado = obtenerEstadoCumplimiento();

        switch (estado) {
            case "Excelente":
                return "Vendedor con desempeño sobresaliente";
            case "Aceptable":
                return "Vendedor con desempeño aceptable";
            default:
                return "Se requiere seguimiento comercial";
        }
    }

    // METODO PARA MOSTRAR RESULTADOS

    public void mostrarResultados() {
        System.out.println("=== INFORME DEL VENDEDOR ===");
        System.out.println("Nombre: " + nombre);
        System.out.println("Área: " + area);
        System.out.println("Monto vendido: " + montoVendido);
        System.out.println("Comisión: " + calcularComision());
        System.out.println("Ingreso total: " + calcularIngresoTotal());
        System.out.println("Cumplimiento: " + cumplimientoMeta + "%");
        System.out.println("Estado: " + obtenerEstadoCumplimiento());
        System.out.println("Mensaje: " + generarMensajeDesempeno());
    }
}
