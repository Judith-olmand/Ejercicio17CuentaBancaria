import java.util.Scanner;

public  class Ejercicio17CuentaBancaria {
    public static void main(String[] args) {
        Scanner escaner = new Scanner(System.in);
        CuentaBancaria cuenta1 = new CuentaBancaria("Zaira", "ES654651321", 150.8);
        System.out.println("La cuenta es: " + cuenta1.getNombre() + " " +  cuenta1.getCuenta() + " " +  cuenta1.getSaldo());
        System.out.println("Indica la cantidad a retirar");
        double cantidad = escaner.nextDouble();

        try {
            System.out.println(cuenta1.retirar(cantidad));
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        }
    }
}
