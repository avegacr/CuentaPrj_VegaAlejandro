// Elaborado por: Alejandro Vega

import java.util.Date;
import java.text.DateFormat;
import java.text.SimpleDateFormat;

public class Cuenta {
    private String codCuenta = "cta-";
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;
    private static int cantCuentasCreadas = 0;

    public Cuenta(String nombreCuentaHabiente, double pSaldo) {
        this.nombreCuentaHabiente = nombreCuentaHabiente;
        this.saldo = pSaldo;
        cantCuentasCreadas++;
        codCuenta = codCuenta + cantCuentasCreadas;
        fechaCreacion = establecerFechaCreacionCuenta();
    }

    public Cuenta(double pSaldo) {
        saldo = pSaldo;
        nombreCuentaHabiente = "Sin nombre";
        cantCuentasCreadas++;
        codCuenta = codCuenta + cantCuentasCreadas;
        fechaCreacion = establecerFechaCreacionCuenta();
    }

    private String establecerFechaCreacionCuenta() {
        Date fecha = new Date(System.currentTimeMillis());
        DateFormat formatoFecha = new SimpleDateFormat("dd/MM/yy HH:mm:ss");
        return formatoFecha.format(fecha);
    }

    public void setNombreCuentaHabiente(String pNombreCuentaHabiente) {
        nombreCuentaHabiente = pNombreCuentaHabiente;
    }

    public String getCodCuenta() {
        return codCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    public double depositar(double monto) {
        if (monto > 0) {
            saldo = saldo + monto;
            cantDepositosRealizados++;
        }
        return saldo;
    }

    public double retirar(double monto) {
        if (monto > 0 && validarRetiro(monto)) {
            saldo = saldo - monto;
            cantRetirosExitososRealizados++;
        }
        return saldo;
    }

    private boolean validarRetiro(double monto) {
        return monto <= saldo;
    }

    public static int getCantCuentasCreadas() {
        return cantCuentasCreadas;
    }

    public String toString() {
        return "Código cuenta: " + codCuenta
                + " | Nombre cuentahabiente: " + nombreCuentaHabiente
                + " | Saldo: " + saldo
                + " | Fecha creación: " + fechaCreacion
                + " | Depósitos realizados: " + cantDepositosRealizados
                + " | Retiros exitosos realizados: " + cantRetirosExitososRealizados;
    }
}
