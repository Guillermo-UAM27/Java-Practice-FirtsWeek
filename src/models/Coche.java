package models;

public class Coche {

    // 🔹 Atributos
    private String marca;
    private String modelo;
    private int ano;

    // 🔹 Constructor vacío
    public Coche() {
    }

    // 🔹 Constructor con parámetros
    public Coche(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    // 🔹 Getters y Setters
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    // 🔹 Método mostrarInfo()
    public void mostrarInfo() {
        System.out.println("Marca: " + marca + ", Modelo: " + modelo + ", Año: " + ano);
    }
}