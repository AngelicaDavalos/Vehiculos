public class Vehiculos {
    //atributos
    protected String marca;
    protected  String modelo;
    protected int velocidacMax;

    //constructor 
    public Vehiculos(String marca, String modelo, int velocidacMax){
        this.marca=marca;
        this.modelo=modelo;
        this.velocidacMax=velocidacMax;

    }
    //metodo
    public void mostrarInfo(){
        System.out.println("Marca  "+this.marca);
        System.out.println("Modelo  "+this.modelo);
        System.out.println("Velocidad Maxima  "+this.velocidacMax +" km/h");
    }

    
}
