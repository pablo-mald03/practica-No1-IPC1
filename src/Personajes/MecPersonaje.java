
package Personajes;

/**
 *
 * @author pablo
 */
import static JuegoRPG.Centro_de_Juegos.*;
import java.util.Random;
public class MecPersonaje extends Jugador{ //La clase que manejara las mecanicas es una subclase de la clase jugador
    
    //Declaracion de atributos en juego
    private float experiencia; 
    private int nivel;
    private float oro;
    private int monstros;
    private int articulos;
    private int consumart;
    private float exptotal;
    private float orototal;
    
    public MecPersonaje(String nombre, int vida, int mana, float exp, int nv, float oro,int art){
        super(nombre, (vida*(nv+1)), (mana*(nv+1)));
        this.experiencia = exp; 
        this.oro = oro;
        this.nivel = nv; 
        this.articulos = art;
        this.monstros = 0;
        this.exptotal = 0f;
        this.orototal = 0f;
        this.consumart = 0;
    }
    
    //Metodo para obtener la cantidad de mounstros asesinados
    public int getMonstros(){
        return monstros; 
    }
    
    //Metodo para obtener el oro del personaje
    public float getOro(){
        return this.oro;
    }
    
    //Metodo que muestra la cantidad de articulos
    public int getArticulos(){
        return  this.articulos;
    }
    
    //Metodo que suma los enemigos exterminados
    public void setEnemigosAn(){
        this.monstros++;
    }
    
    
    @Override
    public String getDatos(){//Muestra los datos del personaje
        String cArticulos;
        if(getArticulos() == 0){
            cArticulos = "Ninguno";
        }
        else{
            cArticulos = String.valueOf( getArticulos());
        }
        return super.getDatos()+"\n"+"                         "+AMARILLO+"Oro: "+this.oro +RESET+"\n"+"                         "+AZUL+"EXP: " + this.experiencia + RESET+"\n"+"                         "+"Nivel: " + this.nivel + "\n"+"                         "+MORADO+"Monstruos vencidos: " + this.monstros + RESET+"\n"+"                         "+VERDE+"Articulos: " + cArticulos+RESET;
    }
    
    //Suma los articulos adquiridos del personaje
    @Override
    public void setArticulos(){
        this.articulos++; 
    }
    
    //Metodo que se utiliza para consumir el oro
    public void setOro(float SHoro){
        this.oro -= SHoro;
    }
    
    
    //Metodo to deal damage al jugador hasta matarlo o modificarlo (Teclado en ingles)
    public void damagePersonaje(int quitarvida){
        this.vida -=quitarvida;
        if(getVida() < 0){
            this.vida = 0;
        }
    }
    
    //Metodo para hacer perder mana al personaje o cuando la consume en alguna accion
    public void loseMana(int quitarmana){
        this.mana -=quitarmana;
        if(getMana() < 0){
            this.mana = 0;
        }
    }
    
    
    //Metodos para el manejo de la experiencia obtenida y consumida
    public float getExperiencia(){
        return this.experiencia;
    }
    
    
    //METODOS DE BETA 
    public void setExperienciaBETA(float obtexp){
        this.experiencia += obtexp;
    }
    
    public void setExperienciaDis(float obtexp){
        this.experiencia = obtexp;
    }
    public void setOROBETA(float oronuevo){
        this.oro = oronuevo;
    }
    
    //FIN METODOS DE BETA
    
    
    //METODO PARA AUMENTAR EL NIVEL
    public void setAuNivel(int nivelAu){
        this.nivel += nivelAu;
    }   
    
    //METODO para MOSTRAR EL NIVEL DEL JUGADOR
    public int getNivelP(){
        return this.nivel;
    }
    
    
    //Metodo para poder incrementar las stats
    public int getmaspoder(){//Metodo que permite mostrar las stats del jugador
        int Vretorno = 0;
        float expperder = this.getExperiencia();
        int cantidadniveles= (int)expperder/100;
        
        float menosexp = expperder%100;
        
        if(expperder> 0){
            if(cantidadniveles > 0)
            {
                Vretorno = 1;
                this.setAuNivel(cantidadniveles);
                this.setExperienciaDis(menosexp);
                setNivelVidamax(cantidadniveles);
                setNivelManamax(cantidadniveles);
            }
            else if(cantidadniveles == 0)
            {
                Vretorno = 2;
            }
            
        }
        else
        {
            Vretorno = 3;
        }
        
        return Vretorno;
    }
    
    
    //MENU DE JUEGO DEL PERSONAJE
    public void getMenuCombate()
    {
        System.out.println(CELESTE+"\nInventario:"+RESET);
        System.out.println(MORADO+"1. Atacar"+RESET+"       "+ROJO+"2. Curar"+RESET);
        System.out.println(AZUL+"3. Objeto"+RESET+"       "+VERDE+"4. Tengo miedo"+RESET);
        System.out.print(AMARILLO+"Accion: "+RESET);
                
    }
    
    //MECANICAS DE GAMEPLAY 
    public int setAtaqueJ (){//Metodo que permite atacar al personaje en base a su nivel
        Random random = new Random();
        int damageinf = 0;
        int nivelaux = getNivelP();
        int numeror;
        
        numeror = random.nextInt((20-10)+1)+ 10;//Formula de ataque del personaje 
        
        damageinf = (nivelaux +1) + numeror;
        return damageinf;
    }
    
    //Mecanica de curacion
    public int setCurarPersonaje(){
        int accion =0;
        if(getMana() > 0)
        {
            loseMana(1);
            Random randomvi = new Random();
            int nivelp1 = getNivelP();
            int numeroran;
            int vidacurada =0;
        
            numeroran = randomvi.nextInt((25-15)+1)+ 15; //formula establecida para poder curar al personaje (tanto pocion como por mana)
        
            vidacurada = ((nivelp1 + 1)*5) + numeroran;
            int revida = setCuracion(vidacurada);
        
            System.out.println(VERDE+"\nTe has curado: "+RESET+ ROJO+ revida + "HP"+RESET);
            System.out.println(ROJO+"Vida: " + getVida() +":"+getVidaMAX()+RESET);
        }
        else
        {
            accion = 1;
            System.out.println(ROJO+"\n\'No tienes suficiente MP\'"+RESET);
        }
        return accion;
    }
    
    //Mecanica para huir de la batalla
    public boolean setHuida(){
        boolean salida = false;
        
        if(getOro() > 0f)
        {
            Random random = new Random();
            float oroactual = getOro();
            int nivelp1s = getNivelP();
            int numeroran;
            float oronuevo =0f;
            
            numeroran = random.nextInt((10-5)+1)+ 5; 
            
            oronuevo = (float)(nivelp1s * 2) + numeroran;//Formula para determinar la cantidad de oro a consumir
            
            float huir = oroactual-oronuevo;  
            if(huir >= 0f){
                setOro(oronuevo);
                salida = true;
            }
        }
        return salida;
    }
    
    //METODOS PARA GENERAR CONSUMO DE ARTICULOS Y RESTAR LOS ARTICULOS ACORDE A LA CANTIDAD DE USOS
    public void setCompras(){
        this.articulos-=1;
    }
    
    //METODOS QUE ESTABLECEN LO QUE SE CURO O OBJETO QUE CONSUMIO
    
    public void setConsumirOBJ(int tipo, int vida){
        if(tipo == 1)
        {
            System.out.println(VERDE+"\nTe has curado: " +RESET+ROJO+ vida + "HP"+RESET);
            System.out.println(ROJO+"HP: " + getVida() +":"+getVidaMAX() +RESET);
        }
        else if(tipo == 2)
        {
            System.out.println(VERDE+"\nSe han restablecido: " +RESET+AZUL+ vida + "MP"+RESET);
            System.out.println(AZUL+"MP: " + getMana()+":"+getManaMAX() +RESET);
        }
        
    }
   
    
    //MECANICAS CUANDO EL JUGADOR GANA LAS BATALLAS CONTRA LOS ENEMIGOS
    
    //METODO QUE HACE GANAR AL PERSONAJE EL ORO ALEATORIAMENTE GENERADO CUANDO DERROTA A UN ENEMIGO
    //METODO PARA GANAR ORO TRAS LA BATALLA
    public int setGanarORO(){
        int oroGenerado = 0;
        Random random = new Random();
        int Oroganado =random.nextInt((45-15)+1)+ 15;
        
    
        this.oro += Oroganado;
        oroGenerado = Oroganado;
        return oroGenerado; 
    }
    //METODO PARA GANAR EXPERIENCIA TRAS LA BATALLA
    public int setGanarEXPE(){
        int EXPobte = 0;
        Random random = new Random();
        int expganada =random.nextInt((30-20)+1)+ 20;
        this.experiencia += expganada;
        EXPobte = expganada;
        return EXPobte;
    }
    
    //METODO PARA DEFINIR CUANDO PIERDE EL PERSONAJE
    @Override
    public void finJuego(){
        this.nivel = 0;
        this.experiencia= 0f;
        this.articulos= 0;
        this.monstros = 0;
        this.oro = 0f;
        this.vida = 100*(0+1);
        this.mana = 10*(0+1);
        this.orototal = 0f;
        this.exptotal = 0f;
        this.consumart = 0;
        
    }
    
    //Metodos que devuelven las estadisticas de las partidas
    public float getExptotal(){
        return this.exptotal;
    }
    public float getOrototal(){
        return this.orototal;
    }
    public int getArticulostotal(){
        return this.consumart;
    }
    
    //METODOS QUE ACUMULARAN EL TOTAL DE CONSUMO DE ORO EXP Y ARTICULOS 
    public void setExptotal(float expobt){
        this.exptotal+=expobt;
    }
    public void setOrototal(float oroob){
        this.orototal+=oroob;
    }
    public void setArticulostotal(){
        this.consumart++;
    }
}
