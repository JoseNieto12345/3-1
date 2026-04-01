package com.example.demo;

public class Usuario {
    private int id;
    private String name;
    private int edad;

    

    public Usuario(int id, String name,int edad) {
        this.id = id;
        this.name = name;
        this.edad = edad;
    }



    public int getId() { 
        return id; 
    }



    public String getNombre() {
        return name;
    }



    public int getEdad() {
        return edad;
    }
}