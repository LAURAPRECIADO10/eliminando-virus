package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner LeerTeclado=new Scanner(System.in);
        String azul="\u001B{34m";
        System.out.println("Restaurante tradición antigua");
        System.out.println("*******************");
        System.out.println("MENÚ DEL DÍA");



        String Amarillo="\u001B[33m";
        System.out.println(Amarillo+"ENTRADAS🦷:");
        System.out.println("EMPANADITAS DE IGLESIA------>18.000");
        System.out.println("PICADA ANTIOQUEÑA (Chorizo, Morcilla, Patacón----->33.000");
        System.out.println("Arepa de mote con quesito------>15.000");
        System.out.println("Salchipapa paisa (Papa criolla, papa capira, chicharron carnuro, ranchera------>35.000");

        String Rojo="\u001B[31m";
        System.out.println(Rojo+"PA TOMAR🥃:");
        System.out.println("Aguapanela con limón----->6.000");
        System.out.println("Chocolate migao'------>12.500");
        System.out.println("Shot de TAPA ROJA------>8.000");
        System.out.println("Shot de TAPA AZÚL------>11.000");
        System.out.println("Shot de TAPA VERDE------> 12.000");
        System.out.println("Cóctel cucaracho------->38.500");
        System.out.println("Cóctel BlodyMerry------>40.000");
        System.out.println("Cavernee savugnon------->850.000");


        String Morado="\u001B[35m";
        System.out.println("*************************");
        System.out.println(Morado+"PLATOS FUERTES🧆:");
        System.out.println("Sanchocho trifásico----->48.000");
        System.out.println("Bandeja paisa------->62.000");
        System.out.println("Mondongo de la abuela----->52.000");
        System.out.println("Sopa de obispo------->40.000");
        System.out.println("Sopa de la JUANFE------->42.000");

        String Cian="\u001B[36m";

        System.out.println(Cian+"POSTRES🍰:");
        System.out.println("Arroz con leche------>19.500");
        System.out.println("Brevas con arequipe y queso------>20.000");
        System.out.println("Dulce de Vittoria--------->18.000");

        //CREANDO UN CÍCLO PARA SELECCIONAR EL PEDIDO:

        Integer OpcionMenú= 0;
        while (OpcionMenú !=5){
            System.out.println("Digíta una opción:");
            OpcionMenú=LeerTeclado.nextInt();



        }



    }
}