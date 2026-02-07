package com.actividad;

public class Main {
    public static void main(String[] args) {
        Auto auto1 = new Auto();
        auto1.color = "rojo";
        auto1.modelo = 2020;
        auto1.marca = "Toyota";
        auto1.gama();

        Auto auto2 = new Auto();
        auto2.color = "azul";
        auto2.modelo = 2018;
        auto2.marca = "Honda";
        auto2.gama();
    }
}