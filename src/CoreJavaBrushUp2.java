import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CoreJavaBrushUp2 {

    public static void main(String[] args) {

        // 🔹 ARRAY (estructura fija)
        // Un array tiene un tamaño fijo: no se puede agregar ni eliminar elementos después de crearlo.
        int[] arr2 = {1,2,3,4,5,6,7,8,9,10,122} ;
        //2,4,6,8,10,122
        for (int i = 0; i < arr2.length; i++)
        {
            if (arr2[i] % 2 == 0)
            {
                // Acceso a elementos por índice
                System.out.println(arr2[i]);
                break;
                //se usa para salir del loop cuando se cumpla esta condicion
            }
            else{
                // Modificar un valor existente
                System.out.println(arr2[i] + " is not multiple of 2");
            }

        }
        // 🔹 ARRAYLIST (estructura dinámica)
        // Un ArrayList puede crecer o reducirse dinámicamente.
        ArrayList<String> a = new ArrayList<String>();
        // Agregar elementos (no se especifica tamaño fijo)
        a.add("jorge");
        a.add("enrique");
        a.add("totoro");
        a.add("Selenium");
        // Acceso por índice (igual que un array)
        System.out.println(a.get(2));


        for (int i = 0; i < a.size(); i++)
            {
            System.out.println(a.get(i));
            }
        System.out.println("********************");
        for (String val : a)
            {
            System.out.println(val);
            }

        //item is present in arraylist y/n
        System.out.println(a.contains("Selenium"));
        //validacion desde arraylist
        String[] name = {"jorge","enrique","selenium"};
        List<String> nameArrayList = Arrays.asList(name);
        //validacion de la clase lista
        System.out.println(nameArrayList.contains("selenium"));




    }
}
