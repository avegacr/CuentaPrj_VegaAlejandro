// Elaborado por: Alejandro Vega

import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class Cuenta {

    private String codCuenta;          
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;

    private static int cantCuentasCreadas = 0;

    private static final String PREFIJO_COD = "cta-";

    public Cuenta(String nombreCuentaHabiente, double pSaldo) {
        this.nombreCuentaHabiente = nombreCuentaHabiente;
        inicializarCuenta(pSaldo);
    }

    public Cuenta(double pSaldo) {
        inicializarCuenta(pSaldo);
    }

    public void setNombreCuentaHabiente(String pNombreCuentaHabiente) {
        this.nombreCuentaHabiente = pNombreCuentaHabiente;
    }

    public String getCodCuenta() {
        return codCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public double depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            cantDepositosRealizados++;
        }
        return saldo;
    }

    public double retirar(double monto) {
        if (validarRetiro(monto)) {
            saldo -= monto;
            cantRetirosExitososRealizados++;
        }
        return saldo;
    }

    private boolean validarRetiro(double monto) {
        return monto > 0 && monto <= saldo;
    }

    public static int getCantCuentasCreadas() {
        return cantCuentasCreadas;
    }

    public String toString() {
        return "Cuenta: " + codCuenta
                + " Nombre: " + nombreCuentaHabiente
                + " Saldo: " + saldo
                + " Fecha creación: " + fechaCreacion
                + " Depósitos: " + cantDepositosRealizados
                + " Retiros exitosos: " + cantRetirosExitososRealizados;
    }

    private void inicializarCuenta(double pSaldo) {
        this.saldo = pSaldo;

        cantCuentasCreadas++;
        this.codCuenta = PREFIJO_COD + cantCuentasCreadas;
        this.fechaCreacion = fechaActual();
    }

    private static String fechaActual() {
        Date ahora = new Date(System.currentTimeMillis());
        DateFormat formato = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        return formato.format(ahora);
    }
}
