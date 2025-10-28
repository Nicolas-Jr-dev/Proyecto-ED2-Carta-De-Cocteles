/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adt;

/**
 *
 * @author Nicolas Jr
 */
public class Coctel implements Comparable<Coctel> {
    //Atributos
    private String nombre;
    private String ingredientes;
    private String tecnica;
    private String garnish;
    private String cristaleria;
    private String preparacion;
    private String imagePath;
   
    //Constructor
    public Coctel(){
    }
   
    public Coctel(String nombre, String ingredientes, String tecnica, String garnish, String cristaleria, String preparacion, String imagePath) {
        this.nombre = nombre;
        this.ingredientes = ingredientes;
        this.tecnica = tecnica;
        this.garnish = garnish;
        this.cristaleria = cristaleria;
        this.preparacion = preparacion;
        this.imagePath = imagePath;
    }   
    
    //Setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setIngredientes(String ingredientes) {
        this.ingredientes = ingredientes;
    }

    public void setTecnica(String tecnica) {
        this.tecnica = tecnica;
    }

    public void setGarnish(String garnish) {
        this.garnish = garnish;
    }

    public void setCristaleria(String copa) {
        this.cristaleria = cristaleria;
    }

    public void setPreparacion(String preparacion) {
        this.preparacion = preparacion;
    }

    public void setImagePath(String imagePath) {
        this.imagePath = imagePath;
    }
    
    //Getters

    public String getNombre() {
        return nombre;
    }

    public String getIngredientes() {
        return ingredientes;
    }

    public String getTecnica() {
        return tecnica;
    }

    public String getGarnish() {
        return garnish;
    }

    public String getCristaleria() {
        return cristaleria;
    }

    public String getPreparacion() {
        return preparacion;
    }

    public String getImagePath() {
        return imagePath;
    }

    @Override
    public int compareTo(Coctel o) {
        if (o == null) return 1;
            String a = (this.nombre == null) ? "" : this.nombre;
            String b = (o.nombre == null) ? "" : o.nombre;
        return a.compareToIgnoreCase(b);
    }

    @Override
    public String toString() {
        return "Coctel{" + "\n" +
                "nombre=" + nombre + "\n" +
                "ingredientes=" + ingredientes + "\n" +
                "tecnica=" + tecnica + "\n" + 
                "garnish=" + garnish + "\n" + 
                "cristaleria=" + cristaleria + "\n" + 
                "preparacion=" + preparacion + "\n" +
                "imagePath=" + imagePath + "\n" +
                '}';
    }
}
