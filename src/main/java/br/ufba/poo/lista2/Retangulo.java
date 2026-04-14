package br.ufba.poo.lista2;

public class Retangulo {

    private double x;
    private double y;
    private double largura;
    private double altura;




    public Retangulo(double x, double y, double largura, double altura){
        this.x = x;
        this.y = y;
        this.largura = largura;
        this.altura = altura;
    }

    public Retangulo(Ponto ponto, Dimensao dimensao){
        this(ponto.getX(), ponto.getY(), dimensao.getLargura(), dimensao.getAltura());
    }

    public double getX(){
        return this.x;
    }
    public double getY(){
        return this.y;
    }
    public double getLargura(){
        return this.largura;
    }
    public double getAltura(){
        return this.altura;
    }

    public Ponto getOrigem(){
        return new Ponto(this.x, this.y);
    }
    public Dimensao getDimensao(){
        return new Dimensao(this.largura, this.altura);
    }
    public double getPerimetro(){
        return 2*largura + 2*altura;
    }
    public double getArea() {
        return this.largura * this.altura;
    }

    public boolean equals(Retangulo r) {
        return this.x == r.x && this.y == r.y && this.altura == r.altura && this.largura == r.largura;
    }

    public boolean equivalente(Retangulo r) {
        return this.getArea() == r.getArea();
    }

    public String toString() {
        Ponto p = this.getOrigem();
        Dimensao d = this.getDimensao();
        return p + " " + d;
    }

    public static void main(String[] args) {
        Retangulo r = new Retangulo(1, 2, 3, 4);

        System.out.println(r.getDimensao());
        System.out.println(new Dimensao(3, 4));

    }
}


