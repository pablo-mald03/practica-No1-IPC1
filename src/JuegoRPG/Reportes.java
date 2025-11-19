/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package JuegoRPG;

import java.util.Scanner;

/**
 *
 * @author pablo
 */
//Importa los colores
import static JuegoRPG.Centro_de_Juegos.*;

public class Reportes {
        
    private int inicioJ1;
    private int inicioJ2;
    private int VperdidaRPG;
    private int VbatallaRPG;
    private int VCPUganado;
    private int VJugadorganado;
    static Scanner entrada = new Scanner(System.in); 

    public Reportes(int inicioJ1, int inicioJ2, int VperdidaRPG, int VbatallaRPG, int VCPUganado, int VJugadorganado) {
        this.inicioJ1 = inicioJ1;
        this.inicioJ2 = inicioJ2;
        this.VperdidaRPG = VperdidaRPG;
        this.VbatallaRPG = VbatallaRPG;
        this.VCPUganado = VCPUganado;
        this.VJugadorganado = VJugadorganado;
    }
    
    //lleva e conteo de inicio del juego RPG
    public void setInicioRPG(){
        this.inicioJ1++;
    }
    
    //lleva e conteo de inicio del juego de Carreras
    public void setInicioCarrera(){
        this.inicioJ2++;
    }
    
    //lleva e conteo de las veces que un jugador ha perdido una batalla
    public void setPerdidasRPG(){
        this.VperdidaRPG++;
    }
    
    //lleva e conteo de las veces que un jugador ha entrado a una batalla
    public void setBatallasRPG(){
        this.VbatallaRPG++;
    }
    
    //lleva e conteo de las veces que la computadora ha ganado una carrera
    public void setCarreraCPU(){
        this.VCPUganado++;
    }
    //lleva e conteo de las veces que un jugador ha ganado una carrera 
    public void setCarrerasjugador(){
        this.VJugadorganado++;
    }
    
    //METODOS PARA OBTENER LOS DATOS ALMACENADOS 

    public int getInicioJ1() {
        return this.inicioJ1;
    }

    public int getInicioJ2() {
        return this.inicioJ2;
    }

    public int getVperdidaRPG() {
        return this.VperdidaRPG;
    }

    public int getVbatallaRPG() {
        return this.VbatallaRPG;
    }

    public int getVCPUganado() {
        return this.VCPUganado;
    }

    public int getVJugadorganado() {
        return this.VJugadorganado;
    }
    
    //Metodo que muestra los repotres acerca de las acciones tomadas en los juegos 
    public void getReportes(){
        String pausa; 
        limpiarConsola();
        System.out.println(CELESTE +"================================================================================" + RESET);
        System.out.println(VERDE +"\n\n                     VECES QUE SE HAN INICIADO LOS JUEGOS:" +RESET);
        System.out.println(MORADO +"\n\n                 ->Veces que se ha iniciado \'El calabozo\' RPG: \n" +RESET);
        System.out.println( CELESTE+"                                  "+getInicioJ1() + " veces" + RESET);
        System.out.print(AMARILLO +"Continuar: ");
        pausa = entrada.nextLine();
        limpiarConsola();
        System.out.println(CELESTE +"================================================================================" + RESET);
        System.out.println(VERDE +"\n\n                     VECES QUE SE HAN INICIADO LOS JUEGOS:" +RESET);
        System.out.println(MORADO +"\n\n               ->Veces que se ha iniciado \'Carreritas\' Carreras: \n" +RESET);
        System.out.println( CELESTE+"                                  "+getInicioJ2() + " veces" + RESET);
        System.out.print(AMARILLO +"Continuar: "+RESET);
        pausa = entrada.nextLine();
        limpiarConsola();
        System.out.println(CELESTE +"================================================================================" + RESET);
        System.out.println(VERDE +"\n\n                 VECES QUE El JUGADOR HA PERIDOD UNA BATALLA:" +RESET);
        System.out.println(MORADO +"\n\n                   ->Batallas perdidas en \'El calabozo\' RPG: \n" +RESET);
        System.out.println( CELESTE+"                                  "+getVperdidaRPG()+ " veces" + RESET);
        System.out.print(AMARILLO +"Continuar: "+RESET);
        pausa = entrada.nextLine();
        limpiarConsola();
        System.out.println(CELESTE +"================================================================================" + RESET);
        System.out.println(VERDE +"\n\n                 VECES QUE El JUGADOR HA ENTRADO A UNA BATALLA:" +RESET);
        System.out.println(MORADO +"\n\n                  ->Batallas iniciadas en \'El calabozo\' RPG: \n" +RESET);
        System.out.println( CELESTE+"                                  "+getVbatallaRPG() + " veces" + RESET);
        System.out.print(AMARILLO +"Continuar: "+RESET);
        pausa = entrada.nextLine();
        limpiarConsola();
        System.out.println(CELESTE +"================================================================================" + RESET);
        System.out.println(VERDE +"\n\n                  VECES QUE LA CPU HA GANADO UNA CARRERA:" +RESET);
        System.out.println(MORADO +"\n\n                 ->Carreras ganadas por la CPU en \'Carreritas\': \n" +RESET);
        System.out.println( CELESTE+"                                  "+getVCPUganado()+ " veces" + RESET);
        System.out.print(AMARILLO +"Continuar: "+RESET);
        pausa = entrada.nextLine();
        limpiarConsola();
        System.out.println(CELESTE +"================================================================================" + RESET);
        System.out.println(VERDE +"\n\n                 VECES QUE UN JUGADOR HUMANO HA GANADO UNA CARRERA:" +RESET);
        System.out.println(MORADO +"\n\n                 ->Carreras ganadas por un humano en \'Carreritas\': \n" +RESET);
        System.out.println( CELESTE+"                                    "+getVJugadorganado() + " veces" + RESET);
        
        System.out.println(ROJO +"\n                                   1. Salir " +RESET);
        System.out.print(AMARILLO +"\n<-Salir: " +RESET);
        pausa = entrada.nextLine();
        //Regresa al menu principal para continuar jugando 
        menuSeleccion();
    }
   
}
