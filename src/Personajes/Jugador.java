
package Personajes;

/**
 *
 * @author pablo
 */
//Se importan todos los metodos estaticos que estan en la clase de centro de juegos
import static JuegoRPG.Centro_de_Juegos.*;
public abstract class Jugador {
    
    private final String nombre; 
    protected int vida; 
    protected int mana;
    private int vidamax;
    private int manamax;
    
    public Jugador(String nombre, int vida, int mana)
    {   
      this.nombre = nombre;
      this.vida = vida;
      this.mana = mana; 
      this.vidamax = vida; 
      this.manamax = mana; 
      
    }
    
    public String getNombre(){
        return CELESTE+ "\n                           Guerrero: " + this.nombre + "\n"+RESET; 
    }
    
    //Obtener los datos intermedios de vida y mana
    public int getVida(){
        return this.vida; 
    }
    
    public int getMana(){
        return this.mana; 
    }
           
    
    
    //Metodos para establecer o aumentar mana y vida
    public void setVidaJ(int vida){
        this.vida += vida; 
    }
    public void setManaJ(int mana){
        this.mana += mana;
    }
    
    
    //Metodo para obtener datos del jugador
    public String getDatos(){
        return ROJO +"\n                         Vida: " + this.vida + "\n "+RESET+ AZUL+"                        "+"Mana: " + this.mana +RESET;
    }
    
    public abstract void finJuego(); 
    public abstract void setArticulos();
    public abstract float getOro();
    
    
    //Metodos para el manejo de la vida y mana maximo para reestablecerlos o analizar
    public int getVidaMAX(){
        return this.vidamax; 
    }
    
    public int getManaMAX(){
        return this.manamax; 
    }
    
    public void reestablecerVida(int vidanue){
        this.vida = vidanue;
    }
    public void reestablecerMana(int mananue){
        this.mana = mananue;
    }
    
  
    //Metodo para curar al personaje
    //METODOS NO EFECTIVOS PARA PODER CURAR AL PERSONAJE (FUCK)
    public int setCuracion(int vida1){
        int vidacuradap= 0;
        if(vida1 < (getVidaMAX()-getVida())){
            if((vida1 + getVida()) <= getVidaMAX()){
                setVidaJ(vida1);
                vidacuradap = vida1;
            }
        }
        else if((vida1 + getVida()) > getVidaMAX())
        {
            int curacion = getVidaMAX()-getVida() ; 
            setVidaJ(curacion); 
            vidacuradap = curacion;
        }
        return vidacuradap;
    }
    
    
    public int setRmana(int mana1){
        int manaRest =0;
        if(mana1 < (getManaMAX()-getMana())){
            if((mana1 + getMana()) <= getManaMAX()){
                setManaJ(mana1);
                manaRest = mana1;
            }
        }
        else if((mana1 + getMana()) > getManaMAX())
        {
            int mananueva = getManaMAX()-getMana(); 
            setManaJ(mananueva);
            manaRest = mananueva;
        }
        
        return manaRest;
    }
    
    //METODO PARA AUMENTAR LA VIDA AL MOMENTO DE SUBIR NIVEL
    public void setNivelVidamax(int nvida){
        this.vidamax = 100*(nvida +1);
    }
    
    public void setNivelManamax(int nmana){
        this.manamax = 10*(nmana +1);
    }
    
    
    //Metodo para mostrar los datos al momento de iniciar el juego
    
    public String getDatosINgame(){
        return CELESTE + "\nGuerrero " + this.nombre + RESET+ ROJO+ "\nHP: " + this.vida +":"+this.vidamax+RESET+ AZUL+"\nMP: " + this.mana+":"+this.manamax + RESET;
    }
    
    //Metodo para obtener el nombre del guerrero in game
    public String getNombreINGame(){
        return "\nGuerrero " + this.nombre; 
    }
}
