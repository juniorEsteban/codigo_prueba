package edu.fet.poo.semana2;

public class Main {
  public static void main(String[] args) {
    Rectangulo r = new Rectangulo(); // 1x1
    System.out.println("Inicial: " + r.getAncho() + " x " + r.getAlto() + " | area=" + r.area());

    boolean ok;

    ok = r.setAncho(3);
    System.out.println("setAncho(3) ok? " + ok + " | ancho=" + r.getAncho() + " | area=" + r.area());

    ok = r.setAlto(-2); // inválido: rechazado
    System.out.println("setAlto(-2) ok? " + ok + " | alto=" + r.getAlto());

    ok = r.setAlto(2);
    System.out.println("setAlto(2) ok? " + ok + " | alto=" + r.getAlto() + " | perimetro=" + r.perimetro());

    Rectangulo r2 = new Rectangulo(5, 5);
    System.out.println("r2 cuadrado? " + r2.esCuadrado() + " | " + r2.getAncho() + "x" + r2.getAlto());
  }
}
