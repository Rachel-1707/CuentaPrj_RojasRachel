import java.util.ArrayList;
import java.util.Scanner;

public class PrincipalCuenta {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Cuenta> cuentas = new ArrayList<>();
        Cuenta cuentaActual = null;
        int opcion;

        do {
            System.out.println("\n=== Menú Principal ===");
            System.out.println("1) Crear Cuenta");
            System.out.println("2) Conocer la cantidad de Cuentas Creadas");
            System.out.println("3) Listar Cuentas");
            System.out.println("4) Seleccionar Cuenta actual");
            System.out.println("5) Depositar");
            System.out.println("6) Retirar");
            System.out.println("7) Consultar Saldo");
            System.out.println("8) Consultar Estado (toString)");
            System.out.println("0) Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Digite el saldo inicial: ");
                    double saldo = sc.nextDouble();
                    System.out.print("¿Desea ingresar el nombre del cuentaHabiente ahora? (s/n): ");
                    char respuesta = sc.next().charAt(0);

                    if (respuesta == 's' || respuesta == 'S') {
                        sc.nextLine(); // limpiar buffer
                        System.out.print("Digite el nombre: ");
                        String nombre = sc.nextLine();
                        cuentas.add(new Cuenta(nombre, saldo));
                    } else {
                        cuentas.add(new Cuenta(saldo));
                    }
                    System.out.println("Cuenta creada con éxito.");
                    break;

                case 2:
                    System.out.println("Cantidad de cuentas creadas: " + Cuenta.getCantCuentasCreadas());
                    break;

                case 3:
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas registradas.");
                    } else {
                        for (Cuenta c : cuentas) {
                            System.out.println(c.toString());
                        }
                    }
                    break;

                case 4:
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas para seleccionar.");
                    } else {
                        System.out.print("Digite el código de la cuenta (ej: cta-1): ");
                        sc.nextLine();
                        String codigo = sc.nextLine();
                        boolean encontrada = false;
                        for (Cuenta c : cuentas) {
                            if (c.getCodCuenta().equals(codigo)) {
                                cuentaActual = c;
                                System.out.println("Cuenta seleccionada: " + cuentaActual.toString());
                                encontrada = true;
                                break;
                            }
                        }
                        if (!encontrada) {
                            System.out.println("Cuenta no encontrada.");
                        }
                    }
                    break;

                case 5:
                    if (cuentaActual != null) {
                        System.out.print("Monto a depositar: ");
                        double monto = sc.nextDouble();
                        System.out.println("Nuevo saldo: " + cuentaActual.depositar(monto));
                    } else {
                        System.out.println("Debe seleccionar una cuenta primero.");
                    }
                    break;

                case 6:
                    if (cuentaActual != null) {
                        System.out.print("Monto a retirar: ");
                        double montoR = sc.nextDouble();
                        double saldoAnterior = cuentaActual.getSaldo();
                        double saldoNuevo = cuentaActual.retirar(montoR);
                        if (saldoAnterior == saldoNuevo) {
                            System.out.println("Fondos insuficientes. No se realizó el retiro.");
                        } else {
                            System.out.println("Retiro exitoso. Nuevo saldo: " + saldoNuevo);
                        }
                    } else {
                        System.out.println("Debe seleccionar una cuenta primero.");
                    }
                    break;

                case 7:
                    if (cuentaActual != null) {
                        System.out.println("Saldo actual: " + cuentaActual.getSaldo());
                    } else {
                        System.out.println("Debe seleccionar una cuenta primero.");
                    }
                    break;

                case 8:
                    if (cuentaActual != null) {
                        System.out.println(cuentaActual.toString());
                    } else {
                        System.out.println("Debe seleccionar una cuenta primero.");
                    }
                    break;

                case 0:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        sc.close();
    }
}
