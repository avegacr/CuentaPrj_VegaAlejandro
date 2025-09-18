import java.util.ArrayList;
import java.util.Scanner;

public class PrincipalCuenta {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Cuenta> cuentas = new ArrayList<>();
        Cuenta cuentaActual = null;
        boolean salir = false;

        while (!salir) {
            System.out.println("\nMenú principal");
            System.out.println("1) Crear Cuenta");
            System.out.println("2) Conocer la cantidad de Cuentas Creadas");
            System.out.println("3) Listar Cuentas");
            System.out.println("4) Seleccionar Cuenta actual");
            System.out.println("5) Depositar");
            System.out.println("6) Retirar");
            System.out.println("7) Consultar Saldo");
            System.out.println("8) Consultar Estado (toString)");
            System.out.println("0) Salir");

            int opcion;
            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Entrada inválida.");
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.println("\nCreación de cuenta");
                    System.out.println("Seleccione cómo desea crear la cuenta:");
                    System.out.println("1) Crear cuenta indicando nombre y saldo inicial");
                    System.out.println("2) Crear cuenta indicando solo el saldo inicial");
                    int tipo;
                    try {
                        tipo = Integer.parseInt(sc.nextLine());
                    } catch (Exception e) {
                        System.out.println("Entrada inválida.");
                        break;
                    }

                    if (tipo == 1) {
                        System.out.print("Nombre del cuentaHabiente: ");
                        String nombre = sc.nextLine();
                        System.out.print("Saldo inicial: ");
                        double saldo = Double.parseDouble(sc.nextLine());
                        cuentaActual = new Cuenta(nombre, saldo);
                    } else if (tipo == 2) {
                        System.out.print("Saldo inicial: ");
                        double saldo = Double.parseDouble(sc.nextLine());
                        cuentaActual = new Cuenta(saldo);
                        // requisito: dejar el objeto en estado consistente
                        System.out.print("Ingrese el nombre del cuentaHabiente: ");
                        String nombre = sc.nextLine();
                        cuentaActual.setNombreCuentaHabiente(nombre);
                    } else {
                        System.out.println("Opción inválida. No se creó la cuenta.");
                        break;
                    }

                    cuentas.add(cuentaActual);
                    System.out.println("Cuenta creada exitosamente.");
                    break;

                case 2:
                    System.out.println("Cantidad de Cuentas Creadas: " + Cuenta.getCantCuentasCreadas());
                    break;

                case 3:
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas creadas.");
                    } else {
                        for (int i = 0; i < cuentas.size(); i++) {
                            System.out.println((i + 1) + ") " + cuentas.get(i).getCodCuenta());
                        }
                    }
                    break;

                case 4:
                    if (cuentas.isEmpty()) {
                        System.out.println("No hay cuentas creadas.");
                    } else {
                        System.out.print("Ingrese el número de la cuenta: ");
                        int idx = Integer.parseInt(sc.nextLine());
                        if (idx >= 1 && idx <= cuentas.size()) {
                            cuentaActual = cuentas.get(idx - 1);
                            System.out.println("Cuenta seleccionada: " + cuentaActual.getCodCuenta());
                        } else {
                            System.out.println("Número inválido.");
                        }
                    }
                    break;

                case 5:
                    if (cuentaActual != null) {
                        System.out.print("Monto a depositar: ");
                        double monto = Double.parseDouble(sc.nextLine());
                        System.out.println("Saldo posterior: " + cuentaActual.depositar(monto));
                    } else {
                        System.out.println("No hay cuenta seleccionada.");
                    }
                    break;

                case 6:
                    if (cuentaActual != null) {
                        System.out.print("Monto a retirar: ");
                        double monto = Double.parseDouble(sc.nextLine());
                        System.out.println("Saldo posterior: " + cuentaActual.retirar(monto));
                    } else {
                        System.out.println("No hay cuenta seleccionada.");
                    }
                    break;

                case 7:
                    if (cuentaActual != null) {
                        System.out.println("Saldo actual: " + cuentaActual.getSaldo());
                    } else {
                        System.out.println("No hay cuenta seleccionada.");
                    }
                    break;

                case 8:
                    if (cuentaActual != null) {
                        System.out.println(cuentaActual.toString());
                    } else {
                        System.out.println("No hay cuenta seleccionada.");
                    }
                    break;

                case 0:
                    salir = true;
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }
}
