/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Componentes;

/**
 *
 * @author bycha
 */
public class Botones {
   private String Agregar;
   private String Borrar;
   private String Confirmar;

    public String getAgregar() {
        return Agregar;
    }

    public String getBorrar() {
        return Borrar;
    }

    public String getConfirmar() {
        return Confirmar;
    }

    public void setAgregar(String Agregar) {
        this.Agregar = Agregar;
    }

    public void setBorrar(String Borrar) {
        this.Borrar = Borrar;
    }

    public void setConfirmar(String Confirmar) {
        this.Confirmar = Confirmar;
    }

    public Botones(String Agregar, String Borrar, String Confirmar) {
        this.Agregar = Agregar;
        this.Borrar = Borrar;
        this.Confirmar = Confirmar;
    }
   
}
