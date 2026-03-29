import java.util.Scanner;

public class PrincipalCuenta {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);

        Cuenta[] cuentas = new Cuenta[100];
        int cantCuentasRegistradas = 0;
        int cuentaActual = -1;
        int opcion;

        do {
            System.out.println("\n Menu Principal:");
            System.out.println("1. Crear cuenta");
            System.out.println("2. Conocer la cantidad de cuentas creadas");
            System.out.println("3. Listar cuentas");
            System.out.println("4. Seleccionar cuenta actual");
            System.out.println("5. Asignar nombre del cuenta habiente");
            System.out.println("6. Depositar");
            System.out.println("7. Retirar");
            System.out.println("8. Consultar saldo");
            System.out.println("9. Consultar estado de la cuenta");
            System.out.println("10. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = lector.nextInt();
            lector.nextLine();

            switch (opcion) {
                case 1:
                    if (cantCuentasRegistradas < cuentas.length) {
                        int tipoConstructor;
                        double saldoInicial;
                        String nombre;

                        System.out.println("\n--- Crear cuenta ---");
                        System.out.println("1. Crear cuenta con nombre y saldo");
                        System.out.println("2. Crear cuenta solo con saldo");
                        System.out.print("Seleccione una opción: ");
                        tipoConstructor = lector.nextInt();
                        lector.nextLine();

                        if (tipoConstructor == 1) {
                            System.out.print("Digite el nombre del cuenta habiente: ");
                            nombre = lector.nextLine();
                            System.out.print("Digite el saldo inicial: ");
                            saldoInicial = lector.nextDouble();
                            lector.nextLine();

                            cuentas[cantCuentasRegistradas] = new Cuenta(nombre, saldoInicial);
                            System.out.println("Cuenta creada correctamente.");
                            cantCuentasRegistradas++;
                        } else if (tipoConstructor == 2) {
                            System.out.print("Digite el saldo inicial: ");
                            saldoInicial = lector.nextDouble();
                            lector.nextLine();

                            cuentas[cantCuentasRegistradas] = new Cuenta(saldoInicial);
                            System.out.println("Cuenta creada correctamente.");
                            cantCuentasRegistradas++;
                        } else {
                            System.out.println("Opción de constructor no válida.");
                        }
                    } else {
                        System.out.println("No es posible crear más cuentas. Arreglo lleno.");
                    }
                    break;

                case 2:
                    System.out.println("\nCantidad total de cuentas creadas: " + Cuenta.getCantCuentasCreadas());
                    break;

                case 3:
                    System.out.println("\n--- Listado de cuentas ---");
                    if (cantCuentasRegistradas == 0) {
                        System.out.println("No hay cuentas creadas.");
                    } else {
                        for (int i = 0; i < cantCuentasRegistradas; i++) {
                            System.out.println("Índice " + i + ": " + cuentas[i].toString());
                        }
                    }
                    break;

                case 4:
                    System.out.println("\n--- Seleccionar cuenta actual ---");
                    if (cantCuentasRegistradas == 0) {
                        System.out.println("No hay cuentas creadas para seleccionar.");
                    } else {
                        System.out.print("Digite el índice de la cuenta a seleccionar: ");
                        int indiceSeleccionado = lector.nextInt();
                        lector.nextLine();

                        if (indiceSeleccionado >= 0 && indiceSeleccionado < cantCuentasRegistradas) {
                            cuentaActual = indiceSeleccionado;
                            System.out.println("Cuenta actual seleccionada correctamente.");
                            System.out.println("Cuenta actual: " + cuentas[cuentaActual].getCodCuenta());
                        } else {
                            System.out.println("Índice inválido.");
                        }
                    }
                    break;

                case 5:
                    System.out.println("\n--- Asignar nombre del cuenta habiente ---");
                    if (cuentaActual == -1) {
                        System.out.println("Debe seleccionar primero una cuenta actual.");
                    } else {
                        System.out.print("Digite el nombre del cuenta habiente: ");
                        String nuevoNombre = lector.nextLine();
                        cuentas[cuentaActual].setNombreCuentaHabiente(nuevoNombre);
                        System.out.println("Nombre asignado correctamente.");
                    }
                    break;

                case 6:
                    System.out.println("\n--- Depositar en la cuenta actual ---");
                    if (cuentaActual == -1) {
                        System.out.println("Debe seleccionar primero una cuenta actual.");
                    } else {
                        System.out.print("Digite el monto a depositar: ");
                        double montoDeposito = lector.nextDouble();
                        lector.nextLine();

                    if (montoDeposito > 0) {
                        double nuevoSaldoDeposito = cuentas[cuentaActual].depositar(montoDeposito);
                        System.out.println("Depósito realizado correctamente.");
                        System.out.println("Saldo actualizado: " + nuevoSaldoDeposito);
                    } else {
                        System.out.println("Monto inválido. El depósito debe ser mayor que cero.");
                    }
                    }
                    break;

                case 7:
                    System.out.println("\n--- Retirar de la cuenta actual ---");
                    if (cuentaActual == -1) {
                        System.out.println("Debe seleccionar primero una cuenta actual.");
                    } else {
                        System.out.print("Digite el monto a retirar: ");
                        double montoRetiro = lector.nextDouble();
                        lector.nextLine();

                    if (montoRetiro > 0) {
                        double saldoAntes = cuentas[cuentaActual].getSaldo();
                        double saldoDespues = cuentas[cuentaActual].retirar(montoRetiro);
                    
                        if (saldoDespues < saldoAntes) {
                            System.out.println("Retiro realizado correctamente.");
                        } else {
                            System.out.println("No fue posible realizar el retiro. Fondos insuficientes.");
                        }
                    
                        System.out.println("Saldo actual: " + saldoDespues);
                    } else {
                        System.out.println("Monto inválido. El retiro debe ser mayor que cero.");
                    }
                    }
                    break;

                case 8:
                    System.out.println("\n--- Consultar saldo de la cuenta actual ---");
                    if (cuentaActual == -1) {
                        System.out.println("Debe seleccionar primero una cuenta actual.");
                    } else {
                        System.out.println("Saldo actual: " + cuentas[cuentaActual].getSaldo());
                    }
                    break;

                case 9:
                    System.out.println("\n--- Estado de la cuenta actual ---");
                    if (cuentaActual == -1) {
                        System.out.println("Debe seleccionar primero una cuenta actual.");
                    } else {
                        System.out.println(cuentas[cuentaActual].toString());
                    }
                    break;

                case 10:
                    System.out.println("\nSaliendo del programa...");
                    break;

                default:
                    System.out.println("\nOpción inválida. Intente nuevamente.");
            }

        } while (opcion != 10);

        lector.close();
    }
}
