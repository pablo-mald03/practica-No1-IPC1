/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package JCarreras;

import JuegoRPG.Centro_de_Juegos;
import java.util.Random;
import java.util.Scanner;
import static JuegoRPG.Centro_de_Juegos.*;
import JuegoRPG.Reportes;
import java.time.chrono.ThaiBuddhistEra;
/**
 *
 * @author pablo
 */
public class Carreritas {
    static Scanner entradaC;
    
    static Jugadores jugador[] = new Jugadores[2]; 
    private String longitud [];
    private final String nombre;
    private String tipo; 
    
    public Carreritas(int longi, String nom, String dif){
        this.longitud = new String [longi];
        this.nombre = nom;
        this.tipo = dif;
        for (int i = 0; i < this.longitud.length; i++) {
            longitud[i] = "-"; 
        }
    }
    
    //Metodo para obtener la longitud de la pista
    public int getLongitud(){
        return this.longitud.length;
    }
    //Metodo para obtener el nombre de la pista
    public String getNombre(){
        return this.nombre;
    }
    //Metodo para obtener la dificultad de la pista
    public String getTipo(){
        return this.tipo;
    }
    
    //Metodo que retorna el valor del arreglo en una posicion
    public String getValorPosicion(int posicion){
        return this.longitud[posicion]; 
    }
    
    
    //Metodo que muestra el menu del juegp de carreras
    public static void menuJuegos(){
        entradaC = new Scanner(System.in);
        Centro_de_Juegos.limpiarConsola();
        String decision; 
        boolean opcion = false; 
               do {
                   System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                   cuadrosDialogoMENUC(); 
                   System.out.println(AZUL +"\n\n                   Seleccione el modo que desea jugar:" +RESET);
                   System.out.print(AMARILLO +"\n                         1. Un jugador"+RESET);
                   System.out.print(AMARILLO+ "\n                         2. Dos jugadores"+RESET);
                   System.out.print(ROJO +"\n                         3. Volver al menu principal[S/Salir]"+RESET);
                   System.out.print(MORADO +"\nSeleccion: " +RESET);
                   decision = entradaC.nextLine();
                   if(decision.compareTo("1") == 0 || decision.compareTo("1.") == 0 || decision.toLowerCase().replace(" ", "").compareTo("unjugador") == 0|| decision.toLowerCase().replace(" ", "").compareTo("uno") == 0){
                       jugadores(1);
                       opcion = true;
                   }
                   else if(decision.compareTo("2") == 0 || decision.compareTo("2.") == 0 || decision.toLowerCase().replace(" ", "").compareTo("dosjugadores") == 0|| decision.toLowerCase().replace(" ", "").compareTo("dos") == 0){
                       jugadores(2);
                       opcion = true;
                   }
                   else if(decision.compareTo("3") == 0 || decision.compareTo("3.") == 0 || decision.toLowerCase().replace(" ", "").compareTo("s") == 0 || decision.toLowerCase().replace(" ", "").compareTo("salir") == 0){
                       Centro_de_Juegos.menuSeleccion();
                       opcion = true;
                   }
                   
               } while (opcion == false);
    }
    
    
    //Metodo que muestra los cuadros de dialogo
    public static void cuadrosDialogoMENUC(){
       Random randomR = new Random();
       int DiaMenu =randomR.nextInt((10-1)+1)+ 1; 
       
       switch (DiaMenu) {
                       case 1:
                           System.out.println(VERDE +"\n                   \"Bienvenido corredor\"\n" + RESET);
                           break;
                       case 2:
                           System.out.println(VERDE +"\n                   \"Estas Listo para una carrera?\"\n"+ RESET);
                           break;
                       case 3:
                           System.out.println(VERDE +"\n               \"Miedo?. Quien conoce esa palabra al acelerar\"\n"+ RESET);
                           break;
                       case 4:
                           System.out.println(VERDE +"\n                    \"Freno?. Eso no existe\"\n"+ RESET);
                           break;
                       case 5:
                           System.out.println(VERDE +"\n                 \"Vamos a quemar llantas corredor\"\n"+ RESET);
                           break;
                       case 6:
                           System.out.println(VERDE +"\n                 \"Bienvenido a la verdadera adrenalina\"\n"+ RESET);
                           break;
                       case 7:
                           System.out.println(VERDE +"\n                 \"Hola corredores. Arranquen sus motores\"\n"+ RESET);
                           break;
                       case 8:
                           System.out.println(VERDE +"\n                 \"El mejor corredor es el vencedor\"\n"+ RESET);
                           break;
                       case 9:
                           System.out.println(VERDE +"\n                 \"Bienvenido al juego con mas adrenalina\"\n"+ RESET);
                           break;
                       case 10:
                           System.out.println(VERDE +"\n                 \"Acelerar es lo unico que se conoce\"\n"+ RESET);
                           break;
            }
    }
    
    //Metodo que maneja los nombre de los jugadores 
    public static void jugadores(int condicion){
        String nombre;
        if(condicion ==1 ){
           boolean detener = true;
            do {                
                limpiarConsola();
                System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                System.out.print(CELESTE +"\n\nIngresa tu nombre corredor: "+RESET);
                nombre = entradaC.nextLine();
                if(nombre.toLowerCase().compareTo("") != 0){
                    jugador[0] = new Jugadores("CPU", 0, 0);
                    jugador[1] = new Jugadores(nombre, 0, 0); 
                    obtenerPistas(0);
                    break;
                }
            } while (detener== true);
        }
        else if( condicion == 2){
            boolean detener = true;
            int indice = 0;
            do {                
                limpiarConsola();
                System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                System.out.print(CELESTE +"\n\nJugador "+(indice+1) +" ingresa tu nombre corredor: "+RESET);
                nombre = entradaC.nextLine();
                if(nombre.toLowerCase().compareTo("") != 0){
                    jugador[indice] = new Jugadores(nombre, 0, 0);
                    indice++;
                    if(indice == 2){
                        obtenerPistas(1);
                        break;
                    }
                    
                }
            } while (detener== true);
        }
    }
    
    //Metodo que muestra el listado de pistas disponibles
    public static void obtenerPistas(int cantidad){
        String seleccion;
        boolean activacion = true;
        
        do {            
            limpiarConsola();
            System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
            System.out.println(AZUL +"\n\n                   Seleccione la pista que desea jugar: \n" +RESET);
            for(int i = 0; i < Centro_de_Juegos.pistas.length; i++){
                System.out.println(CELESTE + "                          "+(i+1) + ". \'" + Centro_de_Juegos.pistas[i].getNombre() + "\' [" +Centro_de_Juegos.pistas[i].getTipo() +"]" +RESET);
            }
            System.out.println(ROJO + "                          "+ "4. Regresar" +RESET);
            System.out.print(AMARILLO + "\nSeleccion:"+ RESET);
            seleccion = entradaC.nextLine();
            
            if(seleccion.toLowerCase().replace(" ", "").compareTo("1")== 0 || seleccion.toLowerCase().replace(" ", "").compareTo("1.")== 0 || seleccion.toLowerCase().replace(" ", "").compareTo("pueblo")== 0){
                limpiarConsola();
                int Tpista = 0;
                Random cosas = new Random(); 
                System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                System.out.println("\n\n                   Bienvenid@ a la carrera en \'EL PUEBLO\': \n");
                System.out.println(CELESTE +"                               " +pistas[Tpista].getLongitud() + " metros"+ RESET);
                
                System.out.println(ROJO+"\n                              Trampas: " +RESET + "\'*\'");
                System.out.println(VERDE+"                              Boosters: " +RESET + "\'>\'");
                seleccion = entradaC.nextLine();
                for (int i = 0; i < jugador.length; i++) {
                    if(jugador[i]!= null){
                        jugador[i].setPista(pistas[Tpista].getLongitud());
                    }
                }
                
                //Determina la cantidad de trampas y boosters que tendra la pista
                int cantART = ((pistas[Tpista].getLongitud()/10)-1);
                //Metodo de ciclos para establecer la cantidad de BOOSTERS Y TRAMPAS que tendra cada pista
                
                
                for (int i = 0; i < jugador.length-1; i++) {
                    if(jugador[i]!= null){
                        int iTramp = 0;
                
                        do {                    
                            int trampas =cosas.nextInt(((jugador[i].getLongitudP()-5)-1)+1)+ 1;
                            if((jugador[i].getInidiceTR(trampas).compareTo("-") == 0) ){
                                if( (jugador[i].getInidiceTR(trampas + 2).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(trampas -2).compareTo("*") != 0) && (jugador[i].getInidiceTR(trampas + 2).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(trampas -2).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(trampas + 1).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(trampas -1).compareTo("*") != 0) && (jugador[i].getInidiceTR(trampas + 1).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(trampas -1).compareTo(">") != 0) &&  (jugador[i].getInidiceTR(trampas + 3).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(trampas -3).compareTo("*") != 0) && (jugador[i].getInidiceTR(trampas + 3).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(trampas -3).compareTo(">") != 0) ){
                                        for (int j = 0; j < jugador.length; j++) {
                                            if(jugador[j]!= null){
                                                jugador[j].setInidiceTR(trampas, "*");
                                            }
                                        } 
                                    iTramp++;
                                }
                            }
                    
                        } while (iTramp < cantART);//Ciclo que determinara donde estaran las trampas 
                        
                        int ibost = 0;
                
                        do {                    
                            int boost =cosas.nextInt(((jugador[i].getLongitudP()-4)-1)+1)+ 1;
                            if((jugador[i].getInidiceTR(boost).compareTo("-") == 0) ){
                                if( (jugador[i].getInidiceTR(boost + 2).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(boost -2).compareTo("*") != 0) && (jugador[i].getInidiceTR(boost + 2).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(boost -2).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(boost + 1).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(boost -1).compareTo("*") != 0) && (jugador[i].getInidiceTR(boost + 1).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(boost -1).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(boost + 3).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(boost -3).compareTo("*") != 0) && (jugador[i].getInidiceTR(boost + 3).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(boost -3).compareTo(">") != 0)  ){
                                        for (int j = 0; j < jugador.length; j++) {
                                            if(jugador[j]!= null){
                                                jugador[j].setInidiceTR(boost, ">");
                                            }
                                        } 
                                    ibost++;
                                }
                            }
                    
                        } while (ibost < cantART);//Ciclo que determina donde estaran los boost 
                    }
                }
                
                
              
                //Se llama al metodo de menu de juego dependiendo la cantidad de jugadores 
                //Ciclo que permite volver a jugar la misma pista 
                String decidir; 
                boolean volverJugar = true;
                do {                    
                    int opcion = CarrerasGame(cantidad, Tpista);
                        //Ciclos que determinan el menu de acciones tras terminar una partida 
                       boolean validacion = true;
                        do {
                            limpiarConsola();
                            System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                            
                            if(opcion == 0){
                                System.out.println(AZUL +"\n\n                   HAS PERDIDO EN CONTRA DE LA CPU:" +RESET);
                            }
                            
                            System.out.println(AZUL +"\n\n                        Que desea hacer corredor?: \n" +RESET);
                            System.out.print(CELESTE +"\n                         1. Jugar de nuevo"+RESET);
                            System.out.print(AMARILLO+ "\n                         2. Elegir otro nivel"+RESET);
                            System.out.print(MORADO+ "\n                         3. Cambiar de modalidad"+RESET);
                            System.out.print(VERDE+ "\n                         4. Estadisticas de los jugadores"+RESET);
                            System.out.print( "\n                         5. Elegir otro Juego");
                            System.out.print(ROJO +"\n                         6. SALIR"+RESET);
                            System.out.print(AMARILLO +"\nAccion: " +RESET);
                            decidir = entradaC.nextLine(); 
                            
                            
                            if(decidir.replace(" ", "").compareTo("1") == 0 || decidir.replace(" ", "").compareTo("1.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("jugardenuevo") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("continuar") == 0){
                                break;
                            }
                            else if(decidir.replace(" ", "").compareTo("2") == 0 || decidir.replace(" ", "").compareTo("2.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("elegirotronivel") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("otronivel") == 0){
                                obtenerPistas(cantidad); 
                                volverJugar = false; 
                                break;
                            }
                            else if(decidir.replace(" ", "").compareTo("3") == 0 || decidir.replace(" ", "").compareTo("3.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("cambiarmodalidad") == 0){
                                for (int i = 0; i < jugador.length; i++) {
                                    if(jugador[i] != null){
                                        jugador[i] = null;
                                    }
                                }
                                menuJuegos(); 
                                volverJugar = false;
                                break;
                            }
                            else if(decidir.replace(" ", "").compareTo("4") == 0 || decidir.replace(" ", "").compareTo("4.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("estadisticas") == 0){
                                validacion = false; 
                                for (int y = 0; y < jugador.length; y++) {
                                    limpiarConsola();
                                    System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                                    if(jugador[y] != null){
                                        System.out.println(VERDE+"\n                                 Corredor " +jugador[y].getNombre() + ":"+RESET);   
                                        System.out.println(CELESTE+"\n                              Racha de victorias: " + jugador[y].getRacha() + RESET);   
                                        decidir = entradaC.nextLine(); 
                                    }
                                }
                                validacion = true;
                            }
                            else if(decidir.replace(" ", "").compareTo("5") == 0 || decidir.replace(" ", "").compareTo("5.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("elegirotrojuego") == 0){
                                for (int i = 0; i < jugador.length; i++) {
                                    if(jugador[i] != null){
                                        jugador[i] = null;
                                    }
                                }
                                menuSeleccion(); 
                                volverJugar = false;
                                break;
                            }
                            else if(decidir.replace(" ", "").compareTo("6") == 0 || decidir.replace(" ", "").compareTo("6.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("salir") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("s") == 0){
                                System.exit(0);
                            }
                            
                        } while (validacion == true);//Ciclo del menu
                        
                } while (volverJugar == true);//CICLO QUE DETERMINA LA OPCION CUANDO SE QUIERE VOLVER A JUGAR LA MISMA PISTA 
            }
            else if(seleccion.toLowerCase().replace(" ", "").compareTo("2")== 0 || seleccion.toLowerCase().replace(" ", "").compareTo("2.")== 0 || seleccion.toLowerCase().replace(" ", "").compareTo("ciudad")== 0){
                limpiarConsola();
                int Tpista = 1;
                Random cosas = new Random(); 
                System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                System.out.println("\n\n                   Bienvenid@ a la carrera en \'LA CIUDAD\': \n");
                System.out.println(CELESTE +"                               " +pistas[Tpista].getLongitud() + " metros"+ RESET);
                System.out.println(ROJO+"\n                              Trampas: " +RESET + "\'*\'");
                System.out.println(VERDE+"                              Boosters: " +RESET + "\'>\'");
                seleccion = entradaC.nextLine();
                for (int i = 0; i < jugador.length; i++) {
                    if(jugador[i]!= null){
                        jugador[i].setPista(pistas[Tpista].getLongitud());
                    }
                }
                
                
                //Determina la cantidad de trampas y boosters que tendra la pista
                int cantART = ((pistas[Tpista].getLongitud()/10)-1);
                //Metodo de ciclos para establecer la cantidad de BOOSTERS Y TRAMPAS que tendra cada pista
                
                
                for (int i = 0; i < jugador.length-1; i++) {
                    if(jugador[i]!= null){
                        int iTramp = 0;
                
                        do {                    
                            int trampas =cosas.nextInt(((jugador[i].getLongitudP()-5)-1)+1)+ 1;
                            if((jugador[i].getInidiceTR(trampas).compareTo("-") == 0) ){
                                if( (jugador[i].getInidiceTR(trampas + 2).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(trampas -2).compareTo("*") != 0) && (jugador[i].getInidiceTR(trampas + 2).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(trampas -2).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(trampas + 1).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(trampas -1).compareTo("*") != 0) && (jugador[i].getInidiceTR(trampas + 1).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(trampas -1).compareTo(">") != 0) &&  (jugador[i].getInidiceTR(trampas + 3).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(trampas -3).compareTo("*") != 0) && (jugador[i].getInidiceTR(trampas + 3).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(trampas -3).compareTo(">") != 0) ){
                                        for (int j = 0; j < jugador.length; j++) {
                                            if(jugador[j]!= null){
                                                jugador[j].setInidiceTR(trampas, "*");
                                            }
                                        } 
                                    iTramp++;
                                }
                            }
                    
                        } while (iTramp < cantART);//Ciclo que determinara donde estaran las trampas 
                        
                        int ibost = 0;
                
                        do {                    
                            int boost =cosas.nextInt(((jugador[i].getLongitudP()-4)-1)+1)+ 1;
                            if((jugador[i].getInidiceTR(boost).compareTo("-") == 0) ){
                                if( (jugador[i].getInidiceTR(boost + 2).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(boost -2).compareTo("*") != 0) && (jugador[i].getInidiceTR(boost + 2).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(boost -2).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(boost + 1).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(boost -1).compareTo("*") != 0) && (jugador[i].getInidiceTR(boost + 1).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(boost -1).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(boost + 3).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(boost -3).compareTo("*") != 0) && (jugador[i].getInidiceTR(boost + 3).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(boost -3).compareTo(">") != 0)  ){
                                        for (int j = 0; j < jugador.length; j++) {
                                            if(jugador[j]!= null){
                                                jugador[j].setInidiceTR(boost, ">");
                                            }
                                        } 
                                    ibost++;
                                }
                            }
                    
                        } while (ibost < cantART);//Ciclo que determina donde estaran los boost 
                    }
                }
                
                
                
                
                //Se llama al metodo de menu de juego dependiendo la cantidad de jugadores 
                //Ciclo que permite volver a jugar la misma pista 
                String decidir; 
                boolean volverJugar = true;
                do {                    
                    int opcion = CarrerasGame(cantidad, Tpista);
                        //Ciclos que determinan el menu de acciones tras terminar una partida 
                       boolean validacion = true;
                        do {
                            limpiarConsola();
                            System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                            
                            if(opcion == 0){
                                System.out.println(AZUL +"\n\n                   HAS PERDIDO EN CONTRA DE LA CPU:" +RESET);
                            }
                            
                            System.out.println(AZUL +"\n\n                        Que desea hacer corredor?: \n" +RESET);
                            System.out.print(CELESTE +"\n                         1. Jugar de nuevo"+RESET);
                            System.out.print(AMARILLO+ "\n                         2. Elegir otro nivel"+RESET);
                            System.out.print(MORADO+ "\n                         3. Cambiar de modalidad"+RESET);
                            System.out.print(VERDE+ "\n                         4. Estadisticas de los jugadores"+RESET);
                            System.out.print( "\n                         5. Elegir otro Juego");
                            System.out.print(ROJO +"\n                         6. SALIR"+RESET);
                            System.out.print(AMARILLO +"\nAccion: " +RESET);
                            decidir = entradaC.nextLine(); 
                            
                            
                            if(decidir.replace(" ", "").compareTo("1") == 0 || decidir.replace(" ", "").compareTo("1.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("jugardenuevo") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("continuar") == 0){
                                break;
                            }
                            else if(decidir.replace(" ", "").compareTo("2") == 0 || decidir.replace(" ", "").compareTo("2.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("elegirotronivel") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("otronivel") == 0){
                                obtenerPistas(cantidad); 
                                volverJugar = false; 
                                break;
                            }
                            else if(decidir.replace(" ", "").compareTo("3") == 0 || decidir.replace(" ", "").compareTo("3.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("cambiarmodalidad") == 0){
                                for (int i = 0; i < jugador.length; i++) {
                                    if(jugador[i] != null){
                                        jugador[i] = null;
                                    }
                                }
                                menuJuegos(); 
                                volverJugar = false;
                                break;
                            }
                            else if(decidir.replace(" ", "").compareTo("4") == 0 || decidir.replace(" ", "").compareTo("4.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("estadisticas") == 0){
                                validacion = false; 
                                for (int y = 0; y < jugador.length; y++) {
                                    limpiarConsola();
                                    System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                                    if(jugador[y] != null){
                                        System.out.println(VERDE+"\n                                 Corredor " +jugador[y].getNombre() + ":"+RESET);   
                                        System.out.println(CELESTE+"\n                              Racha de victorias: " + jugador[y].getRacha() + RESET);   
                                        decidir = entradaC.nextLine();    
                                    }
                                }
                                validacion = true;
                            }
                            else if(decidir.replace(" ", "").compareTo("5") == 0 || decidir.replace(" ", "").compareTo("5.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("elegirotrojuego") == 0){
                                for (int i = 0; i < jugador.length; i++) {
                                    if(jugador[i] != null){
                                        jugador[i] = null;
                                    }
                                }
                                menuSeleccion(); 
                                volverJugar = false;
                                break;
                            }
                            else if(decidir.replace(" ", "").compareTo("6") == 0 || decidir.replace(" ", "").compareTo("6.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("salir") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("s") == 0){
                                System.exit(0);
                            }
                            
                        } while (validacion == true);//Ciclo del menu
                        
                } while (volverJugar == true);
            }
            else if(seleccion.toLowerCase().replace(" ", "").compareTo("3")== 0 || seleccion.toLowerCase().replace(" ", "").compareTo("3.")== 0 || seleccion.toLowerCase().replace(" ", "").compareTo("circuito")== 0){
                limpiarConsola();
                int Tpista = 2;
                Random cosas = new Random(); 
                System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                System.out.println("\n\n                   Bienvenid@ a la carrera en \'EL CIRCUITO\': \n");
                System.out.println(CELESTE +"                               " +pistas[Tpista].getLongitud() + " metros"+ RESET);
                System.out.println(ROJO+"\n                              Trampas: " +RESET + "\'*\'");
                System.out.println(VERDE+"                              Boosters: " +RESET + "\'>\'");
                seleccion = entradaC.nextLine();
                for (int i = 0; i < jugador.length; i++) {
                    if(jugador[i]!= null){
                        jugador[i].setPista(pistas[Tpista].getLongitud());
                    }
                }
                
                
                //Determina la cantidad de trampas y boosters que tendra la pista
                int cantART = ((pistas[Tpista].getLongitud()/10)-1);
                //Metodo de ciclos para establecer la cantidad de BOOSTERS Y TRAMPAS que tendra cada pista
                
                
                for (int i = 0; i < jugador.length-1; i++) {
                    if(jugador[i]!= null){
                        int iTramp = 0;
                
                        do {                    
                            int trampas =cosas.nextInt(((jugador[i].getLongitudP()-5)-1)+1)+ 1;
                            if((jugador[i].getInidiceTR(trampas).compareTo("-") == 0) ){
                                if( (jugador[i].getInidiceTR(trampas + 2).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(trampas -2).compareTo("*") != 0) && (jugador[i].getInidiceTR(trampas + 2).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(trampas -2).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(trampas + 1).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(trampas -1).compareTo("*") != 0) && (jugador[i].getInidiceTR(trampas + 1).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(trampas -1).compareTo(">") != 0) &&  (jugador[i].getInidiceTR(trampas + 3).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(trampas -3).compareTo("*") != 0) && (jugador[i].getInidiceTR(trampas + 3).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(trampas -3).compareTo(">") != 0) ){
                                        for (int j = 0; j < jugador.length; j++) {
                                            if(jugador[j]!= null){
                                                jugador[j].setInidiceTR(trampas, "*");
                                            }
                                        } 
                                    iTramp++;
                                }
                            }
                    
                        } while (iTramp < cantART);//Ciclo que determinara donde estaran las trampas 
                        
                        int ibost = 0;
                
                        do {                    
                            int boost =cosas.nextInt(((jugador[i].getLongitudP()-4)-1)+1)+ 1;
                            if((jugador[i].getInidiceTR(boost).compareTo("-") == 0) ){
                                if( (jugador[i].getInidiceTR(boost + 2).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(boost -2).compareTo("*") != 0) && (jugador[i].getInidiceTR(boost + 2).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(boost -2).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(boost + 1).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(boost -1).compareTo("*") != 0) && (jugador[i].getInidiceTR(boost + 1).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(boost -1).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(boost + 3).compareTo("*") != 0)  &&  (jugador[i].getInidiceTR(boost -3).compareTo("*") != 0) && (jugador[i].getInidiceTR(boost + 3).compareTo(">") != 0)  &&  (jugador[i].getInidiceTR(boost -3).compareTo(">") != 0)  ){
                                        for (int j = 0; j < jugador.length; j++) {
                                            if(jugador[j]!= null){
                                                jugador[j].setInidiceTR(boost, ">");
                                            }
                                        } 
                                    ibost++;
                                }
                            }
                    
                        } while (ibost < cantART);//Ciclo que determina donde estaran los boost 
                    }
                }
                
                
                
                
                //Se llama al metodo de menu de juego dependiendo la cantidad de jugadores
                
                //Ciclo que permite volver a jugar la misma pista 
                String decidir; 
                boolean volverJugar = true;
                do {                    
                    int opcion = CarrerasGame(cantidad, Tpista);
                    
                        boolean validacion = true;
                        do {
                            limpiarConsola();
                            System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                            
                            if(opcion == 0){
                                System.out.println(AZUL +"\n\n                   HAS PERDIDO EN CONTRA DE LA CPU:" +RESET);
                            }
                            
                            System.out.println(AZUL +"\n\n                        Que desea hacer corredor?: \n" +RESET);
                            System.out.print(CELESTE +"\n                         1. Jugar de nuevo"+RESET);
                            System.out.print(AMARILLO+ "\n                         2. Elegir otro nivel"+RESET);
                            System.out.print(MORADO+ "\n                         3. Cambiar de modalidad"+RESET);
                            System.out.print(VERDE+ "\n                         4. Estadisticas de los jugadores"+RESET);
                            System.out.print( "\n                         5. Elegir otro Juego");
                            System.out.print(ROJO +"\n                         6. SALIR"+RESET);
                            System.out.print(AMARILLO +"\nAccion: " +RESET);
                            decidir = entradaC.nextLine(); 
                            
                            
                            if(decidir.replace(" ", "").compareTo("1") == 0 || decidir.replace(" ", "").compareTo("1.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("jugardenuevo") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("continuar") == 0){
                                break;
                            }
                            else if(decidir.replace(" ", "").compareTo("2") == 0 || decidir.replace(" ", "").compareTo("2.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("elegirotronivel") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("otronivel") == 0){
                                obtenerPistas(cantidad); 
                                volverJugar = false; 
                                break;
                            }
                            else if(decidir.replace(" ", "").compareTo("3") == 0 || decidir.replace(" ", "").compareTo("3.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("cambiarmodalidad") == 0){
                                for (int i = 0; i < jugador.length; i++) {
                                    if(jugador[i] != null){
                                        jugador[i] = null;
                                    }
                                }
                                menuJuegos(); 
                                volverJugar = false;
                                break;
                            }
                            else if(decidir.replace(" ", "").compareTo("4") == 0 || decidir.replace(" ", "").compareTo("4.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("estadisticas") == 0){
                                validacion = false; 
                                for (int y = 0; y < jugador.length; y++) {
                                    limpiarConsola();
                                    System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                                    if(jugador[y] != null){
                                        System.out.println(VERDE+"\n                                 Corredor " +jugador[y].getNombre() + ":"+RESET);   
                                        System.out.println(CELESTE+"\n                              Racha de victorias: " + jugador[y].getRacha() + RESET);   
                                        decidir = entradaC.nextLine();    
                                    }
                                }
                                validacion = true;
                            }
                            else if(decidir.replace(" ", "").compareTo("5") == 0 || decidir.replace(" ", "").compareTo("5.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("elegirotrojuego") == 0){
                                for (int i = 0; i < jugador.length; i++) {
                                    if(jugador[i] != null){
                                        jugador[i] = null;
                                    }
                                }
                                menuSeleccion(); 
                                volverJugar = false;
                                break;
                            }
                            else if(decidir.replace(" ", "").compareTo("6") == 0 || decidir.replace(" ", "").compareTo("6.") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("salir") == 0 || decidir.toLowerCase().replace(" ", "").compareTo("s") == 0){
                                System.exit(0);
                            }
                            
                        } while (validacion == true);//Ciclo del menu
                        
                } while (volverJugar == true);//Ciclo que sirve para volver a jugar la misma pista 
                
            }
            else if(seleccion.toLowerCase().replace(" ", "").compareTo("4")== 0 || seleccion.toLowerCase().replace(" ", "").compareTo("4.")== 0 || seleccion.toLowerCase().replace(" ", "").compareTo("salir")== 0 || seleccion.toLowerCase().replace(" ", "").compareTo("s")== 0){
                for (int i = 0; i < jugador.length; i++) {
                    if(jugador[i] != null){
                        jugador[i] = null;
                    }
                }
                menuJuegos();
                break;
            }
            else {
                System.out.println("\'Opcion no valida\'");
                seleccion = entradaC.nextLine(); 
            }
            
        } while (activacion== true);
    }

    //METODO QUE PERMITE JUGAR A LAS CARRERITAS Y LLEVA EL JUEGO 
    public static int CarrerasGame(int cantJugadores, int JUpista){
        String decisiones;
        int fin= 0;
         //Variables para tirar los dados de cada jugador 
         Random dados = new Random(); 
         
         int MetrosAvanzados[] = new int[2];
        
        //Variable que permite mostrar los datos de los jugadores
        int mostrarD = 1; 
        
        //Muestra los datos solo la unica vez cuando inicia la aplicacion 
                limpiarConsola();
                System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                for (int k = 0; k < jugador.length; k++) {
                    if(jugador[k]!= null){
                        System.out.print(jugador[k].getDatos(0));
                    }
                }
                decisiones = entradaC.nextLine();        
        //Fin del caso especial al entrar al ciclo   
        
        //Ciclo que interactuara durante todo el juego 
        boolean activacion = true; 
        do {
            //Muestra las estadisticas de la partida para que se pueda visualizar la posicion de los carros 
            if(mostrarD ==  0){
                limpiarConsola();
                System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                
                for (int k = 0; k < jugador.length; k++) {
                    if(jugador[k]!= null){
                        System.out.println(jugador[k].getDatos(1));
                    }
                }
                mostrarD =1;
                decisiones = entradaC.nextLine();
            }
            
            if(cantJugadores == 0){
                //EVALUA LAS ACCIONES DE LA CPU CUANDO ESTA EN MODO 1 JUGADOR 
                String pausasGM; 
                for(int k = 0; k < jugador.length; k++){
                    if(jugador[k]!= null){
                        int dado1 = 0;
                        int dado2 = 0; 
                        System.out.println(CELESTE + "\n-----------------------------------------------------------------------------" +RESET);
                        int totalAv = 0; 
                        System.out.println(VERDE+"\n                           Es el turno de " +jugador[k].getNombre() + ":"+RESET);   
                        if(k == 0){
                            decisiones = entradaC.nextLine(); 
                            System.out.println(AMARILLO+"\n                           \"La CPU HA TIRADO\"" +RESET);
                        }
                        if(k == 1){
                            System.out.println(AMARILLO+"                                 1. Tirar" +RESET);   
                            System.out.print(MORADO +"Accion: "+RESET);
                        }
                        decisiones = entradaC.nextLine(); 
                        dado1 = dados.nextInt((6-1)+1)+ 1; //simula el tiro de dos dados 
                        dado2 = dados.nextInt((6-1)+1)+ 1;
                        totalAv = dado1 +dado2;//suma el total de un dado y del otro
                        MetrosAvanzados[k] = totalAv; //guarda la cantidad de metros avanzados en un arreglo de dados
                    
                        System.out.println(CELESTE+"\n                               Dado[1]: " + dado1 +RESET);
                        System.out.println(CELESTE+"                               Dado[2]: " + dado2 +RESET);
                        System.out.println(VERDE+"\n                               Total: " + MetrosAvanzados[k] +RESET);
                        pausasGM = entradaC.nextLine(); 
                    }
                    
                }
                limpiarConsola();
   
                //PENDIENTE COMPONER LO DE LAS TRAMPAS (Y SE ACABA TODO) 
                for (int i = 0; i < jugador.length; i++) {
                   if(jugador[i]!= null){
                       int cantidadT = 0;
                       int cantidadB = 0;
                       
                       //Arreglo que almacena el numero de posiciones en las que esl usaruio se encuentra con obstaculos o boosters
                       //conteo de trampas
                       int conteoTR []= new int [MetrosAvanzados.length]; 
                       int iteradorTR = 0;
                       
                       //Conteo de boosters
                       int conteoBO []= new int [MetrosAvanzados.length]; 
                       int iteradorBO = 0;
                       
                       boolean comprobacion = true;
                    do {
                        if(jugador[i].getInidiceTR((jugador[i].getPosicionAnterior()+1)+(MetrosAvanzados[i])).compareTo("*") == 0){
                            
                            //regisra la posicion en la que hay trampa
                            conteoTR[iteradorTR] = (jugador[i].getPosicionAnterior()+1)+(MetrosAvanzados[i]) + 1;
                            int restarm = MetrosAvanzados[i]/2;
                            MetrosAvanzados[i]-=restarm;
                            
                            //Aumenta el iterador de trampas para poder registrarlas
                            iteradorTR++;
                            //Detecta cuando se choca con una trampa
                            cantidadT++; 
                            
                        }
                        else if(jugador[i].getInidiceTR((jugador[i].getPosicionAnterior())+(MetrosAvanzados[i])).compareTo(">") == 0){
                            
                            conteoBO[iteradorBO] = (jugador[i].getPosicionAnterior())+(MetrosAvanzados[i]) + 1;
                            int boostm = MetrosAvanzados[i]/2;
                            MetrosAvanzados[i]+=boostm;
                            
                            //Aumenta el iterador de  boosters para poder registrarlas
                            iteradorBO++;
                            //Detecta cuando se choca con un booster 
                            cantidadB++; 
                        }
                        else{
                            break;
                        }
                   } while (comprobacion == true);
                    jugador[i].setCasillas(MetrosAvanzados[i]);
                    jugador[i].setAvanzarArreglo(MetrosAvanzados[i]);
                    
                    System.out.println(CELESTE + "\n-----------------------------------------------------------------------------" +RESET);
                    //APARTADO DONDE SE IMPRIMEN LAS POSICIONES EN LOS ARREGLOS REGISTRADOS DE BOOSTERS O TRAMPAS
                    System.out.println(VERDE + "\n\n"+ "Jugador: "+jugador[i].getNombre() +RESET); 
                    System.out.println(CELESTE+"                       Se ha encontrado con: "+ ROJO+cantidadT + " trampas"+RESET);
                    
                    if(cantidadT>0){
                        String posTR = "";
                        for (int k = 0; k < iteradorTR; k++) {
                            
                            for (int p = 0; p < conteoTR[k]; p++) {
                                posTR+="-";
                            }
                            System.out.println(ROJO + "\nTrampa en: " + conteoTR[k] + " metros" +RESET);
                            System.out.println(ROJO +"#" +RESET +posTR +">");
                        }
                    }
                    
                    System.out.println(CELESTE+"                       Se ha encontrado con: " +VERDE+cantidadB +" boosters"+RESET);
                    
                    if(cantidadB>0){
                        String posTB = "";
                        for (int k = 0; k < iteradorBO; k++) {
                            
                            for (int p = 0; p < conteoBO[k]; p++) {
                                posTB+="-";
                            }
                            System.out.println(VERDE + "\nBoost en: " + conteoBO[k] + " metros" + RESET);
                            System.out.println(ROJO +"#" +RESET +posTB +">");
                        }
                    }
                    
                    
                    System.out.println(VERDE + "\n\n"+jugador[i].getNombre()+" ha avanzado: "+ RESET+AMARILLO+ MetrosAvanzados[i] + " metros" + RESET);
                    String AvGamepos = "";
                    for(int j = 0; j <MetrosAvanzados[i]; j++){
                        AvGamepos +="-";
                    }
                    System.out.println(ROJO +"#" +RESET +AvGamepos +">");
                   }
                   pausasGM = entradaC.nextLine();
                     
                }//Fin del ciclo que ejecuta los turnos
               
               //Condicion para determinar quien fue el ganador
                if(jugador[0].getCasillas() == jugador[1].getCasillas() && jugador[0].getCasillas() >= pistas[JUpista].getLongitud() && jugador[1].getCasillas() >= pistas[JUpista].getLongitud()){
                    for (int t = 0; t < jugador.length; t++) {
                        if(jugador[t]!= null){
                            System.out.println(jugador[t].getDatos(1));
                        }
                    }   
                    decisiones = entradaC.nextLine();
                    
                    if(jugador[0].getPunteoGan() > jugador[1].getPunteoGan()){
                        limpiarConsola();
                        System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                        jugador[0].setRacha();
                        System.out.println("\n                           \'Has Perdido corredor!\' ");
                        System.out.println(VERDE+"\n\n                             Te ha ganado la " +jugador[0].getNombre() +RESET);
                        System.out.println(CELESTE+"\n                         Con una ventaja de: " +(jugador[0].getPunteoGan()-jugador[1].getPunteoGan())+" metros" +RESET);
                        System.out.println( "\n                          "+CELESTE+jugador[0].getNombre()+ RESET+AMARILLO +": Suerte a la proxima! " + RESET);
                        //Reinician la partida
                        reporte.setCarreraCPU();
                        jugador[0].setReinicioPista();
                        jugador[1].setReinicioPista();
                        //Instancia que registra las veces que gano un humano 
                        reporte.setCarrerasjugador();
                        decisiones = entradaC.nextLine(); 
                        fin= 0; 
                        activacion= false; 
                        break;
                    }
                    else if(jugador[1].getPunteoGan() > jugador[0].getPunteoGan()){
                        limpiarConsola();
                        System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                        jugador[1].setRacha();
                        System.out.println("\n                           \'Has ganado la carrera\' ");
                        System.out.println(VERDE+"\n\n                          Felicidades Corredor " +jugador[1].getNombre() +RESET);
                        System.out.println(CELESTE+"\n                         Con una ventaja de: " +(jugador[1].getPunteoGan()-jugador[0].getPunteoGan())+" metros" +RESET);
                        //Reinician la partida
                        jugador[0].setReinicioPista();
                        jugador[1].setReinicioPista();
                        //Instancia que registra las veces que gano un humano 
                        reporte.setCarrerasjugador();
                        decisiones = entradaC.nextLine(); 
                        fin= 1; 
                        activacion= false; 
                        break;
                    }
                    else if(jugador[1].getPunteoGan() == jugador[0].getPunteoGan()){
                        limpiarConsola();
                        System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                        System.out.println("\n                              \'HA SIDO EMPATE\' ");
                        System.out.println(VERDE+"\n\n                Los dos corredores llegaron al mismo tiempo " +RESET);
                        decisiones = entradaC.nextLine(); 
                        //Reinician la partida
                        jugador[0].setReinicioPista();
                        jugador[1].setReinicioPista();
                        fin= 1; 
                        activacion= false; 
                        break;
                    }
                    
                    
                }
                else if(jugador[0].getCasillas() >= pistas[JUpista].getLongitud()){
                    for (int t = 0; t < jugador.length; t++) {
                        if(jugador[t]!= null){
                            System.out.println(jugador[t].getDatos(1));
                        }
                    }   
                    decisiones = entradaC.nextLine();
                    if(jugador[0].getCasillas() > jugador[1].getCasillas()){
                        limpiarConsola();
                        System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                        jugador[0].setRacha();
                        System.out.println("\n                           \'Has Perdido corredor!\' ");
                        System.out.println(VERDE+"\n\n                             Te ha ganado la " +jugador[0].getNombre() +RESET);
                        System.out.println("\n                          "+CELESTE+jugador[0].getNombre()+ RESET+AMARILLO +": Suerte a la proxima!"+RESET);
                        //Reinician la partida 
                        jugador[0].setReinicioPista();
                        jugador[1].setReinicioPista();
                        reporte.setCarreraCPU();
                        //Instancia que registra las veces que gano un humano 
                        reporte.setCarrerasjugador();
                        decisiones = entradaC.nextLine(); 
                        fin= 0; 
                        activacion= false; 
                        break;
                        
                    }
                    
                }
                else if(jugador[1].getCasillas() >= pistas[JUpista].getLongitud()){
                    for (int t = 0; t < jugador.length; t++) {
                        if(jugador[t]!= null){
                            System.out.println(jugador[t].getDatos(1));
                        }
                    }   
                    decisiones = entradaC.nextLine();
                    if(jugador[1].getCasillas() > jugador[0].getCasillas()){
                        limpiarConsola();
                        System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                        jugador[1].setRacha();
                        System.out.println("\n                           \'Has ganado la carrera\' ");
                        System.out.println(VERDE+"\n\n                          Felicidades Corredor " +jugador[1].getNombre() +RESET);
                        decisiones = entradaC.nextLine(); 
                        //Reinician la partida
                        jugador[0].setReinicioPista();
                        jugador[1].setReinicioPista();
                        //Instancia que registra las veces que gano un humano 
                        reporte.setCarrerasjugador();
                        fin= 1; 
                        activacion= false; 
                        break;
                        
                    } 
                }
                //Fin del condicional para determinar quien gana la partida (modo 2 jugadores) 
                mostrarD =0;
                decisiones = entradaC.nextLine(); 
                
            }
            else if(cantJugadores == 1){
                //Condiciones y ciclos para determinar el movimiento de los jugadores en cada turno
                String pausasGM; 
                for(int k = 0; k < jugador.length; k++){
                    if(jugador[k]!= null){
                        int dado1 = 0;
                        int dado2 = 0; 
                        System.out.println(CELESTE + "\n-----------------------------------------------------------------------------" +RESET);
                        int totalAv = 0; 
                        System.out.println(VERDE+"\n                           Es el turno de " +jugador[k].getNombre() + ":"+RESET);   
                        System.out.println(AMARILLO+"                                 1. Tirar" +RESET);   
                        System.out.print(MORADO +"Accion: "+RESET);
                        decisiones = entradaC.nextLine(); 
                        dado1 = dados.nextInt((6-1)+1)+ 1; //simula el tiro de dos dados 
                        dado2 = dados.nextInt((6-1)+1)+ 1;
                        totalAv = dado1 +dado2;//suma el total de un dado y del otro
                        MetrosAvanzados[k] = totalAv; //guarda la cantidad de metros avanzados en un arreglo de dados
                    
                        System.out.println(CELESTE+"\n                               Dado[1]: " + dado1 +RESET);
                        System.out.println(CELESTE+"                               Dado[2]: " + dado2 +RESET);
                        System.out.println(VERDE+"\n                               Total: " + MetrosAvanzados[k] +RESET);
                        pausasGM = entradaC.nextLine(); 
                    }
                    
                }
                limpiarConsola();
                //Ciclos y condiciones que animan los movimientos de los jugadores
                for (int i = 0; i < jugador.length; i++) {
                   if(jugador[i]!= null){
                       int cantidadT = 0;
                       int cantidadB = 0;
                       
                       //Arreglo que almacena el numero de posiciones en las que esl usaruio se encuentra con obstaculos o boosters
                       //conteo de trampas
                       int conteoTR []= new int [MetrosAvanzados.length]; 
                       int iteradorTR = 0;
                       
                       //Conteo de boosters
                       int conteoBO []= new int [MetrosAvanzados.length]; 
                       int iteradorBO = 0;
                       
                       boolean comprobacion = true;
                    do {
                        if(jugador[i].getInidiceTR((jugador[i].getPosicionAnterior()+1)+(MetrosAvanzados[i])).compareTo("*") == 0){
                            
                            //regisra la posicion en la que hay trampa
                            conteoTR[iteradorTR] = (jugador[i].getPosicionAnterior()+1)+(MetrosAvanzados[i]) + 1;
                            int restarm = MetrosAvanzados[i]/2;
                            MetrosAvanzados[i]-=restarm;
                            
                            //Aumenta el iterador de trampas para poder registrarlas
                            iteradorTR++;
                            //Detecta cuando se choca con una trampa
                            cantidadT++; 
                            
                        }
                        else if(jugador[i].getInidiceTR((jugador[i].getPosicionAnterior())+(MetrosAvanzados[i])).compareTo(">") == 0){
                            
                            conteoBO[iteradorBO] = (jugador[i].getPosicionAnterior())+(MetrosAvanzados[i]) + 1;
                            int boostm = MetrosAvanzados[i]/2;
                            MetrosAvanzados[i]+=boostm;
                            
                            //Aumenta el iterador de  boosters para poder registrarlas
                            iteradorBO++;
                            //Detecta cuando se choca con un booster 
                            cantidadB++; 
                        }
                        else{
                            break;
                        }
                   } while (comprobacion == true);
                    jugador[i].setCasillas(MetrosAvanzados[i]);
                    jugador[i].setAvanzarArreglo(MetrosAvanzados[i]);
                    
                    System.out.println(CELESTE + "\n-----------------------------------------------------------------------------" +RESET);
                    //APARTADO DONDE SE IMPRIMEN LAS POSICIONES EN LOS ARREGLOS REGISTRADOS DE BOOSTERS O TRAMPAS
                    System.out.println(VERDE + "\n\n"+ "Jugador: "+jugador[i].getNombre() +RESET); 
                    System.out.println(CELESTE+"                       Se ha encontrado con: "+ ROJO+cantidadT + " trampas"+RESET);
                    
                    if(cantidadT>0){
                        String posTR = "";
                        for (int k = 0; k < iteradorTR; k++) {
                            
                            for (int p = 0; p < conteoTR[k]; p++) {
                                posTR+="-";
                            }
                            System.out.println(ROJO + "\nTrampa en: " + conteoTR[k] + " metros" +RESET);
                            System.out.println(ROJO +"#" +RESET +posTR +">");
                        }
                    }
                    
                    System.out.println(CELESTE+"                       Se ha encontrado con: " +VERDE+cantidadB +" boosters"+RESET);
                    
                    if(cantidadB>0){
                        String posTB = "";
                        for (int k = 0; k < iteradorBO; k++) {
                            
                            for (int p = 0; p < conteoBO[k]; p++) {
                                posTB+="-";
                            }
                            System.out.println(VERDE + "\nBoost en: " + conteoBO[k] + " metros" + RESET);
                            System.out.println(ROJO +"#" +RESET +posTB +">");
                        }
                    }
                    
                    
                    System.out.println(VERDE + "\n\n"+jugador[i].getNombre()+" ha avanzado: "+ RESET+AMARILLO+ MetrosAvanzados[i] + " metros" + RESET);
                    String AvGamepos = "";
                    for(int j = 0; j <MetrosAvanzados[i]; j++){
                        AvGamepos +="-";
                    }
                    System.out.println(ROJO +"#" +RESET +AvGamepos +">");
                   }
                   pausasGM = entradaC.nextLine();
                     
                }
               
              
               //Fin del ciclo que muestra cada movimiento de los jugadores en cada turno
               
               
               //Condicion para determinar quien fue el ganador
                if(jugador[0].getCasillas() == jugador[1].getCasillas() && jugador[0].getCasillas() >= pistas[JUpista].getLongitud() && jugador[1].getCasillas() >= pistas[JUpista].getLongitud()){
                    for (int t = 0; t < jugador.length; t++) {
                        if(jugador[t]!= null){
                            System.out.println(jugador[t].getDatos(1));
                        }
                    }   
                    decisiones = entradaC.nextLine();
                    
                    if(jugador[0].getPunteoGan() > jugador[1].getPunteoGan()){
                        limpiarConsola();
                        System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                        jugador[0].setRacha();
                        System.out.println("\n                           \'Has ganado la carrera\' ");
                        System.out.println(VERDE+"\n\n                          Felicidades Corredor " +jugador[0].getNombre() +RESET);
                        System.out.println(CELESTE+"\n                         Con una ventaja de: " +(jugador[0].getPunteoGan()-jugador[1].getPunteoGan())+" metros" +RESET);
                        //Reinician la partida
                        jugador[0].setReinicioPista();
                        jugador[1].setReinicioPista();
                        //Instancia que registra las veces que gano un humano 
                        reporte.setCarrerasjugador();
                        decisiones = entradaC.nextLine(); 
                        fin= 1; 
                        activacion= false; 
                        break;
                    }
                    else if(jugador[1].getPunteoGan() > jugador[0].getPunteoGan()){
                        limpiarConsola();
                        System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                        jugador[1].setRacha();
                        System.out.println("\n                           \'Has ganado la carrera\' ");
                        System.out.println(VERDE+"\n\n                          Felicidades Corredor " +jugador[1].getNombre() +RESET);
                        System.out.println(CELESTE+"\n                         Con una ventaja de: " +(jugador[1].getPunteoGan()-jugador[0].getPunteoGan())+" metros" +RESET);
                        //Reinician la partida
                        jugador[0].setReinicioPista();
                        jugador[1].setReinicioPista();
                        //Instancia que registra las veces que gano un humano 
                        reporte.setCarrerasjugador();
                        decisiones = entradaC.nextLine(); 
                        fin= 1; 
                        activacion= false; 
                        break;
                    }
                    else if(jugador[1].getPunteoGan() == jugador[0].getPunteoGan()){
                        limpiarConsola();
                        System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                        System.out.println("\n                              \'HA SIDO EMPATE\' ");
                        System.out.println(VERDE+"\n\n                Los dos corredores llegaron al mismo tiempo " +RESET);
                        decisiones = entradaC.nextLine(); 
                        //Reinician la partida
                        jugador[0].setReinicioPista();
                        jugador[1].setReinicioPista();
                        fin= 1; 
                        activacion= false; 
                        break;
                    }
                    
                    
                }
                else if(jugador[0].getCasillas() >= pistas[JUpista].getLongitud()){
                    for (int t = 0; t < jugador.length; t++) {
                        if(jugador[t]!= null){
                            System.out.println(jugador[t].getDatos(1));
                        }
                    }   
                    decisiones = entradaC.nextLine();
                    if(jugador[0].getCasillas() > jugador[1].getCasillas()){
                        limpiarConsola();
                        System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                        jugador[0].setRacha();
                        System.out.println("\n                           \'Has ganado la carrera\' ");
                        System.out.println(VERDE+"\n\n                          Felicidades Corredor " +jugador[0].getNombre() +RESET);
                        //Reinician la partida 
                        jugador[0].setReinicioPista();
                        jugador[1].setReinicioPista();
                        //Instancia que registra las veces que gano un humano 
                        reporte.setCarrerasjugador();
                        decisiones = entradaC.nextLine(); 
                        fin= 1; 
                        activacion= false; 
                        break;
                        
                    }
                    
                }
                else if(jugador[1].getCasillas() >= pistas[JUpista].getLongitud()){
                    for (int t = 0; t < jugador.length; t++) {
                        if(jugador[t]!= null){
                            System.out.println(jugador[t].getDatos(1));
                        }
                    }   
                    decisiones = entradaC.nextLine();
                    if(jugador[1].getCasillas() > jugador[0].getCasillas()){
                        limpiarConsola();
                        System.out.println(CELESTE + "-----------------------------------------------------------------------------" +RESET);
                        jugador[1].setRacha();
                        System.out.println("\n                           \'Has ganado la carrera\' ");
                        System.out.println(VERDE+"\n\n                          Felicidades Corredor " +jugador[1].getNombre() +RESET);
                        decisiones = entradaC.nextLine(); 
                        //Reinician la partida
                        jugador[0].setReinicioPista();
                        jugador[1].setReinicioPista();
                        //Instancia que registra las veces que gano un humano 
                        reporte.setCarrerasjugador();
                        fin= 1; 
                        activacion= false; 
                        break;
                        
                    } 
                }
                //Fin del condicional para determinar quien gana la partida (modo 2 jugadores) 
                mostrarD =0;
                decisiones = entradaC.nextLine();
            }
            
        } while (activacion ==true);
        
        return fin; 
    }

    
    
    
}
