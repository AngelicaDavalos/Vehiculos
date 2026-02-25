public class Vehiculos {
    //atributos
    protected String marca;
    protected  String modelo;
    protected int velocidaMax;

    //constructor 
    public Vehiculos(String marca, String modelo, int velocidaMax){
        this.marca=marca;
        this.modelo=modelo;
        this.velocidaMax=velocidaMax;

    }
    //metodo
    public void mostrarInfo(){
        System.out.println("Marca  "+this.marca);
        System.out.println("Modelo  "+this.modelo);
        System.out.println("Velocidad Maxima  "+this.velocidaMax +" km/h");
    }

    
}
