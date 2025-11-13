package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {


        //spotify
        //Necesitamos registrar canciones en la base de datos
        //de spotify, cada cancion debe de tener

        //id, nombre, artista, duracion, genero, año de lanzamiento, claisificacion edad

        //necesidaades (intentar no pasarme de 50 lienas de codigo)
        Scanner pedirDato = new Scanner(System.in);
        ArrayList<HashMap<String, Object>>canciones=new ArrayList<>();
        HashMap<String, Object>cancion=new HashMap<>();
        while (true){



            System.out.println("Digita el genero de la cancion");
            cancion.put("genero",pedirDato.nextLine());

            System.out.println("Digita el año de lanzamiento");
            cancion.put("añoLanzamiento",pedirDato.nextLine());

            System.out.println("Digita clasificacion de la pelicula");
            cancion.put("clasificacion",pedirDato.nextLine());

            System.out.println("Digita el nombre de la cancion: ");
            cancion.put("nombre",pedirDato.nextLine());

            System.out.println("Digita el nombre del artista");
            cancion.put("artista",pedirDato.nextLine());

            System.out.println("Digita el id de la cancion: ");
            cancion.put("id",pedirDato.nextInt());

            System.out.println("Digita la duarcion de la cancion");
            cancion.put("duracion", pedirDato.nextDouble());

            pedirDato.nextLine();

        }
    }
}
