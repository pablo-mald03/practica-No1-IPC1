/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Personajes;

import JuegoRPG.Centro_de_Juegos;
//Se importan todos los metodos estaticos que estan en la clase de centro de juegos
import static JuegoRPG.Centro_de_Juegos.*;

/**
 *
 * @author pablo
 */
public class Tienda {
    
    private String nombre;
    private int oro; 
    private int curacion; 
    private int uso;
    private int rmana;
    
    //Variable que permite medir la cantidad de espacios que estan usados por objetos adquiridos
    private static int contarreglo = 0;
    
    public Tienda(String nombre, int costo, int curacion, int usos, int mana) {
        this.nombre = nombre; 
        this.oro = costo;
        this.rmana = mana;
        this.curacion = curacion; //Metodo para obtener los datos de la cantidad de cada articulo comprado
        this.uso = usos; 
        
    }
    
    
    
    public static void MostrarArticulos(float totoro){
        Centro_de_Juegos.limpiarConsola();
        System.out.println(CELESTE +"--------------------------------------------------------------------------------"+RESET);
        System.out.println(AMARILLO+"\n                        Oro actual: " + totoro+RESET);       
        System.out.println("\n\n                      TIENDA DE ARTICULOS: ");
        System.out.println("\n"+"                "+CELESTE+"1. POTION: Cura 25 HP.........."+RESET+AMARILLO+"50 ORO"+RESET);
        System.out.println("                "+CELESTE+"2. HI-POTION: Cura 75 HP......"+RESET+AMARILLO+"100 ORO"+RESET);
        System.out.println("                "+CELESTE+"3. M-POTION: Recupera 10 MP...."+RESET+AMARILLO+"75 ORO"+RESET);
        System.out.println(ROJO+"                4. Salir [s/Salir]\n"+RESET);
        System.out.print(AMARILLO+"Cual desea comprar?: " +RESET);
        
    }      
    
    //METODO PARA DEVOLVER EL TIPO DE POCION QUE ES
    public String getNombP()
    {
        return this.nombre;
    }
    
    //Obtiene la cantidad de curacion que da la pocion
    public int getCuracion(){
        return this.curacion;
    }
    
    //Devuelve el tipo de pocion que es
    public int getUsoPocion(){
        return this.uso;
    }
    //obtiene la cantidad de mana que cura la pocion
    public int getManaREC(){
        return this.rmana;
    }
    
    //METODO QUE DEVUELVE LA CANTIDAD DE POCIONES QUE SE VAN COMPRANDO
    //MANEJA LOS INDICES PARA SABER CUANTOS OBJETOS HAY
    
    public static void setcantidaddOBJ(){
        contarreglo++;
    }
    
    public static int getcantidaddOBJ(){
        return contarreglo;
    }
    
    //Metodo que resta la cantidad de objetos en posecion del jugador 
    public static void setConsumo(){
        contarreglo--;
    }
    
    //Metodo que resta la cantidad de objetos en posecion del jugador 
    public static void reiniciarIndice(){
        contarreglo = 0; 
    }
    
}
