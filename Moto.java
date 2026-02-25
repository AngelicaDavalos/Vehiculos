public class Moto extends Vehiculos{
//atributos 
protected int cilindrada;

public Moto (String marca,String modelo,int velocidaMax,int cilindrada){
    super(marca, modelo, velocidaMax);
    this.cilindrada = cilindrada;
}
@Override
//metodo
    public void mostrarInfo(){
        System.out.println("Marca  "+this.marca);
        System.out.println("Modelo  "+this.modelo);
        System.out.println("Velocidad Maxima  "+this.velocidaMax +" km/h");
        System.out.println("Cilindrada"+this.cilindrada);

    
}
