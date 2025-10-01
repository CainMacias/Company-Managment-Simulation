/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CLASES;

import java.text.DecimalFormat;
import java.util.Random;
import javax.swing.JTextField;

/**
 *
 * @author cainm
 */
public class Empresa {
    //Atributos
    private int numero;
    private String nombre;
    private int empleados;
    private double presupuesto;
    
    public Empresa(){
        this.numero = Integer.MIN_VALUE;
        this.nombre = "";
        this.empleados = Integer.MIN_VALUE;
        this.presupuesto = Double.MIN_VALUE;
    }
    
    public Empresa(int numero, String nombre, int empleados, double presupuesto){
        this.numero = numero;
        this.nombre = nombre;
        this.empleados = empleados;
        this.presupuesto = presupuesto;
    }
    
    //GET Y SET

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEmpleados() {
        return empleados;
    }

    public void setEmpleados(int empleados) {
        this.empleados = empleados;
    }

    public double getPresupuesto() {
        return presupuesto;
    }

    public void setPresupuesto(double presupuesto) {
        this.presupuesto = presupuesto;
    }
    
    
    //Metodos
    public void aleatorio(JTextField jTextNumero,JTextField jTextNombre, JTextField jTextEmpleados, JTextField jTextPresupuesto){
        Random rnd = new Random();
        DecimalFormat formato = new DecimalFormat("#.##");
        String []nombres = {"Microsoft","Rockstar","Meta","Papa Johns","Valve"};
        
        jTextNumero.setText((rnd.nextInt(100)+1)+"");
        jTextNombre.setText(nombres[rnd.nextInt(nombres.length)]);
        jTextEmpleados.setText((rnd.nextInt(10000)+1)+"");
        jTextPresupuesto.setText(formato.format(rnd.nextDouble(1000.00, 1000000.00))+"");     
    }
    
    
}
