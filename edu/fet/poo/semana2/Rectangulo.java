package edu.fet.poo.semana2;

/**
 * Ejemplo didáctico para getters y setters.
 * Clase simple con validaciones mínimas en los setters.
 */
public class Rectangulo {
  private double ancho;
  private double alto;

  /** Constructor por defecto: 1x1 para no bloquear a principiantes. */
  public Rectangulo() {
    this.ancho = 1.0;
    this.alto = 1.0;
  }

  /** Constructor con parámetros: usa setters para reusar validaciones. */
  public Rectangulo(double ancho, double alto) {
    // Usamos los setters para centralizar reglas (>0)
    if (!setAncho(ancho)) {
      this.ancho = 1.0;
    }
    if (!setAlto(alto)) {
      this.alto = 1.0;
    }
  }

  /** Lee el ancho (lectura segura). */
  public double getAncho() { return ancho; }

  /** Lee el alto (lectura segura). */
  public double getAlto() { return alto; }

  /**
   * Asigna el ancho solo si es > 0.
   * @return true si se aplicó el cambio; false si fue rechazado.
   */
  public boolean setAncho(double ancho) {
    if (ancho > 0) {
      this.ancho = ancho;
      return true;
    }
    return false;
  }

  /**
   * Asigna el alto solo si es > 0.
   * @return true si se aplicó el cambio; false si fue rechazado.
   */
  public boolean setAlto(double alto) {
    if (alto > 0) {
      this.alto = alto;
      return true;
    }
    return false;
  }

  /** Área del rectángulo (no modifica estado). */
  public double area() { return ancho * alto; }

  /** Perímetro del rectángulo (no modifica estado). */
  public double perimetro() { return 2 * (ancho + alto); }

  /** ¿Es cuadrado? (comparación básica para fines didácticos) */
  public boolean esCuadrado() { return ancho == alto; }
}
