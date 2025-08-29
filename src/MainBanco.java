

public class MainBanco {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el nombre del titular: ");
        String nombre = scanner.nextLine();

        Banco cuenta = new Banco(nombre);

        boolean activo = true;

        while (activo) {
            System.out.println("\n--- Menú ---");
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Ver saldo");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Monto a depositar: ");
                    double deposito = scanner.nextDouble();
                    cuenta.depositar(deposito);
                    System.out.println("Depósito exitoso. Saldo actual: $" + cuenta.getSaldo());
                    break;

                case 2:
                    System.out.print("Monto a retirar: ");
                    double retiro = scanner.nextDouble();
                    if (cuenta.retirar(retiro)) {
                        System.out.println("Retiro exitoso. Saldo actual: $" + cuenta.getSaldo());
                    } else {
                        System.out.println("Fondos insuficientes o monto inválido.");
                    }
                    break;

                case 3:
                    System.out.println("Saldo actual: $" + cuenta.getSaldo());
                    break;

                case 4:
                    activo = false;
                    System.out.println("Gracias por usar el sistema bancario.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }

        scanner.close();
    }
}
