package model;

public class Edificio{
    private String nombre;
    private int numApa;
    private String direccion;
    private Apartamento[] apartamentos;

    public  Edificio(String nombre, int numApa, String direccion){
        this.nombre = nombre;
        this.numApa = numApa;
        this.direccion = direccion;
        this.apartamentos = new Apartamento[numApa];
    }

    public String getNombre(){
        return nombre;
    }
    public int getNumApa(){
        return numApa;
    }
    public String getDireccion(){
        return direccion;
    }
    public Apartamento[] getApartamentos(){
        return apartamentos;
    }

    public void setNombre(String newNombre){
        nombre = newNombre;
    }
    public void setNumApa(int newNumApa){
        numApa = newNumApa;
    }
    public void setDireccion(String newDireccion){
        direccion = newDireccion;
    }

    public String toString(){
        return "Nombre: " + nombre +
               "\nNumeros de apartamentos: " + numApa +
               "\nDireccion del edificio: " + direccion;
    }
}