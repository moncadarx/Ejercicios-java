
package Ifelse;


public class ejercicio1 {
    
    public int piso =0;

    public ejercicio1(int dato_piso) {
      this.piso=dato_piso;
    }

    public int getPiso() {
        return piso;
    }

    public void setPiso(int piso) {
        this.piso= piso;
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
