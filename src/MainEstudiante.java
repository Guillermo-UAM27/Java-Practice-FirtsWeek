public class MainEstudiante {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Ingrese el nombre del estudiante: ");
        String nombre = entrada.nextLine();

        System.out.print("Ingrese la matrícula: ");
        String matricula = entrada.nextLine();

        System.out.print("Ingrese el promedio: ");
        double promedio = entrada.nextDouble();

        Estudiante estudiante = new Estudiante(nombre, matricula, promedio);

        System.out.println("\n--- Datos del Estudiante ---");
        System.out.println(estudiante);

        if (estudiante.aprobo()) {
            System.out.println("✅ El estudiante ha aprobado.");
        } else {
            System.out.println("❌ El estudiante no ha aprobado.");
        }

        entrada.close();
    }

}
