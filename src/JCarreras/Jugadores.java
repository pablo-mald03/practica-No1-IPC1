/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package JCarreras;

/**
 *
 * @author pablo
 */

import static JuegoRPG.Centro_de_Juegos.*;
import java.awt.Graphics;

public class Jugadores {
    
    private String nombre;
    private int racha;
    private int casillas;
    private String pistaJ [];
    private int posicionant; 
    //Variable que almacena el punteo con el que gano el jugador 
    private int punteoganador; 
    

    public Jugadores(String nombre, int racha, int casillas) {
        this.nombre = nombre;
        this.racha = racha;
        this.casillas = casillas; 
        this.posicionant= 0; 
        this.punteoganador = 0;
    }
    
    //Metodos get para poder obtener los datos almacenados en cada jugador (instancia)
    public String getNombre(){
        return this.nombre;
    }
    
    public int getRacha(){
        return this.racha;
    }
    
    public int getCasillas(){
        return this.casillas;
    }
    
    //Metodo que determina el punteo con el que gano el jugador (el mayor punteo) 
    public int getPunteoGan(){
        return this.punteoganador; 
    }
    
    public void setPunteoGan(int punteo){
        this.punteoganador = punteo; 
    }
    
    //Metodos set para poder acualizar la racha y casillas que ha avanzado el jugador 
    
    public void setRacha(){
        this.racha+=1;
    }
    //metodo que obtiene la posicion del vehiculo
    public int getPosicionAnterior(){
        return this.posicionant; 
    }
    
    //Metodo que actualiza la posicion del vehiculo
    public void setPosicionAnterior(int posicionN){
        this.posicionant += posicionN;
        if(this.posicionant >= (getLongitudP()-1)){
            this.posicionant = (getLongitudP()-1);
        } 
    }
        
    //Metodo que maneja el recorrido del automovil del jugador
    public void setPista(int tama){
        this.pistaJ = new String[tama];
        for (int i = 0; i < this.pistaJ.length; i++) {
            this.pistaJ[i] = "-"; 
        }
    }
    
    //Metodo que devuelve la longitud de recorrido 
    public int getLongitudP(){
        return this.pistaJ.length;
    }
    
    public void setCasillas(int casillasav){
        this.casillas += casillasav;
        if(this.casillas >= getLongitudP()){
            this.casillas = getLongitudP(); 
        }
    }
    
  
    
    //Metodo que establece la cantidad de casillas avanzadas Graficamente
    public void setAvanzarArreglo(int posicionAC){
        int posicionMeta = 0; 
        if(getPosicionAnterior() == 0){
            this.pistaJ[getPosicionAnterior()] = "-";
            this.pistaJ[((getPosicionAnterior() + posicionAC) -1)] = ROJO +"#" + RESET;
            setPosicionAnterior((posicionAC-1));
        }
        else{
            this.pistaJ[getPosicionAnterior()] = "-";
            if((getPosicionAnterior() + posicionAC) >= (getLongitudP()-1)){
                posicionMeta = (getLongitudP() - 1);
                
                setPunteoGan(((getPosicionAnterior() + 1)+posicionAC));
                System.out.println(((getPosicionAnterior() + 1)+posicionAC));
                this.pistaJ[posicionMeta] = ROJO +"#" + RESET;
                setPosicionAnterior(posicionMeta -getPosicionAnterior());
            }
            else{
                this.pistaJ[((getPosicionAnterior() + posicionAC))] = ROJO +"#" + RESET;
                setPosicionAnterior((posicionAC));
            }
        }
         
        
        
        
        
    }
    
     //Metodo que muestra en pantalla la pista de cada jugador
    public String getRecorrido(){
        String pistaR="";
        
        if(getCasillas() < getLongitudP()){
            for (int i = 1; i < getLongitudP(); i++) {
            pistaR +=this.pistaJ[i]; 
            }
            pistaR+= VERDE+"|" +RESET;
        }
        else
        {
            for (int i = 0; i < getLongitudP(); i++) {
            pistaR +=this.pistaJ[i]; 
            }
        }
        return pistaR; 
    }
    
    //PENDIENTE
      //Metodo que muestra los datos en pantalla 
    public String getDatos(int condicion){
        String casos = ""; 
            if(getCasillas() < getLongitudP()){
              if(condicion == 0){
                    casos = "\n\n" + CELESTE+"Jugador: "+this.nombre + RESET + AMARILLO+"\nRecorrido: "+this.casillas+":" +getLongitudP()+ " metros" + RESET + "\n\n" +ROJO+"#" +RESET+ getRecorrido() + "\n";
                }else if(condicion == 1){
                    casos = "\n\n" + CELESTE+"Jugador: "+this.nombre + RESET + AMARILLO+"\nRecorrido: "+this.casillas+":" +getLongitudP()+ " metros" + RESET + "\n\n" +this.pistaJ[0]+getRecorrido() + "\n";
                }  
            }
            else if(getCasillas() >= getLongitudP() && getPunteoGan() == 0){
                casos = "\n\n" + CELESTE+"Jugador: "+this.nombre + RESET + AMARILLO+"\nRecorrido: "+getCasillas()+":" +getLongitudP()+ " metros" + RESET + "\n\n" +getRecorrido() + "\n";
            }
            else if(getCasillas() >= getLongitudP() && getPunteoGan() > 0){
                casos = "\n\n" + CELESTE+"Jugador: "+this.nombre + RESET + AMARILLO+"\nRecorrido: "+getPunteoGan()+":" +getLongitudP()+ " metros" + RESET + "\n\n" +getRecorrido() + "\n";
            }
            
        return casos;
    }
    
    //Metodo que hace  que se reestablezcan los atributos si se gana el juego 
    public void setReinicioPista(){
        this.pistaJ[getPosicionAnterior()] = "-";
        this.posicionant = 0;
        this.punteoganador = 0; 
        this.casillas = 0; 
    }
    
    //Metodos para establecer trampas y boosters
    public String getInidiceTR(int indice){
        int indicecorrecto = 0;
        
        if(indice >= getLongitudP() ){
            indicecorrecto = (getLongitudP() - 1);
        }
        else if(indice < 0){
            indicecorrecto = 0; 
        }
        else{
            indicecorrecto = indice; 
        }
        return this.pistaJ[indicecorrecto]; 
    }
    
    public void setInidiceTR(int indice, String caract){
        this.pistaJ[indice] = caract; 
    }
}
