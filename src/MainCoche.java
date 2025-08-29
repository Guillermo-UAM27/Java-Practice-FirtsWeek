import models.Coche;

public class MainCoche {

        public static void main(String[] args) {

            // Crear coche usando constructor vacío
            Coche coche1 = new Coche();
            coche1.setMarca("Toyota");
            coche1.setModelo("Corolla");
            coche1.setAno(2021);
            // Crear coche usando constructor con parámetros
            Coche coche2 = new Coche("Tesla", "Model 3", 2023);
            coche1.mostrarInfo();
            coche2.mostrarInfo();
        }
    }


