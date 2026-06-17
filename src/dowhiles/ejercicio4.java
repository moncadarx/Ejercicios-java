package dowhiles;

public class ejercicio4 {
    private double nota;

    public ejercicio4(double nota) {
        this.nota = nota;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }

  
    public String verificarNota() {
        if (nota >= 3.0) {
            return "Aprobado con " + nota;
        } else {
            return "Reprobado con " + nota;
        }
    }
}