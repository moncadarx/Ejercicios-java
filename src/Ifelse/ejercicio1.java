
package Ifelse;


public class ejercicio1 {
    
    public int piso =0;

    public ejercicio1(int dato_piso) {
      this.piso=dato_piso;
    }

    public int getPisoair() {
        return piso;
    }

    public void setPisoair(int pisoair) {
        this.piso= pisoair;
    }
    
    public void verificar_piso(){
        if(this.piso>10){
            System.out.println("No existe ese piso, inserte piso valido (1-10)");
        }
        else{
            System.out.println("En camino al piso "+this.piso);
        }
    }

   
    
}
