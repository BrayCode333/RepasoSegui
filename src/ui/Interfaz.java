package ui;
import model*;

public class Interfaz{

    public static void main(String[] args){
        public Scanner b = new Scanner(System.in);
        boolean terminar = false;
        Inmobiliaria inmobiliaria = new Inmobiliaria("Inmobilis");

        do{
            System.out.println("1. Registrar edificio po weon");
            System.out.println("2. Registrar apartamento mi fai");
            System.out.println("3. Saber que apartamentos estan sin arrendar");
            System.out.println("4. Salite ps gran Puta");

            System.out.println("Que queres pues menor, seghj, Malaparid@");
            int opcion = b.nextInt();

            switch(opcion){
                case 1:
                    System.out.println("Papito, dame el nombre del edificio");
                    String nombreEdificio = b.nextLine();
                    System.out.println("Cuantos apartamentos va a tener el edificio pues");
                    int numApartamentos = b.nextInt();
                    System.out.println("La direccion del edificacion");
                    String direcSexo = b.nextLine();
                    boolean nose = Inmobiliaria.tomaTuEdificio(nombre, numApa, direccion);
                    if(nose = true){
                        System.out.println("Yatsa menor, Edificiosote a la lista");
                    }else{
                        System.out.println("Nah, no se hizzo nada pedazo d mk");
                    }
                   break;

                case 2:
                    System.out.println("Dame el nombre del edificio primero pls");
                    String nombre = b.nextLine();
                    System.out.println("Dame el numero del apartamento ps");
                    int numero_apartamento = b.nextInt();
                    System.out.println("Dame el tipo de apartamento");
                    String tipo_apartamento = b.nextLine();

                    TipoApt tipoApt;
                    if(tipo==1){
                        tipoApt = TipoApt.PENTHOUSE;
                    }
                    else if(tipo==2){
                        tipoApt = TipoApt.REGULAR;
                    }
                    else{
                        tipoApt = TipoApt.FIRST_FLOOR;
                    }

                    System.out.println("Dame de cuanto será el arriendo");
                    double valor_arriendo = b.nextDouble();

                    boolean xd = Inmobiliaria.tomaTuApartamentoSapa(numApt, tipoApt, valorArr, nombre);
                    if(xd = true){
                        System.out.println("Re bien faiber, ya esta ese apartacho");
                    }
                    else{
                        System.out.println("nopi, no se registro");
                    }
                    break;

                    case 3:
                        System.out.println("Dame el nombre del edificio porfiiii");
                        String nombre_edificio = b.nextLine();

                        int apartamentos_arrendar = Inmobiliaria.ApartamentosPaArriendo(nombre);
                        System.out.println("Apartamentos para arrendar quedan: " + apartamentos_arrendar);
                        break;

                    case 4:
                        terminar = true;
                        break;

                    default:
                        System.out.println("Vaya saliendo mejor");
            }
            
        }
    }
    while(!terminar)
    
}