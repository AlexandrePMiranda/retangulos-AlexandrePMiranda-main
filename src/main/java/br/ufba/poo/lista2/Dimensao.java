package br.ufba.poo.lista2;

public class Dimensao {

    private double largura;
    private double altura;

    public Dimensao(double largura, double altura){
        this.largura = largura;
        this.altura = altura;
    }
    public boolean equals(Object obj){
        Dimensao d = (Dimensao)obj;
        return d.largura == this.largura && d.altura == this.altura;  
    }
    public double getLargura(){
        return this.largura;
    }
    public double getAltura(){
        return this.altura;
    }
    public String toString() {
        return "l:"+this.largura+" - "+"a:"+this.altura;
    }
}

