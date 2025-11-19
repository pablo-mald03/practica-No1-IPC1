
package JuegoRPG;

/**
 *
 * @author pablo
 */

//Importacion de las clases utilizadas que estan en otros paquetes (Por conservar ORDEN)
import Personajes.Darkwolf;
import Personajes.Dragon;
import Personajes.Enemigo;
import Personajes.Jugador;
import Personajes.MecPersonaje; 
import Personajes.Mightygolem;
import Personajes.Tienda;
import JCarreras.Carreritas;

//Librerias utilizadas para el manejo del proyecto
import java.io.Console;
import java.time.chrono.ThaiBuddhistEra;
import java.util.ArrayList;//El protagonista de la magia para manejar todo tipo de arreglos dinamicos
import java.util.Random;
import java.util.Scanner;

public class Centro_de_Juegos {
    
    //VARIABLES QUE PERMITEN EL INGRESO O INSTANCIAMIENTO DE OBJETOS
    static  Scanner entrada; 
    static MecPersonaje personaje; //ESTABLECE UN OBJETO DE LA CLASE DE LAS MECANICAS DEL PERSONAJE
    static Tienda articulos [] = new Tienda[100];//INICIALIZA UN ARREGLO PARA EL CONSUMO O COMPRA DE ARTICULOS
    static Enemigo enemigos []= new Enemigo[3];//INICIALIZA UN ARREGLO PARA PODER INSTANCIAR OBJETOS HACIA LA CLASE PADRE ENEMIGO
    public static Carreritas pistas []= new Carreritas[3];//INICIALIZA UN ARREGLO PARA PODER INICIALIZAR LAS PISTAS QUE TENDRA EL JUGADOR
    static int huidasalida =0;
    static int validacion = 0; 
    
    public static Reportes reporte;
    
    //Variables que le dan color a los textos
    public static final String RESET = "\u001B[0m";
    public static final String VERDE = "\u001B[32m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String ROJO = "\u001B[31m";
    public static final String AZUL = "\u001B[34m";
    public static final String MORADO = "\u001B[35m";
    public static final String CELESTE = "\u001B[36m";
    
     
    //CREAR MENUS: INTERMEDIO Y SALIR 
    
    //MODIFICAR LO DE INICIAR POR PARAMETROS
    public static void main(String[] args) {
        entrada = new Scanner(System.in); 
        
        //APARTADO PARA INICIALIZAR EL CONTEO DE REPORTES
        reporte = new Reportes(0, 0 , 0, 0, 0, 0); 
        
        //APARTADO DE INICIALIZACION DE LOS OBJETOS PARA ESTABLECER LAS CARRERAS
        pistas[0]= new Carreritas(40, "Pueblo", "Corta");
        pistas[1]= new Carreritas(60, "Ciudad ", "Media");
        pistas[2]= new Carreritas(90, "Circuito", "Larga");
        
        
        //METODO QUE INICIA LA MAGIA
        //LLama al metodo menu que llevara el control de cual juego jugar o el menu de seleccion
        limpiarConsola();
        String pausa;
        System.out.println(VERDE +"================================================================= " + RESET);
        System.out.println(AMARILLO +"\n\n                  Bienvenido al Centro de juegos \n\n" +RESET);
        
        if(args.length > 0){
            //Detecta los parametros al iniciar el .jar
            System.out.println(VERDE +"=================================================================" + RESET);
            System.out.println("\n\n             INICIANDO EL JUEGO CON PARAMETROS\n\n");
            pausa = entrada.nextLine();
            getIniciarParametros(String.join("", args));//Detecta si hay una letra al ejecutar el .jar
            
        }
        else{
            System.out.println(VERDE +"=================================================================" +RESET);
            System.out.println("\n\n             INICIANDO EL JUEGO SIN PARAMETROS\n\n");
            pausa = entrada.nextLine(); 
            menuSeleccion(); //inicializa el menu si no se le introducen parametros s
        }
        
        
    }
    
    //METODO QUE PERMITE INICIAR POR PARAMETROS EL .JAR
    
    public static void getIniciarParametros(String paramin){
        
        String pausa;
        if(paramin.equalsIgnoreCase("rpg") || paramin.equalsIgnoreCase("elcalabozo")|| paramin.equalsIgnoreCase("carreritas") || paramin.equalsIgnoreCase("carreras")){
            if(paramin.equalsIgnoreCase("rpg") || paramin.equalsIgnoreCase("elcalabozo")){
                reporte.setInicioRPG();
                menuCalabozo();//Inicia el juego del calabozo 
            }
            else if(paramin.equalsIgnoreCase("carreritas") || paramin.equalsIgnoreCase("carreras")){
                reporte.setInicioCarrera();
                Carreritas.menuJuegos();//Inicia el juego de las carreras
            }
        }
        else if(paramin.equalsIgnoreCase("")){
            limpiarConsola();
            System.out.println(ROJO +"================================================================="+ RESET);
            System.out.println(ROJO +"\n\n             HA INGRESADO UN PARAMETRO INVALIDO\n\n" + RESET);
            pausa = entrada.nextLine();//Si se ingresa un parametro invalido inicia directamente el menu eleccion
            menuSeleccion();
        }
        else if(paramin.toLowerCase().compareTo("") !=0)
        {
            limpiarConsola();
            System.out.println(ROJO +"================================================================="+ RESET);
            System.out.println(ROJO +"\n\n             HA INGRESADO UN PARAMETRO INVALIDO\n\n"+ RESET);
            pausa = entrada.nextLine();//Si se ingresa un parametro invalido inicia directamente el menu eleccion
            menuSeleccion();
        }
        else{
            System.out.println(VERDE +"=================================================================" +RESET);
            System.out.println("\n\n             INICIANDO EL JUEGO SIN PARAMETROS\n\n");
            
            menuSeleccion();//Inicializa el .jar sin parametros mostrando el menu inicial 
        }
        
    }
    
    
    //METODO QUE MUESTRA EL MENU DE SELECCION PARA EL JUEGO QUE SE DESEA INICIAR (o es aleatorio)
    public static void menuSeleccion(){
        entrada = new Scanner(System.in); 
        String decision; 
        boolean opcion = false; 
               do {
                   limpiarConsola();
                   System.out.println(VERDE + "================================================================="+ RESET);
                   System.out.println(AZUL +"\n\n                      Menu Principal:" + "\n\n" + RESET);
                   System.out.println(VERDE +"=================================================================" + RESET);
                   System.out.println(AMARILLO +"\n                     1.\"EL CALABOZO\"" + RESET);
                   System.out.println(MORADO +"                     2.\"CARRERITAS\"" + RESET);
                   System.out.println(CELESTE+"                     3.\"REPORTES\"" + RESET);
                   System.out.println(ROJO +"                     4. SALIR"+ RESET);
                   System.out.print("\nOpcion: ");
                   decision = entrada.nextLine();
                   if(decision.compareTo("1") == 0 || decision.compareTo("1.") == 0 || decision.toLowerCase().replace(" ", "").compareTo("elcalabozo") == 0){
                       reporte.setInicioRPG();
                       menuCalabozo(); //Llama al metodo del menu del calabozo (RPG)
                       opcion = true;
                   }
                   else if(decision.compareTo("2") == 0 || decision.compareTo("2.") == 0 || decision.toLowerCase().replace(" ", "").compareTo("carreritas") == 0){
                       reporte.setInicioCarrera();
                       Carreritas.menuJuegos();//Llama al metodo del menu de las Carreras
                       opcion = true;
                   }
                   else if(decision.compareTo("3") == 0 || decision.compareTo("3.") == 0 || decision.toLowerCase().replace(" ", "").compareTo("reportes") == 0){
                       //LLAMAR A LA CLASE DE REPORTES
                       reporte.getReportes();
                       opcion = true;
                   }else if(decision.compareTo("4")==0 || decision.compareTo("4.")==0 || decision.compareTo("salir")==0)
                   {
                       
                       System.exit(0);
                   }
                   
               } while (opcion == false);
               
              
    }
    
    //Metodo para limpiar la consola (supuestamente)
    public static void limpiarConsola(){
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
    
    public static void menuCalabozo(){
        entrada = new Scanner(System.in); 
        String nopersonaje;
        
        if(validacion == 0){
             
            boolean empezar = true;
            do{
                limpiarConsola();
                System.out.println(CELESTE +"==========================================================" +RESET);
                System.out.print(AMARILLO + "\n\nIngrese el nombre del jugador: " +RESET);
                nopersonaje = entrada.nextLine();
                if(nopersonaje.toLowerCase().compareTo("") != 0){
                    Enemigo addene;
                    personaje = new MecPersonaje(nopersonaje, 100, 10, 0,0,0,0);
                    addene = new Darkwolf(100,10,"BAJA");
                    enemigos[0] =addene;
                    addene = new Dragon(200, 15, "MEDIA");
                    enemigos[1] =addene;
                    addene = new Mightygolem(350, 25, "ALTA");
                    enemigos[2] =addene;
                    //personaje.setOROBETA(150f); //Metodos beta para poder evaluar los casos en los que se requieran recursos
                    //personaje.setExperienciaBETA(210f);
                    validacion = 1;
                    break;
                }
            }while(empezar == true);
             
        }
        
        boolean accion =false; 
        String pausa; 
        do {
            limpiarConsola();
            String selec; 
            System.out.println(CELESTE +"---------------------------------------------------------------------------" + RESET);
            cuadrosDialogoMENU();
            System.out.println(AMARILLO +"\n                1. A la carga!!!" +RESET);
            System.out.println(AMARILLO +"                2. Tienda" +RESET);
            System.out.println(AMARILLO+"                3. ZzzzZzzZ"+RESET);
            System.out.println(AMARILLO+"                4. Status"+RESET);
            System.out.println(AMARILLO +"                5. Mas poder!!!"+RESET);
            System.out.println(ROJO +"                6. Volver al menu principal[S/Salir]" +RESET);
            System.out.print(VERDE +"\nAccion: " +RESET);
            selec = entrada.nextLine(); 
            
            if(selec.replace(" ", "").compareTo("1") == 0 || selec.replace(" ", "").compareTo("1.") == 0 || selec.toLowerCase().replace(" ", "").compareTo("alacarga") == 0)
            {
                huidasalida = 0;
                //Generacion de decisiones para poder determinar el enemigo y quien empieza 
                Random random = new Random();
                int Jcomienzo =random.nextInt((1-0)+1)+ 0;
                limpiarConsola();
                System.out.println(CELESTE +"------------------------------------------------------"+RESET);
                System.out.println(MORADO +"\n\nListo para la batalla Guerrero? "+ RESET);
                System.out.print(MORADO + "\n[Si/No] \nDecision: " + RESET);
                String pausaJ;
                pausaJ = entrada.nextLine(); //genera una pausa para esperar y volver a mostrar el menu
               
                
                if(pausaJ.toLowerCase().replace(" ", "").compareTo("si")== 0|| pausaJ.toLowerCase().replace(" ", "").compareTo("s")== 0 || pausaJ.toLowerCase().replace(" ", "").compareTo("listo")== 0)
                {
                    reporte.setBatallasRPG();//Registra una batalla iniciada en el RPG
                    accion = true;
                    Random Enrandom = new Random();
                    int i = Enrandom.nextInt((2-0)+1)+ 0;
                    Enemigo instanciaE = enemigos[i];//Permite acceder a todos los atributos del enemigo elegido
                    limpiarConsola();
                    System.out.println(CELESTE +"--------------------------------------------------------------------------------" + RESET);
                    System.out.println(AMARILLO +"\n            \"La batalla contra " + instanciaE.getNombre() +  " ha comenzado\""+ RESET);
                    pausaJ = entrada.nextLine();
                    
                    int regresomenu = Batallas(i,Jcomienzo);
                    
                    if(regresomenu == 1){
                        limpiarConsola();
                        System.out.println(CELESTE+"--------------------------------------------------------------------------------" + RESET);
                        System.out.println("\n                               MOUNSTRO ABATIDO\n");
                        cuadroDialogosFINBATALLA(1,instanciaE.getNombre());
                        instanciaE.setTRESETVIDA();
                        int expg = personaje.setGanarEXPE();
                        int orog = personaje.setGanarORO();
                        personaje.setEnemigosAn();
                        personaje.setOrototal(orog);
                        personaje.setExptotal(expg);
                        System.out.println("\n                        Recompensas obtenidas: ");
                        System.out.print(AMARILLO +"\n                              ORO: " + orog + RESET);
                        System.out.println(AZUL +"\n                              EXP: " + expg + RESET);
                        pausaJ = entrada.nextLine();
                        menuCalabozo();
                    }
                    else if(regresomenu ==2){
                        limpiarConsola();
                        System.out.println(CELESTE +"--------------------------------------------------------------------------------"+ RESET);
                        System.out.println(ROJO +"\n\n                                  FIN DEL JUEGO\n" + RESET);
                        cuadroDialogosFINBATALLA(2,instanciaE.getNombre());
                        
                        if(Tienda.getcantidaddOBJ() != 0){
                            for (int j = 0; j < Tienda.getcantidaddOBJ(); j++) {
                                articulos[i] = null;
                            }   
                        }
                        reporte.setPerdidasRPG();//Registra una batalla perdida en los reportes
                        String findecision;
                        boolean reinicio = true;
                        do {
                            limpiarConsola();
                            System.out.println(CELESTE +"--------------------------------------------------------------------------------"+ RESET);
                            System.out.println("\n\n                             Desea hacer Guerrero? \n\n" );
                            //MENU INTERMEDIO CUANDO SE PIERDE LA PARTIDA 
                            
                            
                            System.out.println(VERDE +"                              1. Jugar de nuevo" + RESET );
                            System.out.println(AZUL +"                              2. Elegir otro juego " + RESET );
                            System.out.println(MORADO +"                              3. Resultados de la partida " + RESET );
                            System.out.println(ROJO +"                              4. SALIR " + RESET );
                            
                            System.out.print(AMARILLO + "\n\nDecision: " + RESET);
                            findecision= entrada.nextLine();
                            if(findecision.replace(" ", "").compareTo("1") == 0 || findecision.replace(" ", "").compareTo("1.") == 0 || findecision.toLowerCase().replace(" ", "").compareTo("jugardenuevo") == 0 || findecision.toLowerCase().replace(" ", "").compareTo("continuar") == 0){
                                limpiarConsola();
                                Tienda.reiniciarIndice();//Metodo que reestablece el indice del arreglo para almacenar objetos 
                                personaje.finJuego();
                                instanciaE.setTRESETVIDA();
                                System.out.println(CELESTE +"--------------------------------------------------------------------------------"+ RESET);
                                System.out.println(VERDE +"\n\n                         \"EL GUERRERO HA VUELTO\"" + RESET);
                                findecision = entrada.nextLine();
                                menuCalabozo();
                                break;
                            }
                            else if(findecision.replace(" ", "").compareTo("2") == 0 || findecision.replace(" ", "").compareTo("2.") == 0 || findecision.toLowerCase().replace(" ", "").compareTo("elegirotrojuego") == 0 || findecision.toLowerCase().replace(" ", "").compareTo("otrojuego") == 0){
                                limpiarConsola();
                                Tienda.reiniciarIndice();//Metodo que reestablece el indice del arreglo para almacenar objetos 
                                personaje.finJuego();
                                instanciaE.setTRESETVIDA();
                                System.out.println(CELESTE +"--------------------------------------------------------------------------------"+ RESET);
                                System.out.println(AZUL +"\n\n                         \"Saliendo al Menu Principal...\"" + RESET);
                                findecision = entrada.nextLine();
                                menuSeleccion();
                                break;
                            }
                            else if(findecision.replace(" ", "").compareTo("3") == 0 || findecision.replace(" ", "").compareTo("3.") == 0 || findecision.toLowerCase().replace(" ", "").compareTo("resultados") == 0 || findecision.toLowerCase().replace(" ", "").compareTo("resultadosdelapartida") == 0){
                                limpiarConsola();
                                System.out.println(CELESTE +"--------------------------------------------------------------------------------"+ RESET);
                                System.out.println(MORADO +"\n\n                         Resultados de la partida:" + RESET);
                                System.out.println(AZUL +"\n\n                         Total de experiencia obtenida: " +personaje.getExptotal() + RESET);
                                System.out.println(AMARILLO +"                         Total de oro obtenido: " +personaje.getOrototal() + RESET);
                                System.out.println("                         Mounstros abatidos: " +personaje.getMonstros() + RESET);
                                System.out.println(CELESTE +"                         Objetos consumidos: " +personaje.getArticulostotal() + RESET);
                                findecision = entrada.nextLine();
                               
                            }
                            else if(findecision.replace(" ", "").compareTo("4") == 0 || findecision.replace(" ", "").compareTo("4.") == 0 || findecision.toLowerCase().replace(" ", "").compareTo("salir") == 0 || findecision.toLowerCase().replace(" ", "").compareTo("s") == 0){
                                limpiarConsola();
                                System.out.println(CELESTE +"--------------------------------------------------------------------------------"+ RESET);
                                System.out.println(ROJO +"\n\n                              \"Cerrando la aplicacion...\"" + RESET);
                                findecision = entrada.nextLine();
                                System.exit(0);
                                break;
                            }
                            
                        } while (reinicio == true);
                    }
                }
                            
            }
            else if(selec.replace(" ", "").compareTo("2") == 0 || selec.replace(" ", "").compareTo("2.") == 0 || selec.toLowerCase().replace(" ", "").compareTo("tienda") == 0)
            {
                limpiarConsola();
                if(personaje.getOro() > 0){
                    accion = true;
                    
                    Tienda.MostrarArticulos(personaje.getOro());
                    accion = comprarObjeto();
                }
                else if(personaje.getOro() == 0)
                {
                    accion = true; 
                    System.out.println(AMARILLO +"\"Usted no cuenta con oro para comprar\"" +RESET);
                    Tienda.MostrarArticulos(personaje.getOro());
                    accion = comprarObjeto();
                }
                
            }
            else if(selec.replace(" ", "").compareTo("3") == 0 || selec.replace(" ", "").compareTo("3.") == 0 || selec.toLowerCase().replace(" ", "").compareTo("dormir") == 0)//Condicion que muestra cuando el personaje desea tomar una sisesta
            {
                if(personaje.getOro() >0 && (personaje.getOro() - 30) >= 0) //condicion que evalua la cantidad de oro que se tiene
                {
                    limpiarConsola();
                    String salida;
                    System.out.println(CELESTE +"--------------------------------------------------------------------------------"+RESET);
                    System.out.print(MORADO+"Desea tomar una siesta? [Si/No]: " +RESET);
                        salida = entrada.nextLine();
                        if(salida.toLowerCase().compareTo("si") == 0 || salida.toLowerCase().compareTo("s") == 0){
                            salida = "";
                            int vida = personaje.getVidaMAX();
                            int mana = personaje.getManaMAX();
                            
                            personaje.setOro(30f);
                            personaje.reestablecerVida(vida);
                            personaje.reestablecerMana(mana);
                            
                            System.out.println(VERDE +"\nSe ha recuperado todo su HP Y MP "+RESET);
                            salida = entrada.nextLine();
                            if(salida.compareTo("") !=0){
                                menuCalabozo();
                            }
                      
                        }
                        else
                            menuCalabozo();    
                }
                else
                {
                    limpiarConsola();
                    System.out.println(CELESTE +"--------------------------------------------------------------------------------" +RESET);
                    System.out.println(ROJO +"\n                              \"No cuentas el dinero suficiente\"" +RESET);
                    String nopausa;
                    nopausa = entrada.nextLine();
                        if(nopausa.compareTo("") == 0 || nopausa.compareTo("") != 0)
                            menuCalabozo();
                    
                }
            }
            else if(selec.replace(" ", "").compareTo("4") == 0 || selec.replace(" ", "").compareTo("4.") == 0 || selec.toLowerCase().replace(" ", "").compareTo("status") == 0)//Condicional que llama al metodo para mostrar los datos de la superclase y subclase
            {
                limpiarConsola();
                System.out.println(CELESTE +"--------------------------------------------------------------------------------" +RESET);
                System.out.println("\n                         Stats del Guerrrero " );
                System.out.println(personaje.getNombre()); 
                System.out.println(personaje.getDatos()); 
                inventarioObj();
                accion = true; 
                System.out.print(AMARILLO +"<- 1. Salir: " +RESET);
                pausa = entrada.nextLine(); //genera una pausa para esperar y volver a mostrar el menu
                
                if(pausa.compareTo("")== 0|| pausa.compareTo("")!= 0)
                {
                    menuCalabozo(); //Vuelve a desplegar el menu
                }
            }
            else if(selec.replace(" ", "").compareTo("5") == 0 || selec.replace(" ", "").compareTo("5.") == 0 || selec.toLowerCase().replace(" ", "").compareTo("maspoder") == 0)
            {
                int mpoder = personaje.getmaspoder();
                if(mpoder == 1){
                    limpiarConsola();
                    System.out.println(CELESTE +"--------------------------------------------------------------------------------" +RESET);
                    System.out.println(VERDE +"\n                      HAS SUBIDO DE NIVEL GUERRERO" +RESET);
                    System.out.println(AMARILLO +"\n\n                                Nivel: " + personaje.getNivelP()+RESET +AZUL+ "\n"+"                            "+"EXP: " + personaje.getExperiencia() +RESET);
                    String pausaJ;
                    pausaJ = entrada.nextLine(); //genera una pausa para esperar y volver a mostrar el menu
                
                    if(pausaJ.compareTo("")== 0|| pausaJ.compareTo("")!= 0)
                    {
                        menuCalabozo(); //Vuelve a desplegar el menu
                    }
                }
                else if(mpoder == 2){
                    limpiarConsola();
                    System.out.println(CELESTE +"--------------------------------------------------------------------------------" +RESET);
                    System.out.println(AMARILLO +"\n              Solo cuentas con: "+RESET+ AZUL + "\nEXP:" + personaje.getExperiencia() +RESET);
                    System.out.println(ROJO +"                 \"No puedes subir de nivel\"" +RESET);
                    String pausaJ;
                    pausaJ = entrada.nextLine(); //genera una pausa para esperar y volver a mostrar el menu
                
                    if(pausaJ.compareTo("")== 0|| pausaJ.compareTo("")!= 0)
                    {
                        menuCalabozo(); //Vuelve a desplegar el menu
                    }
                }
                else if(mpoder == 3){
                    limpiarConsola();
                    System.out.println("--------------------------------------------------------------------------------");
                    System.out.println(ROJO + "\n           \"No cuentas con la EXP requerida para subir de nivel\"" +RESET);
                    String pausaJ;
                    pausaJ = entrada.nextLine(); //genera una pausa para esperar y volver a mostrar el menu
                
                    if(pausaJ.compareTo("")== 0|| pausaJ.compareTo("")!= 0)
                    {
                        menuCalabozo(); //Vuelve a desplegar el menu
                    }
                }
            }
            else if(selec.toLowerCase().replace(" ", "").compareTo("salir") == 0 || selec.toLowerCase().replace(" ", "").compareTo("s") == 0 || selec.toLowerCase().replace(" ", "").compareTo("6") == 0 || selec.toLowerCase().replace(" ", "").compareTo("6.") == 0)
            {
                menuSeleccion();//Muestra el menu para seleccionar a cual juego jugar
                break;
            }
            else {
                System.out.println(ROJO +"                 \"Opcion no valida\"" +RESET);
            }
            
        } while (accion == false);
    }
    
   
    //METODO QUE CONTIENE CUADROS DE DIALOGO PARA MOSTRAR EN EL MENU
    public static void cuadrosDialogoMENU(){
       Random randomR = new Random();
       int DiaMenu =randomR.nextInt((10-1)+1)+ 1; 
       
       switch (DiaMenu) {
                       case 1:
                           System.out.println(VERDE +"\n\n            \"Que desea hacer Guerrero?\"\n"+RESET);
                           break;
                       case 2:
                           System.out.println(VERDE +"\n\n           \"Que bonito dia para acabar con unos monstruos\"\n"+RESET);
                           break;
                       case 3:
                           System.out.println(VERDE +"\n\n            \"Como estas Guerrero?\"\n"+RESET);
                           break;
                       case 4:
                           System.out.println(VERDE +"\n\n           \"Es un dia ideal como para tomar una siesta\"\n"+RESET);
                           break;
                       case 5:
                           System.out.println(VERDE +"\n\n            \"Vamos Guerrero tu puedes!\"\n"+RESET);
                           break;
                       case 6:
                           System.out.println(VERDE +"\n\n           \"Quiza algun articulo de la tienda sea de tu interes\"\n" +RESET);
                           break;
                       case 7:
                           System.out.println(VERDE +"\n\n           \"Veamos como te encuentras Guerrero!\"\n"+RESET);
                           break;
                       case 8:
                           System.out.println(VERDE +"\n\n           \"Quiza deberias incrementar tu poder Guerrero\"\n"+RESET);
                           break;
                       case 9:
                           System.out.println(VERDE +"\n\n            \"Ve y aniquila a esos maleantes\"\n"+RESET);
                           break;
                       case 10:
                           System.out.println(VERDE +"\n\n            \"Eres alguien muy fuerte Guerrero\"\n"+RESET);
                           break;
            }
    }
            
    
    //Metodo recursivo para generar compras en la tienda
    public static boolean comprarObjeto(){
         boolean accion = true;//Retornara el valor para continuar el ciclo
         Tienda arti;
         String seleccion;
         seleccion = entrada.nextLine();//Espera a que se digite un numero
         
         if(seleccion.replace(" ", "").compareTo("1") == 0 || seleccion.replace(" ", "").compareTo("1.") == 0 ||seleccion.toLowerCase().replace(" ", "").compareTo("potion") == 0)
                {
                    String salida; 
                    if((personaje.getOro()-50f) >= 0)
                    {
                    personaje.setOro(50f);
                    arti = new Tienda("Potion", 50, 25, 1,0);//Ingresa al arreglo dinamico los objetos que se quieran comparar
                    articulos[Tienda.getcantidaddOBJ()] = arti;//se ingresan los datos
                    Tienda.setcantidaddOBJ();//Suma el indice de los objetos comprados 
                    personaje.setArticulos();//suma la cantidad de articulos en posesion
                    limpiarConsola();
                    System.out.print(VERDE +"\n                           \"Potion adquirida\""+RESET);
                    boolean valiselect = true;
                        do{
                            System.out.println(MORADO +"\n\nDesea seguir comprando? [Si/No]: " +RESET);
                            salida = entrada.nextLine();
                            if(salida.toLowerCase().replace(" ", "").compareTo("si") == 0 || salida.toLowerCase().replace(" ", "").compareTo("s") == 0){
                                valiselect = false;
                                Tienda.MostrarArticulos(personaje.getOro());
                                comprarObjeto();
                      
                            }
                            else if(salida.toLowerCase().replace(" ", "").compareTo("no") == 0 || salida.toLowerCase().replace(" ", "").compareTo("n") == 0){
                                valiselect = false;
                                menuCalabozo(); 
                                accion = false;
                            }
                            else{
                                System.out.println(ROJO +"\n                      \"Opcion no valida\""+RESET);
                            }
                        
                        }while(valiselect == true);
                    }
                    else{
                        System.out.print(AMARILLO +"\n                       \"No tiene suficiente oro para comprarla\""+RESET);
                        boolean valiselect = true;
                        do{
                            System.out.println(MORADO +"\n\nDesea seguir comprando? [Si/No]: "+RESET);
                            salida = entrada.nextLine();
                            if(salida.toLowerCase().replace(" ", "").compareTo("si") == 0 || salida.toLowerCase().replace(" ", "").compareTo("s") == 0){
                                valiselect = false;
                                Tienda.MostrarArticulos(personaje.getOro());
                                comprarObjeto();
                      
                            }
                            else if(salida.toLowerCase().replace(" ", "").compareTo("no") == 0 || salida.toLowerCase().replace(" ", "").compareTo("n") == 0){
                                valiselect = false;
                                menuCalabozo(); 
                                accion = false;
                            }
                            else{
                                System.out.println(ROJO +"\n                \"Opcion no valida\""+RESET);
                            }
                        
                        }while(valiselect == true);
                    }
                        
                }
        else if(seleccion.replace(" ", "").compareTo("2") == 0 || seleccion.replace(" ", "").compareTo("2.") == 0 ||seleccion.toLowerCase().replace(" ", "").compareTo("hi-potion") == 0 ||seleccion.toLowerCase().replace("-", "").compareTo("hipotion") == 0 ||seleccion.toLowerCase().replace(" ", "").compareTo("hipotion") == 0)
                {
                    String salida; 
                    if((personaje.getOro()-100f) >= 0)
                    {
                        personaje.setOro(100f);
                        arti = new Tienda("Hi-Potion", 100, 75, 2,0);
                        articulos[Tienda.getcantidaddOBJ()] = arti;//se ingresan los datos
                        Tienda.setcantidaddOBJ();//Suma el indice de los objetos comprados 
                        personaje.setArticulos();
                        System.out.print(VERDE +"\n                        \"Hi-Potion adquirida\""+RESET);
                        boolean valiselect1 = true;
                        do{
                            
                            System.out.println(MORADO +"\n\nDesea seguir comprando? [Si/No]: " +RESET);
                            salida = entrada.nextLine();
                            if(salida.toLowerCase().replace(" ", "").compareTo("si") == 0 || salida.toLowerCase().replace(" ", "").compareTo("s") == 0){
                                valiselect1 = false;
                                Tienda.MostrarArticulos(personaje.getOro());
                                comprarObjeto();
                      
                            }
                            else if(salida.toLowerCase().replace(" ", "").compareTo("no") == 0 || salida.toLowerCase().replace(" ", "").compareTo("n") == 0){
                                valiselect1 = false;
                                menuCalabozo(); 
                                accion = false;
                            }
                            else{
                                System.out.println(ROJO +"\n               \"Opcion no valida\""+RESET);
                            }
                        
                        }while(valiselect1 == true);
                    }
                    else{
                        System.out.print(AMARILLO +"\n                                \"No tiene suficiente oro para comprarla\""+RESET);
                        boolean valiselect1 = true;
                        do{
                            
                            System.out.println( MORADO +"\n\nDesea seguir comprando? [Si/No]: "+RESET);
                            salida = entrada.nextLine();
                            if(salida.toLowerCase().replace(" ", "").compareTo("si") == 0 || salida.toLowerCase().replace(" ", "").compareTo("s") == 0){
                                valiselect1 = false;
                                Tienda.MostrarArticulos(personaje.getOro());
                                comprarObjeto();
                      
                            }
                            else if(salida.toLowerCase().replace(" ", "").compareTo("no") == 0 || salida.toLowerCase().replace(" ", "").compareTo("n") == 0){
                                valiselect1 = false;
                                menuCalabozo(); 
                                accion = false;
                            }
                            else{
                                System.out.println(ROJO + "\n               \"Opcion no valida\"" +RESET);
                            }
                        
                        }while(valiselect1 == true);
                    }   
                }
        else if(seleccion.replace(" ", "").compareTo("3") == 0 || seleccion.replace(" ", "").compareTo("3.") == 0 ||seleccion.toLowerCase().replace(" ", "").compareTo("m-potion") == 0 ||seleccion.toLowerCase().replace("-","").compareTo("mpotion") == 0 ||seleccion.toLowerCase().replace(" ","").compareTo("mpotion") == 0)
                {
                    String salida; 
                    if((personaje.getOro()-75f) >= 0)
                    {
                        personaje.setOro(75f);
                        arti = new Tienda("M-Potion", 75, 10, 3,10);
                        articulos[Tienda.getcantidaddOBJ()] = arti;//se ingresan los datos
                        Tienda.setcantidaddOBJ();//Suma el indice de los objetos comprados
                        personaje.setArticulos();
                        System.out.print(VERDE +"\n                        \"M-Potion adquirida\"" +RESET);
                        boolean valiselect2 = true;
                        do{
                            
                            System.out.println(MORADO + "\n\nDesea seguir comprando? [Si/No]: "+RESET);
                            salida = entrada.nextLine();
                            if(salida.replace(" ", "").toLowerCase().compareTo("si") == 0 || salida.toLowerCase().replace(" ", "").compareTo("s") == 0){
                                valiselect2 = false;
                                Tienda.MostrarArticulos(personaje.getOro());
                                comprarObjeto();
                      
                            }
                            else if(salida.toLowerCase().replace(" ", "").compareTo("no") == 0 || salida.toLowerCase().replace(" ", "").compareTo("n") == 0){
                                valiselect2 = false;
                                menuCalabozo(); 
                                accion = false;
                            }
                            else{
                                System.out.println(ROJO +"\n              \"Opcion no valida\""+RESET);
                            }
                        
                        }while(valiselect2 == true);
                    }
                    else{
                        System.out.print(AMARILLO + "\n                \"No tiene suficiente oro para comprarla\"" +RESET);
                        boolean valiselect2 = true;
                        do{
                            
                            System.out.println(MORADO +"\nDesea seguir comprando? [Si/No]: " +RESET);
                            salida = entrada.nextLine();
                            if(salida.toLowerCase().replace(" ", "").compareTo("si") == 0 || salida.toLowerCase().replace(" ", "").compareTo("s") == 0){
                                valiselect2 = false;
                                Tienda.MostrarArticulos(personaje.getOro());
                                comprarObjeto();
                      
                            }
                            else if(salida.toLowerCase().replace(" ", "").compareTo("no") == 0 || salida.toLowerCase().replace(" ", "").compareTo("n") == 0){
                                valiselect2 = false;
                                menuCalabozo(); 
                                accion = false;
                            }
                            else{
                                System.out.println(ROJO + "\n               \"Opcion no valida\""+RESET);
                            }
                        
                        }while(valiselect2 == true);
                    } 
                }
        else if(seleccion.replace(" ", "").compareTo("s") == 0 || seleccion.replace(" ", "").compareTo("S") == 0 ||seleccion.toLowerCase().compareTo("salir") == 0 ||seleccion.toLowerCase().replace(" ", "").compareTo("4") == 0 ||seleccion.toLowerCase().replace(" ", "").compareTo("4.") == 0)
            menuCalabozo(); 
        else{
             System.out.println(ROJO +"\n                \"Opcion no valida\"" +RESET);
             String nopausa;
             nopausa = entrada.nextLine();
                if(nopausa.compareTo("") == 0 || nopausa.compareTo("") != 0)
                {
                    Tienda.MostrarArticulos(personaje.getOro());
                    comprarObjeto();
                }
        }
        
        return accion;
    }
    
    
    //PENDIENTES: CURACION
    //Metodo que controla todas las batallas que realiza el personaje 
    public static int Batallas(int indice, int random){
        
        //Variables para determinar el fin de la partida 
        int fin = 0;
        boolean finbatalla = true;
        
        
        //Instancias para operar con las clases y atributos
        Enemigo npc = enemigos[indice];//Permite acceder a todos los atributos del enemigo elegido
        
        //Variables para generar entradas 
        String sleccion;
        int validacionJ = random;
        
        //Variable que define los turnos 
        int turno= 0;
        int turnomenu = 1;
        
        //Variable que permite cancelar operaciones como consumir objetos o en dado caso que se incumpla una accion 
        int Valiregresar = 0;
        
        do {
            if(huidasalida == 1)
            {
                menuCalabozo();
                break;
            }
            
            if(personaje.getVida() > 0 && npc.getVidaE() > 0){
                if(turnomenu == 1)
                {
                    limpiarConsola();
                    System.out.println(CELESTE + "--------------------------------------------------------------------------" +RESET);
                    System.out.println(npc.getDatos());
                    System.out.println( personaje.getDatosINgame());
                }
            
                if(validacionJ == 0)
                {
                //Codigo para pogramar la primera ronda de decision del ataque
                    finbatalla= false;
                    personaje.getMenuCombate();
                    sleccion = entrada.nextLine().toLowerCase();
                    int permiso = accionesJugador(sleccion, validacionJ, indice, npc.getNombre());
                    
                    //APARTADO DEL CONDICIONAL
                    if(permiso == 1){
                        turno = 2;//ESTABLECE QUE EL ENEMIGO PUEDE ATACAR
                    
                        validacionJ= 3;//Variable que determina una accion despues del primer movimiento
                    
                        turnomenu = 0;//Variable que determina cuando mostrar el menu de acciones
                    }
                    
                    finbatalla = true;
                
                }
                else if (validacionJ==1)
                {   
                    limpiarConsola();
                    //Movimientos del enemigo cuando inicie la batalla si a el le toca
                    finbatalla= false;
                    System.out.println(CELESTE +"\n\n--------------------------------------------------------------------------" +RESET);
                    System.out.println(VERDE +"\n          Bienvenido a tu perdicion Guerrero"+RESET);
                    System.out.print(CELESTE + "\n\"Es el turno de " + npc.getNombre() + "\"" +RESET);
                    int damageE = npc.getINFAtaqueR(personaje.getNivelP());
                    personaje.damagePersonaje(damageE);
                    System.out.print(ROJO + "\n  ->Daño infligido: " + damageE + "\n\n" +RESET);
                    cuadroDialogos(0,1, npc.getNombre());
                    turno = 1;
                    validacionJ= 3;//Variable que determina una accion despues del primer movimiento
                    
                    turnomenu = 1;//Variable que se activa para que se muestren los stats de la batalla
                    
                    limpiarConsola();
                    //Convocacion del metodo para mostrar los datos despues que el enemigo inicie
                    System.out.println(CELESTE +"\n\n--------------------------------------------------------------------------" +RESET);
                    System.out.println(npc.getDatos());
                    System.out.println( personaje.getDatosINgame());
                    finbatalla = true;
                }
            
                //Condicional que determinara el resto de la partida hasta que alguien muera
                if( validacionJ == 3)
                {
                    if(turno == 1){//Condicion que evalua si es el turno del jugador o del enemigo
                    finbatalla= false;
                    personaje.getMenuCombate();
                    sleccion = entrada.nextLine().toLowerCase();
                    int permiso= accionesJugador(sleccion, validacionJ, indice, npc.getNombre());
                    
                    
                    //APARTADO DEL CONDICIONAL PARA CANCELAR
                    if(permiso == 1){
                        turno = 2;
                        turnomenu = 0;
                    }
                    finbatalla = true;
                    }
                }
                if( turno == 2){
                    if(huidasalida == 1)
                    {
                        menuCalabozo();
                        break;
                    }
                    
                    if (npc.getVidaE() <= 0){
                        fin= 1;
                        break;
                    }
                    else if (personaje.getVida() <= 0){
                        fin = 2;
                        break;
                    }
                    
                    //APARTADO DEL CONDICIONAL PARA DETERMINAR CANCELAR ACCIONES
                    
                    finbatalla= false;
                    System.out.println(CELESTE +"\n--------------------------------------------------------------------------" +RESET);
                    System.out.print(CELESTE + "\n\"Es el turno de " + npc.getNombre() + "\""+RESET);
                    int damageE = npc.getINFAtaqueR(personaje.getNivelP());
                    personaje.damagePersonaje(damageE);
                    System.out.print(ROJO +"\n  ->Daño infligido: " + damageE + "\n\n"+RESET);
                    cuadroDialogos(0,1, npc.getNombre());
                    
                    turno = 1;
                    turnomenu = 1;
                    finbatalla = true;
                }
            }
            
            
            if (npc.getVidaE() <= 0){
                fin= 1;
                break;
            }
            else if (personaje.getVida() <= 0){
                fin = 2;
                break;
            }
            
        } while (finbatalla == true);
        
        return fin;
    }
    //FIN DEL METODO QUE CONTROLA LAS BATALLAS
    
    
    
    //METODO QUE CONTROLA LAS ACCIONES DEL PERSONAJE EN BATALLA 
    public static int accionesJugador(String accionh, int caso, int indE, String enemigoP)
    {
        String pausas;
        
        //VARIABLE QUE DETERMINARA SI CANCELAR UNA ACCION ANTESD DE QUE TERMINE EL TURNO DEL JUGADOR
        int determiAccion = 0;
        //Instancias para operar con las clases y atributos
        Enemigo acEnemigo = enemigos[indE];//Permite acceder a todos los atributos del enemigo elegido
        
        
        if(accionh.toLowerCase().replace(" ", "").compareTo("1")== 0 || accionh.toLowerCase().replace(" ", "").compareTo("1.")== 0 || accionh.toLowerCase().replace(" ", "").compareTo("atacar")== 0){
            
            if(caso == 0){
                int realizar = personaje.setAtaqueJ();
                acEnemigo.setAtacarAlEne(realizar);
                System.out.println(CELESTE +"\n\n--------------------------------------------------------------------------" +RESET);
                System.out.println(VERDE +"\n\'Vaya... Has atacado primero!!\'"+RESET);
                System.out.print(ROJO +"\n  ->Daño infligido: " + realizar + "\n\n" +RESET);
                determiAccion = 1;
                pausas = entrada.nextLine();
            }
            else if(caso == 3){
                int realizar = personaje.setAtaqueJ();
                System.out.println(CELESTE +"\n\n--------------------------------------------------------------------------" +RESET);
                System.out.print(CELESTE +personaje.getNombreINGame()+ ":" +RESET);
                acEnemigo.setAtacarAlEne(realizar);
                System.out.print(ROJO +"\n  ->Daño infligido: " + realizar + "\n\n"+RESET);
                determiAccion = 1;
                cuadroDialogos(1,0, enemigoP);
            }
        }
        else if(accionh.toLowerCase().replace(" ", "").compareTo("2")== 0 || accionh.toLowerCase().replace(" ", "").compareTo("2.")== 0 || accionh.toLowerCase().replace(" ", "").compareTo("curar")== 0){
            //METODOS QUE PERMITEN CURAR AL PERSONAJE DURANTE LA BATALLA
            if(caso == 0){
                if(personaje.getVida() < personaje.getVidaMAX()){
                 int acont = personaje.setCurarPersonaje();
                    System.out.println(CELESTE +"\n\n--------------------------------------------------------------------------" +RESET);
                    if(acont == 0){
                        determiAccion = 1;
                        System.out.println(VERDE +"\n\'Un poco de vida no viene mal\'"+RESET);
                    }
                    else if(acont == 1){
                        determiAccion = 1;
                        System.out.println(AMARILLO +"\n\"  ->No tienes el MP suficiente para curarte\""+RESET);
                        System.out.println(VERDE +"\n\'Estas en aprietos Guerrero\'"+RESET);
                    }   
                }
                else{
                    System.out.println(CELESTE +"\n\n--------------------------------------------------------------------------" +RESET);
                  determiAccion = 0;
                    System.out.print(AMARILLO +"\n  ->Tienes la vida al maximo Guerrero"+RESET);
                    System.out.println(VERDE +"\n\'Sera mejor que ataques!!!\'"+RESET);
                    pausas = entrada.nextLine();
                          
                }
                
                
            }
            else if(caso == 3){
                System.out.println(CELESTE +"\n\n--------------------------------------------------------------------------" +RESET);
               int acont = personaje.setCurarPersonaje();
                
                if(acont == 0){
                    determiAccion = 1;
                    cuadroDialogos(2,0, enemigoP);
                }
                else if(acont == 1){
                    determiAccion = 1;
                    System.out.println(AMARILLO + "\n\"No tienes el MP suficiente para curarte\""+RESET);
                    System.out.println(VERDE + "\n\'Estas en aprietos Guerrero\'"+RESET);
                }
            }
        
        }
        else if(accionh.toLowerCase().replace(" ", "").compareTo("3")== 0 || accionh.toLowerCase().replace(" ", "").compareTo("3.")== 0 || accionh.toLowerCase().replace(" ", "").compareTo("objetos")== 0 || accionh.toLowerCase().replace(" ","").compareTo("objeto")== 0){
            
            //CONDICIONAL QUE ESTABLECE LA FORMA DE CONSUMIR OBJETOS 
            boolean confirmarcomp = true;
            String decicionob;
            String prueba;
            do{
                limpiarConsola();
                System.out.println(CELESTE +"\n\n--------------------------------------------------------------------------" +RESET);
                System.out.println("");
                System.out.println(MORADO +"\n<-[Salir]  \n"+RESET);
                objetosJugador();
                System.out.print(AMARILLO+ "Accion: "+RESET);
                decicionob = entrada.nextLine();
                
                if(decicionob.toLowerCase().replace(" ", "").compareTo("1")== 0 || decicionob.toLowerCase().replace(" ", "").compareTo("1.")== 0 || decicionob.toLowerCase().replace(" ", "").compareTo("potion")== 0){
                    confirmarcomp = false;
                    //CONDICIONALES PARA EVALUAR TANTO LA PRIMERA VEZ EL CONSUMO DE LA POTION COMO LAS DEMAS VECES QUE SE REQUIERA CURARSE
                    if(caso == 0){
                        int existencia= getcantidadPotion();
                    
                         if(existencia >0){
                            determiAccion = 1;
                            consumirObjeto(1);
                            
                            System.out.println(VERDE +"\n\'Una Potion para empezar no viene mal\'"+RESET);
                            prueba = entrada.nextLine();
                        }
                        else{
                            determiAccion = 0; 
                            System.out.println(AMARILLO +"\n\'No tienes ninguna Potion para iniciar curandote Guerrero\'" +RESET);
                            prueba = entrada.nextLine();
                            confirmarcomp = true;
                        }   
                    }
                    else if(caso == 3){
                        int existencia= getcantidadPotion();
                            
                         if(existencia >0){
                             determiAccion = 1;
                             consumirObjeto(1);
                             cuadroDialogos(3,0, enemigoP);
                        }
                        else{
                            determiAccion = 0;
                            System.out.println(ROJO + "\n\'No posees este objeto Guerrero\'"+RESET);
                            confirmarcomp = true;
                        }
                    }
                    
                    
                }
                else if(decicionob.toLowerCase().replace(" ", "").compareTo("2")== 0 || decicionob.toLowerCase().replace(" ", "").compareTo("2.")== 0 || decicionob.toLowerCase().replace("-","").compareTo("hipotion")== 0 || decicionob.toLowerCase().replace(" ","").compareTo("hipotion")== 0){
                    
                    confirmarcomp = false;
                    
                    //CONDICIONALES QUE EVALUAN CUANDO SE DESEA CONSUMIR LA HI POTION POR PRIMERA Y LAS DEMAS VECES
                    if(caso == 0){
                        int existencia= getcantidadHIPotion();
                    
                         if(existencia >0){
                            determiAccion = 1; 
                            consumirObjeto(2);
                            System.out.println(VERDE + "\n\'Una Hi-Potion para empezar no viene mal\'"+RESET);
                            prueba = entrada.nextLine();
                        }
                        else{
                            determiAccion = 0; 
                            System.out.println(AMARILLO + "\n\'No tienes ninguna Hi-Potion Guerrero\'"+RESET);
                            prueba = entrada.nextLine();
                            confirmarcomp = true;
                        }   
                    }
                    else if(caso == 3){
                        int existencia= getcantidadHIPotion();
                    
                         if(existencia >0){
                            determiAccion = 1;
                            consumirObjeto(2);
                            cuadroDialogos(3,0, enemigoP);
                        }
                        else{
                            determiAccion = 0;
                            System.out.println(ROJO + "\n\'No posees este objeto Guerrero\'"+RESET);
                            confirmarcomp = true;
                        }
                    }
                    
                }
                else if(decicionob.toLowerCase().replace(" ", "").compareTo("3")== 0 || decicionob.toLowerCase().replace(" ", "").compareTo("3.")== 0 || decicionob.toLowerCase().replace("-","").compareTo("mpotion")== 0 || decicionob.toLowerCase().replace(" ","").compareTo("mpotion")== 0){
                    
                    confirmarcomp = false;
                    
                    //CONDICIONALES QUE EVALUAN CUANDO SE DESEA CONSUMIR LA M-POTION POR PRIMERA Y LAS DEMAS VECES
                    if(caso == 0){
                        int existencia= getcantidadMPPotion();
                    
                        if(existencia >0){
                            determiAccion = 1;
                            consumirObjeto(3);
                            System.out.println(VERDE + "\n\'Una M-Potion para empezar no viene mal\'"+RESET);
                            prueba = entrada.nextLine();
                        }
                        else{
                            determiAccion = 0;
                            System.out.println(AMARILLO + "\n\'No tienes ninguna M-Potion Guerrero\'"+RESET);
                            prueba = entrada.nextLine();
                            confirmarcomp = true;
                        }   
                    }
                    else if(caso == 3){
                        int existencia= getcantidadMPPotion();
                    
                         if(existencia >0){
                            determiAccion = 1; 
                            consumirObjeto(3);
                            cuadroDialogos(3,0, enemigoP);
                        }
                        else{
                            determiAccion = 0;
                            System.out.println(ROJO + "\n\'No posees este objeto Guerrero\'"+RESET);
                            confirmarcomp = true;
                        }
                    }
                    
                }
                else if(decicionob.toLowerCase().replace(" ", "").compareTo("s")== 0 || decicionob.toLowerCase().replace(" ","").compareTo("salir")== 0 || decicionob.toLowerCase().replace(" ", "").compareTo("cancelar")== 0 || decicionob.toLowerCase().replace(" ","").compareTo("no")== 0 || decicionob.toLowerCase().replace(" ","").compareTo("n")== 0 || decicionob.toLowerCase().replace(" ","").compareTo("4")== 0 || decicionob.toLowerCase().replace(" ","").compareTo("4.")== 0 ){
                    determiAccion = 0;
                    break;
                }
                
                
            }while (confirmarcomp == true);
        }
        else if(accionh.toLowerCase().replace(" ", "").compareTo("4")== 0 || accionh.toLowerCase().replace(" ", "").compareTo("4.")== 0 || accionh.toLowerCase().replace(" ", "").compareTo("tengomiedo")== 0){
            System.out.println(CELESTE +"\n\n--------------------------------------------------------------------------" +RESET);
            String decidir;
            boolean confirmacion = true;
            do {
                System.out.println(MORADO + "\nSeguro que quieres huir?[Si/No]"+RESET);
                decidir = entrada.nextLine();
                if(decidir.toLowerCase().replace(" ", "").compareTo("si")== 0 ||decidir.toLowerCase().replace(" ", "").compareTo("s")== 0||decidir.toLowerCase().replace(" ", "").compareTo("salir")== 0){
                   determiAccion = 1;
                   confirmacion=false;
                   
                   //Condicional para poder evaluar que respuesta se ha determinado junto a un ciclo infinito
                
                   if(caso == 0){
                       limpiarConsola();
                       System.out.println(CELESTE +"\n\n--------------------------------------------------------------------------" +RESET);
                        boolean determinar = personaje.setHuida();
                        if(determinar == true){
                    
                            huidasalida =1; 
                            System.out.println(VERDE + "\n\'Una huida temprana es una victoria!\'"+RESET);
                            pausas = entrada.nextLine();
                    
                        }
                        else if(determinar == false){
                            System.out.println(ROJO +"\n\'Dinero insuficiente para escapar\'"+RESET);
                            System.out.println(VERDE + "\nEs muy temprano para huir Guerrero\n"+RESET);
                            pausas = entrada.nextLine();
                        }
                    }   
                else if(caso == 3){
                    limpiarConsola();
                    System.out.println(CELESTE +"\n\n--------------------------------------------------------------------------" +RESET);
                    //Cuadros de dialogo en cualquier momento de la partida 
                boolean determinar = personaje.setHuida();
                    if(determinar == true){      
                        huidasalida =1;
                        cuadroDialogos(4,0, enemigoP);
                    }
                    else if(determinar == false){
                        System.out.println(ROJO + "\n\'Dinero insuficiente para escapar\'" +RESET);
                        System.out.println(VERDE + "\nTendras que pelear Guerrero!!\n"+RESET);
                        pausas = entrada.nextLine();
                    }
             
                }
            }
            else if(decidir.toLowerCase().replace(" ", "").compareTo("no")== 0 ||decidir.toLowerCase().replace(" ", "").compareTo("n")== 0){
                limpiarConsola();
                System.out.println(CELESTE +"\n\n--------------------------------------------------------------------------" +RESET);
                determiAccion = 1;
                System.out.println(VERDE + "\nA pelear se ha dicho guerrero!!!\n"+RESET);
                pausas= entrada.nextLine();
                confirmacion =false;
            }
                
            } while (confirmacion == true);
         
        }
        return determiAccion;
    }
    
    //METODO QUE MUESTRA LOS DIALOGOS QUE SALDRAN CADA VEZ QUE EL ENEMIGO O EL PERSONAJE INTERACTUEN DURANTE LA BATALLA
    
    /*Cada vez que se llame al metodo 
        1. se genera un numero random que se evalua
        2. Se evalua cada numero generado dentro de cada posibilidad existe un dialogo para brindar variedad en los dialogos
    */
    public static void cuadroDialogos(int tdialogo, int jugador, String enemigoAC){
        String pausas; 
        Random randomR = new Random();
        int Jcomienzo =randomR.nextInt((7-1)+1)+ 1;
        
       switch (jugador){
           case 0:
               if(tdialogo ==1){
                   
                   switch (Jcomienzo) {
                       case 1:
                           System.out.println(VERDE +"\n\'No podras contra mi "+ enemigoAC + "!!!\'"+RESET);
                           break;
                       case 2:
                           System.out.println(VERDE +"\n\'Jaja... Eso es todo lo que tienes?\'"+RESET);
                           break;
                       case 3:
                           System.out.println(VERDE +"\n\'Como es que resistes tanto?\'"+RESET);
                           break;
                       case 4:
                           System.out.println(VERDE +"\n\'Yo sere quien ponga fin a tu reinado de maldad\'"+RESET);
                           break;
                       case 5:
                           System.out.println(VERDE +"\n\'NO ME RENDIRE. Debo proteger a la humanidad\'"+RESET);
                           break;
                       case 6:
                           System.out.println(VERDE +"\n\'Te aniquilare " + enemigoAC +"\'!!!"+RESET);
                           break;
                       case 7:
                           System.out.println(VERDE +"\n\'Nadie se resiste al poder de mis ataques\'"+RESET);
                           break;
                   }
               }
               else if(tdialogo ==2){
                   switch (Jcomienzo) {
                       case 1:
                           System.out.println(VERDE +"\n\'Te voy a aniquilar "+ enemigoAC + "!!!\'"+RESET);
                           break;
                           
                       case 2:
                           System.out.println(VERDE +"\n\'Un poco mas de vida no viene mal\'"+RESET);
                           break;
                       case 3:
                           System.out.println(VERDE +"\n\'Era lo que me faltaba para aniquilarte\'"+RESET);
                           break;
                       case 4:
                           System.out.println(VERDE +"\n\'Esta vez no tendre piedad contra ti\'"+RESET);
                           break;
                       case 5:
                           System.out.println(VERDE +"\n\'Ven aca y pelea "+enemigoAC+"!!!\'"+RESET);
                           break;
                       case 6:
                           System.out.println(VERDE +"\n\'De seguro no hara falta mas para aniquilarte\'"+RESET);
                           break;
                       case 7:
                           System.out.println(VERDE +"\n\'Necesitaras mas que un ataque para vencerme\'"+RESET);
                           break;
                   }   
               }
               else if(tdialogo ==3){
                   switch (Jcomienzo) {
                       case 1:
                           System.out.println(VERDE +"\n\'Una pocion para poder acabar contigo "+ enemigoAC + "!!!\'"+RESET);
                           break;
                       case 2:
                           System.out.println(VERDE +"\n\'Siento como el poder corre por mis venas\'"+RESET);
                           break;
                       case 3:
                           System.out.println(VERDE +"\n\'No te confies. Esta vez no me contendre!!!\'"+RESET);
                           break;
                       case 4:
                           System.out.println(VERDE +"\n\'Con esto suplicaras por tu vida\'"+RESET);
                           break;
                       case 5:
                           System.out.println(VERDE +"\n\'Te faltara mas que eso para derrotarme\'"+RESET);
                           break;
                       case 6:
                           System.out.println(VERDE +"\n\'No puedes acabar tan facil conmigo " + enemigoAC +"\'!!!"+RESET);
                           break;
                       case 7:
                           System.out.println(VERDE +"\n\'Elixir que devuelve la vida. Estas acabado!!!\'"+RESET);
                           break;
                   }
               }
               else if(tdialogo ==4){
                   switch (Jcomienzo) {
                       case 1:
                           System.out.println(VERDE +"\n" + "\'Fiu!...Escapaste de\' "+ enemigoAC+RESET);
                           break;       
                       case 2:
                           System.out.println(VERDE +"\n\'Es mejor recuperarse antes de pelear\'"+RESET);
                           break;
                       case 3:
                           System.out.println(VERDE +"\n\'A la proxima te derrotare!\'"+RESET);
                           break;
                       case 4:
                           System.out.println(VERDE +"\n\'Es una huida estrategica\'"+RESET);
                           break;
                       case 5:
                           System.out.println(VERDE +"\n\'Unos le llaman escapar. Otros le llaman retirada estrategica\'"+RESET);
                           break;
                       case 6:
                           System.out.println(VERDE +"\n\'Debo recuperarme. Pronto acabare contigo\'"+RESET);
                           break;
                       case 7:
                           System.out.println(VERDE +"\n\'Eres muy debil para un gran Guerrero...\'"+RESET);
                           break;
                   }
               }
               break;
               
           case 1:
               if(tdialogo ==0){
                   
                   switch (Jcomienzo) {
                       case 1:
                           System.out.println(VERDE +"\n\'" + enemigoAC+" te ha atacado\'"+RESET);
                           break;
                           
                       case 2:
                           System.out.println(VERDE +"\n\'AUH!. Creo que eso si dolio\'"+RESET);
                           break;
                       case 3:
                           System.out.println(VERDE +"\n\'Acabare contigo Guerrero\'"+RESET);
                           break;
                       case 4:
                           System.out.println(VERDE +"\n\'No podras vencerme!!\'"+RESET);
                           break;
                       case 5:
                           System.out.println(VERDE +"\n\'RINDETE Guerrero. No eres rival para mi\'"+RESET);
                           break;
                       case 6:
                           System.out.println(VERDE +"\n\'Jaja...Estas acabado Guerrero\'"+RESET);
                           break;
                       case 7:
                           System.out.println(VERDE +"\n\'No te dejare vivir\'"+RESET);
                           break;
                   }
                       
               }
               break;
       }
       pausas = entrada.nextLine();
    }
    
    //METODO QUE OPERA PARA PODER GENERAR EL MENU DE OBJETOS QUE POSEE EL PERSONAJE 
    
    public static void objetosJugador(){
        int cpoti = 0;
        int chipoti = 0;
        int cmpoti = 0;
        
        if(Tienda.getcantidaddOBJ() != 0){
         for (int i = 0; i < Tienda.getcantidaddOBJ(); i++){
                if(articulos[i].getNombP().compareTo("Potion") == 0){
                    cpoti++;
                }
                if(articulos[i].getNombP().compareTo("Hi-Potion") == 0){
                    chipoti++;
                }   
                if(articulos[i].getNombP().compareTo("M-Potion") == 0){
                    cmpoti++;
                }
            }   
        }
        
        
        System.out.println(AZUL +"Objeto"+RESET+"          "+AMARILLO+"Cantidad\n" +RESET);
        System.out.println(CELESTE +"1. Potion         " + cpoti +RESET);
        System.out.println(CELESTE +"2. Hi-Potion      " + chipoti +RESET);
        System.out.println(CELESTE +"3. M-Potion       " + cmpoti +RESET);
        System.out.println(ROJO +"4. Salir "+RESET);
    }
    
    //SUBMETODOS QUE AYUDAN A OBTENER LA CANTIDAD DEL OBJETO (NO APROPIADOS, PERO ES UN MEJOR CONTROL PARA ASEGURAR CANTIDAD)
    public static int getcantidadPotion(){
        int cantidad = 0;
        int cpoti = 0;
        if(Tienda.getcantidaddOBJ() != 0){
            for (int i = 0; i < Tienda.getcantidaddOBJ(); i++){
                if(articulos[i].getNombP().compareTo("Potion") == 0){
                    cpoti++;
                }
            
            }  
        }
        
        cantidad= cpoti;
        return cantidad;
    }
    public static int getcantidadHIPotion(){
        int cantidad = 0;
        int chipoti = 0;
        if(Tienda.getcantidaddOBJ() != 0){
            for (int i = 0; i < Tienda.getcantidaddOBJ(); i++){
                if(articulos[i].getNombP().compareTo("Hi-Potion") == 0){
                    chipoti++;
                }
            
            }  
        }
        cantidad= chipoti;
        return cantidad;
    }
    public static int getcantidadMPPotion(){
        int cantidad = 0;
        int mpoti = 0;
        if(Tienda.getcantidaddOBJ() != 0){
            for (int i = 0; i < Tienda.getcantidaddOBJ(); i++){
                if(articulos[i].getNombP().compareTo("M-Potion") == 0){
                    mpoti++;
                }
            
            }  
        }
        cantidad= mpoti;
        return cantidad;
    }
    //FIN DE LOS SUBMETODOS PARA SABER CANTIDAD
    
    //METODOS PARA ESTABLECER EL CONSUMO DE OBJETOS DE CUALQUIER CANTIDAD
    public static void consumirObjeto(int tipo){
        int tipocura = 0;
        
        //CONDICIONAL QUE EVALUA EL TIPO DE CURACION QUE SE LE AGREGARA AL JUGADOR
        if(tipo == 1 || tipo == 2){
            //Ciclo que busca el tipo de pocion que se va a consumir 
            for (int i = 0; i < Tienda.getcantidaddOBJ(); i++) {
                if(articulos[i].getUsoPocion() == tipo){
                    tipocura = articulos[i].getCuracion();
                    articulos[i] = null;
                    break;
                }
            }
            //Crea un arreglo auxiliar que almacena la cantidad de objetos tras consumir uno en cualquier posicion
            Tienda arrayaux [] = new Tienda[Tienda.getcantidaddOBJ()-1];
            int j = 0;
            for (int i = 0; i < Tienda.getcantidaddOBJ(); i++) {
                if(articulos[i] != null){
                    arrayaux[j] = articulos[i];//Ingresa los datos al arreglo auxiliar para llevar los datos 
                    j++; 
                }
                
            }
            
            //Ciclo que limpia todos los espacios ocupados del arreglo 
            for (int i = 0; i < Tienda.getcantidaddOBJ(); i++) {
                    articulos[i]= null;   
            }
            
            Tienda.setConsumo();//Resta el indice nuevo que tiene el arreglo, es decir la cantidad de objetos en posecion
            
            //Vuelve a llenar el arreglo con la cantidad de objetos actuales 
            for (int i = 0; i < Tienda.getcantidaddOBJ(); i++) {
                    articulos[i]= arrayaux[i];   
            }
            
            
            int vidaR = personaje.setCuracion(tipocura);
            personaje.setCompras();
            personaje.setConsumirOBJ(1, vidaR);
        }
        if(tipo == 3 ){//CONDICIONAL QUE EVALUA CUANDO SE VA A RECUPERAR EL MANA DEL JUGADOR
            
            //Ciclo que busca el tipo de pocion que se va a consumir 
            for (int i = 0; i < Tienda.getcantidaddOBJ(); i++) {
                if(articulos[i].getUsoPocion() == tipo){
                    tipocura = articulos[i].getManaREC();
                    articulos[i] = null;
                    break;
                }
            }
            
            //Crea un arreglo auxiliar que almacena la cantidad de objetos tras consumir uno en cualquier posicion
            Tienda arrayaux [] = new Tienda[Tienda.getcantidaddOBJ()-1];
            int j = 0;
            for (int i = 0; i < Tienda.getcantidaddOBJ(); i++) {
                if(articulos[i] != null){
                    arrayaux[j] = articulos[i];//Ingresa los datos al arreglo auxiliar para llevar los datos 
                    j++; 
                }
                
            }
            //Ciclo que limpia todos los espacios ocupados del arreglo 
            for (int i = 0; i < Tienda.getcantidaddOBJ(); i++) {
                    articulos[i]= null;   
            }
            
            Tienda.setConsumo();//Resta el indice nuevo que tiene el arreglo, es decir la cantidad de objetos en posecion
            
            //Vuelve a llenar el arreglo con la cantidad de objetos actuales 
            for (int i = 0; i < Tienda.getcantidaddOBJ(); i++) {
                    articulos[i]= arrayaux[i];   
            }
            
            
            int vidaR = personaje.setRmana(tipocura);
            personaje.setCompras();
            personaje.setConsumirOBJ(2, vidaR);
        }
        
    }
    //FIN METODO
    
    //METODO QUE MANEJA LOS CUADROS DE DIALOGOS ALEATORIOS CADA VEZ QUE GANE EL JUGADOR
    public static void cuadroDialogosFINBATALLA(int situacion, String enemigoAC1){
        String pausas; 
        Random randomR = new Random();
        int DiaVIC =randomR.nextInt((7-1)+1)+ 1;
        
        if(situacion == 1){
            switch (DiaVIC) {
                       case 1:
                           System.out.println(VERDE +"\nGanaste Guerrero!!\n\'Has derrotado a "+ enemigoAC1 + "\'"+RESET);
                           break;
                       case 2:
                           System.out.println(VERDE +"\nVICTORIA!!\n\'Has acabado con la amenaza\'"+RESET);
                           break;
                       case 3:
                           System.out.println(VERDE +"\nNadie puede derrotarme!\n\'Fuiste buen rival. Pero... Perdiste\'"+RESET);
                           break;
                       case 4:
                           System.out.println(VERDE +"\nFue divertido...\n\'Lastima que no viviste para contarlo\'"+RESET);
                           break;
                       case 5:
                           System.out.println(VERDE +"\nUna amenaza menos\n\'Ya no aterrorizaras a la humanidad\'"+RESET);
                           break;
                       case 6:
                           System.out.println(VERDE +"\nSe acabo " + enemigoAC1 +"\n\'Los malos siempre seran juzgados por mi!!\'"+RESET);
                           break;
                       case 7:
                           System.out.println(VERDE +"\nHas vencido a la amenaza\n\'No eres rival para mi "+ enemigoAC1+ "\'"+RESET);
                           break;
            }    
        }
        else if(situacion == 2){
           switch (DiaVIC) {
                       case 1:
                           System.out.println(VERDE +"\nHas perdido Guerrero\n\'"+enemigoAC1 + " te ha derrotado\'"+RESET);
                           break;
                       case 2:
                           System.out.println(VERDE +"\nES EL FIN!!!\n\'La humanidad ha perdido a un Guerrero\'"+RESET);
                           break;
                       case 3:
                           System.out.println(VERDE +"\nEL MAL HA TRIUNFADO!!\n\'Ha caido el Guerrero Legendario\'"+RESET);
                           break;
                       case 4:
                           System.out.println(VERDE +"\nLA GRAN LEYENDA HA CAIDO!!\n\'El mundo fue sometido bajo el imperio del mal\'"+RESET);
                           break;
                       case 5:
                           System.out.println(VERDE +"\nEL MUNDO ESTA ACABADO!!\n\'Los enemigos han dominado el mundo\'"+RESET);
                           break;
                       case 6:
                           System.out.println(VERDE +"\nJaja... No eres rival para " + enemigoAC1+"!!" +"\n\'Mi imperio de maldad ha comenzado\'"+RESET);
                           break;
                       case 7:
                           System.out.println(VERDE +"\nUN GUERRERO HA CAIDO!!\n\'Fue derrotado en la pelea contra "+ enemigoAC1+ "\'"+RESET);
                           break;
            } 
        }
        pausas = entrada.nextLine();
    }
    
    //ULTIMO METODO 
    public static void inventarioObj(){
        if(personaje.getArticulos() >0){
            int cpoti = 0;
            int chipoti = 0;
            int cmpoti = 0;
        
            
            for (int i = 0; i < Tienda.getcantidaddOBJ(); i++){
                if(articulos[i].getNombP().compareTo("Potion") == 0){
                    cpoti++;
                }
                if(articulos[i].getNombP().compareTo("Hi-Potion") == 0){
                    chipoti++;
                }   
                if(articulos[i].getNombP().compareTo("M-Potion") == 0){
                    cmpoti++;
                }
            }
        
            System.out.println(CELESTE +"                            Potion:" + cpoti +RESET);
            System.out.println(CELESTE +"                            Hi-Potion:" + chipoti +RESET);
            System.out.println(CELESTE +"                            M-Potion:" + cmpoti +RESET);    
        }    
    }
}
