
//atributos
public abstract class FigurasGeo {

 private int numeroLados;
 
 //constructor
 public FigurasGeo( int numeroLados) {
     this.numeroLados = numeroLados;
 }

 public FigurasGeo(){
    
 }

 //get y set
 
 	

 public int getNumeroLados() {
     return numeroLados;
 }
 
 public void setNumeroLados(int numeroLados) {
	 this.numeroLados=numeroLados;
 }
 
 //metodos abstractos
 public abstract double obtenerArea();
 public abstract double obtenerPerimetro();

 @Override
 public String toString() {
     return 
            "\nNUMERO DE LADOS: " + numeroLados +
            "\nAREA: " + obtenerArea() +
            "\nPERIMETRO: " + obtenerPerimetro();
 }
} 
