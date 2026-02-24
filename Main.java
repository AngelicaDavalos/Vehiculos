public class Main {
    public static void main(String[] args) {
        Papa padre = new Papa("Jose",45,"Abogado");
        padre.saludar();
        System.out.println("----------------------------------------------------");
        Hijo hijo = new Hijo("Junior", 15, "No trabaja", "UTEZ", "Leer");
        hijo.saludar();
    }
    
}
