/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Personajes;

/**
 *
 * @author pablo
 */
import java.util.Random;
import static JuegoRPG.Centro_de_Juegos.*;
public class Darkwolf extends Enemigo {
    
    //Valor de vida de cada personaje
    private final String nombreE;
    protected String dificultad;
    
    public Darkwolf(int vidae, int ataque, String dificultad) {
        super(vidae, ataque);
        this.nombreE = "DARKWOLF";
        this.dificultad = dificultad;
        
        
    }
    
    //Metodos para obtener datos
    
    @Override
    public String getNombre(){
        return  this.nombreE;
    }
    
    //Metodos para atacar al enemigo
    
    @Override
    public int getINFAtaqueR(int nivelp){
        
        Random random = new Random();
        
        int numero = 0;
        int subataque = getAtaque();
        
        int limitesup = (subataque + nivelp) +10;
        
        //Generacion del numero random en el intervalo
        numero =random.nextInt((limitesup-(subataque+nivelp))+1) + (subataque+nivelp);
        
        return numero;
    }
    
    
    @Override
    //Metodo para mostrar los datos del enemigo
     public String getDatos(){
         return CELESTE+"\n"+this.nombreE+RESET + super.getDatos() + AMARILLO+"\nDificultad: " + this.dificultad + "\n" +RESET;
        
    }
     
     //Mecanicas para atacar al darkwolf
    @Override
    
     public void setAtacarAlEne(int ataque1){
         int vidan = getVidaE() - ataque1;
         this.vidaE =vidan;
         
         if(getVidaE() <0){
             this.vidaE =0;
         }
     }
    
     //Mecanicas para REESTABLECER LA VIDA DEL ENEMIGO CUANDO PIERDA
     
    @Override
     public void setTRESETVIDA(){
         this.vidaE = 100;
     }
}
