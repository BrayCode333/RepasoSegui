package model;

public class Apartamento{
    private int numApt;
    private TipoApt tipoApt;
    private double valorArr;

public Apartamento(int numApt, TipoApt tipoApt, double valorArr){
    
    this.numApt = numApt;
    this.tipoApt = tipoApt;
    this.valorArr = valorArr;

    }

    public int getNumApt(){
        return numApt;
    }
    public TipoApt getTipoApt(){
        return tipoApt;
    }
    public double getValorArr(){
        return valorArr;
    }
    public void setNumApt(int newNumApt){
        numApt = newNumApt;
    }
    public void setTipoApt(String newTipoApt){
        tipoApt = newTipoApt;
    }
    public void setValorArr(double newValorArr){
        valorArr = newValorArr;
    }

    public String toString(){
        return "Numero de apartamento: " + numApt + 
               "\nTipo de apartamento: " + tipoApt +
               "\nValor del arriendo: " + valorArr;
    }
    
}