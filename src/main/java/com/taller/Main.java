package com.taller;

public class Main {
    public static void main(String[] args) {

        Curso [][] sucursales = new Curso[3][];

        sucursales[0]=new Curso[]{
            new Curso("Matematicas", 18),
            new Curso("Fisica", 25),
            new Curso("Quimica", 20)
        };

        sucursales[1]=new Curso[]{
            new Curso("Matematicas", 32),
            new Curso("Fisica", 15),
            new Curso("Quimica", 28),
            new Curso("Biologia", 32),
            new Curso("Historia", 32),
            new Curso("Geografia", 32)
        };

        sucursales[2]= new Curso []{
            new Curso("Literatura", 18),
            new Curso("Artes", 25),
            new Curso("Botanica", 20),
            new Curso("Programacion", 34),
        };

        for(int i=0; i < sucursales.length;i++){
            for (int j=0 ; j < sucursales[i].length;j++){
             System.out.println(sucursales[i][j]);
            }
            System.out.println();
        }



    }
}