import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Cuenta {
    private String codCuenta;
    private double saldo;
    private String nombreCuentaHabiente;
    private String fechaCreacion;
    private int cantDepositosRealizados;
    private int cantRetirosExitososRealizados;
    private static int cantCuentasCreadas = 0;

    public Cuenta(String nombreCuentaHabiente, double pSaldo) {
        cantCuentasCreadas++;
        this.codCuenta = "cta-" + cantCuentasCreadas;
        this.nombreCuentaHabiente = nombreCuentaHabiente;
        this.saldo = pSaldo;
        this.fechaCreacion = establecerFecha();
        this.cantDepositosRealizados = 0;
        this.cantRetirosExitososRealizados = 0;
    }

    public Cuenta(double pSaldo) {
        cantCuentasCreadas++;
        this.codCuenta = "cta-" + cantCuentasCreadas;
        this.saldo = pSaldo;
        this.nombreCuentaHabiente = "Pendiente";
        this.fechaCreacion = establecerFecha();
        this.cantDepositosRealizados = 0;
        this.cantRetirosExitososRealizados = 0;
    }

    private String establecerFecha() {
        Date fecha = new Date(System.currentTimeMillis());
        DateFormat formatoFecha = new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
        return formatoFecha.format(fecha);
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
        return monto > 0 && saldo >= monto;
    }

    public static int getCantCuentasCreadas() {
        return cantCuentasCreadas;
    }

    public String toString() {
        return "Cuenta N°: " + codCuenta +
               " | Habiente: " + nombreCuentaHabiente +
               " | Saldo: " + saldo +
               " | Fecha Creación: " + fechaCreacion +
               " | Depósitos: " + cantDepositosRealizados +
               " | Retiros exitosos: " + cantRetirosExitososRealizados;
    }
}
