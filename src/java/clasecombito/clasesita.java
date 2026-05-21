package clasecombito;
public class clasesita {
  private int dato;
    private int dato2;

    public void setDato(int dato) {
        this.dato = dato;
    }


    public void setDato2(int dato2) {
        this.dato2 = dato2;
    }


    public int suma(){
    return dato+dato2;
    }
    public int resta(){
    return dato-dato2;
    }
    public int multiplica(){
    return dato*dato2;
    }
    public int divide(){
    return dato/dato2;
    }
}