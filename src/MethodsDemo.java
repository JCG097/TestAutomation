public class MethodsDemo {

    public static void main(String[] args) {
        // 🔹 Crear un objeto (instancia) de la clase MethodsDemo
        MethodsDemo d = new MethodsDemo();

        // 🔹 Llamar al metodo getData() usando el objeto 'd'
        // El metodo devuelve un String, así que lo guardamos en una variable
        String name = d.getData();

        // 🔹 Imprimir en consola el valor que devolvió getData()
        System.out.println(name);

        String pruebad2 = getData2();  // Declarar variable para imprimir return del metodo
        System.out.println(pruebad2);  // imprimir el return

        MethodsDemo2 m = new MethodsDemo2();
        m.getUserData();
        getData2();
    }

    //     Definición de un metodo que retorna un String
    public String getData() {
        System.out.println("hello world");   // se imprime cuando el metodo se ejecuta
        return "Jorge Test demo";            // se devuelve este texto al metodo que lo llamó
    }
    public static String getData2() {
        System.out.println("hello world data2");   // se imprime cuando el metodo se ejecuta

        return "Jorge Test demo3";               // se devuelve este texto al metodo que lo llamó
    }

}

