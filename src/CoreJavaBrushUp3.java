public class CoreJavaBrushUp3 {
    public static void main(String[] args) {

        // String es un objeto en Java
        // Existen dos formas de crearlo: como literal o con 'new'

        // 🔹 String literal (almacenado en el String Pool)
        String s5 = "hello";

        // 🔹 String usando 'new' (crea un nuevo objeto en memoria heap)
        String s2 = new String("Welcome");
        String s3 = new String("Welcome");

        // ------------------------------------------------------------

        // Ejemplo con operaciones de String
        String s = "Rahul Shetty Academy";

        // split() divide el texto en partes según el separador dado ("Shetty")
        String[] splittedString = s.split("Shetty");

        // Imprime las dos partes del split
        System.out.println(splittedString[0]);       // "Rahul "
        System.out.println(splittedString[1]);       // " Academy"

        // trim() elimina los espacios al inicio y al final
        System.out.println(splittedString[1].trim()); // "Academy"

        // ------------------------------------------------------------

        // for inverso para imprimir el String al revés
        for (int i = s.length() - 1; i >= 0; i--) {
            System.out.println(s.charAt(i));  // imprime cada caracter en orden inverso
        }
    }
}

