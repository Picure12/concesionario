package org.example;

public class Coche {
    private int id; // Nuevo campo
    private String marca;
    private int anio;
    private String color;

    // Constructor con ID (para cuando recuperas datos de la BD)
    public Coche(int id, String marca, int anio, String color) {
        this.id = id;
        this.marca = marca;
        this.anio = anio;
        this.color = color;
    }

    // Constructor sin ID (para cuando vas a insertar un coche nuevo,
    // ya que el ID lo asigna la base de datos automáticamente)
    public Coche(String marca, int anio, String color) {
        this.marca = marca;
        this.anio = anio;
        this.color = color;
    }

    public int getId() { return id; }
    public String getMarca() { return marca; }
    public int getAnio() { return anio; }
    public String getColor() { return color; }

    @Override
    public String toString() {
        return "[" + id + "] " + marca + " - " + anio + " - " + color;
    }
}