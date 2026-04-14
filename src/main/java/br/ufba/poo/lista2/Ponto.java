package br.ufba.poo.lista2;

public class Ponto {

    private double x;
    private double y;

    public Ponto(double x, double  y){
        this.x = x;
        this.y = y;
    }
    public boolean equals(Object obj){
        Ponto p = (Ponto)obj;
        return p.x == this.x && p.y == this.y;
    }
    public double getX(){
        return this.x;
    }
    public double getY(){
        return this.y;
    }
    public String toString() {
        return "("+this.x+","+this.y+")";
    }
}

