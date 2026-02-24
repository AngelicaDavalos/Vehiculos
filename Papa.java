public class Papa{
    //Atributos
    //protected es para cuando queramos eredar los atributos
    protected String nombre;
    protected int edad;
    protected String trbajo;

    //Constructor
    public Papa(String nombre, int edad, String trabajo){
        this.nombre=nombre;
        this.edad=edad;
        this.trbajo=trabajo;
    }

    //metodo del papa 
    public void saludar(){
        System.out.println("Hola soy el papá");
        System.out.println("Nombre  "+this.nombre);
        System.out.println("Edad  "+this.edad);
        System.out.println("Trabajo  "+this.trbajo);
    }


}