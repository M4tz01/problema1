package EJERCICIO2;

public class Main {
    public static void main(String[] args) {

        Paciente paciente = new Paciente(
                "Carlos Pérez",
                "0102030405",
                "Premium",
                45,
                25.50,
                3,
                4
        );

        paciente.mostrarReporte();
    }
}