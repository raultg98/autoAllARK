/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com;

/**
 *
 * @author raulf
 */
public class Dinosaurio {
    
    private String nombre;
    private int menu;
    private boolean oxi;
    private boolean saddle;
    
    public Dinosaurio(String nombre, int menu, boolean oxi, boolean saddle) {
        this.nombre = nombre;
        this.menu = menu;
        this.oxi = oxi;
        this.saddle = saddle;
    }
    
    public String getNombre(){
        return this.nombre;
    }
    
    public int getMenu(){
        return this.menu;
    }
    
    public boolean getOxi(){
        return this.oxi;
    }
    
    public boolean hasSaddle(){
        return this.saddle;
    }
    
    @Override
    public String toString(){
        return this.nombre;
    }
}
