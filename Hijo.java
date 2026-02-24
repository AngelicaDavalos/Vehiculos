public class Hijo extends Papa {
    //Atributos para el  hijo
    protected String escuela;
    protected String hobbies;

    //constructor de hijo 

    public  Hijo (String nombre, int edad, String trabajo, String escuela,String hobbies){
        //llamar el costructor del papá
        super(nombre,edad,trabajo);//super es para llamar a la clase padre 
        this.escuela=escuela;
        this.hobbies=hobbies;

    }
    //polimorfismo cuando hacemos que un metodo o funcion cambie su funcionamiento
    @Override//cambiar funcion del papa 
    public void saludar(){
        System.out.println("Hola soy el Hijo");
        System.out.println("Nombre  "+this.nombre);
        System.out.println("Edad  "+this.edad);
        System.out.println("Trabajo  "+this.trbajo);
        System.out.println("Escuela  "+this.escuela);
        System.out.println("Hobbies  "+this.hobbies);
    }

}
