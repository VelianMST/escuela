package calculadora;

import calculadora.*;

public class clasesita1 {
    private int valor1;
    private int valor2;

    public int getValor1() {
        return valor1;
    }

    public void setValor1(int valor1) {
        this.valor1 = valor1;
    }

    public int getValor2() {
        return valor2;
    }

    public void setValor2(int valor2) {
        this.valor2 = valor2;
    }


    public float sumaa(){
    return ((float)valor1+valor2);
    }
    public float restaa(){
    return ((float)valor1-valor2);
    }
    public float multiplicaa(){
    return ((float)valor1*valor2);
    }
    public float dividee(){
    return ((float)valor1/valor2);
    }
}
