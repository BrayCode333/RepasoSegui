package model;

public class Inmobiliaria{

private Edificio[] edificios;

public Inmobiliaria(){
    this.edificios = new Edificio[50];
}

public boolean tomaTuEdificio(String nombre, int numApa, String direccion){
    for(int i=0; i < edificios.length; i++){
        if(edificios[0] == null){
            edificios[i] = new Edificio(nombre, numApa, direccion);
            return true;
            if(nombre == edificios[i].getNombre){
                return false;
            }
        }
    }
}
public boolean tomaTuApartamentoSapa(int numApt, TipoApt tipoApt, double valorArr, String nombre){
    for(int i = 0; i < edificios.length; i++){
        if(edificios[i].getNombre == nombre){
            Apartamento[] apartamentos = edificios[i].getApartamentos();
            for(int k = 0; i < apartamentos.length; k++){
                if(apartamentos[k] == null){
                    apartamentos[k] = new Apartamento(numApt, tipoApt, valorArr){
                        return true;
                    }
                }
            }
        }
    }
    return false;
}

public int apartamentosPaArriendo(String nombre){
    int aptArrendar = 0;

    for(int i = 0; i < edificios.length; i++){
        if(edificios[i].getNombre == nombre){
            Apartamento[] apartamentos = edificios[i].getApartamentos();
            for(int p = 0; p < apartamentos.length; p++){
                if(apartamentos[p] == null){
                    aptArrendar++;
                }
            }
        }
    }
    return aptArrendar;
}
}