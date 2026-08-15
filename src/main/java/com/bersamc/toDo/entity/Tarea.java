package com.bersamc.toDo.entity;


public class Tarea {

    public Tarea(){

    }

    public Tarea(long id, String nombre, boolean completada) {
        this.id = id;
        this.nombre = nombre;
        this.completada = completada;
    }


    private long id;
    private String nombre;
    private boolean completada;

    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public boolean isCompletada() {
        return completada;
    }
    public void setCompletada(boolean completada) {
        this.completada = completada;
    }

}
