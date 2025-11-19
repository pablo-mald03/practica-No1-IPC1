/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Personajes;

/**
 *
 * @author pablo
 */
import static JuegoRPG.Centro_de_Juegos.*;
public abstract class Enemigo {
    
    protected int vidaE;
    protected int ataque;
    
    public Enemigo (int vida, int ataque)
    {
        this.vidaE = vida;
        this.ataque = ataque;
        
    }

    //Metodos de herencia abstractos
    public abstract int getINFAtaqueR(int nivelp);
    
    public abstract String getNombre();

    //Metodos para obtener los datos del personaje
    public int getVidaE(){
        return this.vidaE;
    }

    public int getAtaque(){
        return this.ataque;
    }
    
    public String getDatos(){
        return ROJO+"\nHP: " + this.vidaE+RESET;
        
    }
    
    public abstract void setAtacarAlEne(int ataque1);
    public abstract void setTRESETVIDA();
}
