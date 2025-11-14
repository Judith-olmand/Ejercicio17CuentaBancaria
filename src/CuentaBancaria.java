public class CuentaBancaria {
    private String nombre;
    private String cuenta;
    private double saldo;

    public CuentaBancaria(String nombre, String cuenta, double saldo) {
        this.nombre = nombre;
        this.cuenta = cuenta;
        this.saldo = saldo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCuenta() {
        return cuenta;
    }

    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double retirar(double cantidad) throws SaldoInsuficienteException {
        if (saldo >= cantidad) {
            this.saldo -= cantidad;
            return this.saldo;
        } else {
            throw new SaldoInsuficienteException("Error: Saldo insuficiente. Saldo actual: " + this.saldo + ", intento de retiro: " + cantidad);
        }
    }
}