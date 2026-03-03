package model;

import java.util.ArrayList;

public class Cliente {

    private String nombre;
    private String telefono;
    private ArrayList<Bicicleta> bicicletas;

    public Cliente(String nombre, String telefono) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.bicicletas = new ArrayList<>();
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public ArrayList<Bicicleta> getBicicletas() { return bicicletas; }

    public void agregarBicicleta(Bicicleta b) {
        bicicletas.add(b);
    }

    @Override
    public String toString() {
        return "Cliente: " + nombre +
                "\nTeléfono: " + telefono;
    }
}