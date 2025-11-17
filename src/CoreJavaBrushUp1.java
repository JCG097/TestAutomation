public class CoreJavaBrushUp1 {

    public static void main(String[] args) {
        // TODO auto-generated method stub


        int myNum = 5;
        String website = "Test website";
        char letter = 'r';
        double dec = 5.89;
        boolean myCard = true;

        System.out.println("El numero es: " + myNum + " y se imprimió correctamente.");
        System.out.println(website);

        //Arrays --
        int[] arr = new int[myNum];
        arr[0] =1;
        arr[1] =2;
        arr[2] =4;
        arr[3] =5;
        arr[4] =6;

        int[] arr2 = {1,2,4,5,6,7,8,9,10,122};
        System.out.println(arr2[3]);

        // for loop clásico
        // → Recomendado cuando se necesita operar con el índice 'i'
        //   (por ejemplo, modificar elementos, saltar posiciones o acceder a índices específicos)
        //for(int i = 0; i< arr.length; i++)

        // → Segunda forma, más limpia y sencilla, ideal cuando solo se requiere leer los valores del arreglo
        for(int num : arr2)

        {
            //System.out.println(arr[i]);
            System.out.println(num);

        }

        //lista de nombres para imprimir
        String[] name ={"jorge","enirque","totoro"};
        for(int i = 0; i< name.length; i++)

        {
            //System.out.println(arr[i]);
            System.out.println(name[i]);

        }

        //save the value in a variable string "s" and print
        for ( String s:name)
        {
            System.out.println(s);
        }







    }
}
