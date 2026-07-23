/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Componentes;

/**
 *
 * @author bycha
 */
public class CajaTexto {
    private String CajaEscritura;
    private String RegistroTareas;

    public String getCajaEscritura() {
        return CajaEscritura;
    }

    public String getRegistroTareas() {
        return RegistroTareas;
    }
    

    public void setCajaEscritura(String CajaEscritura) {
        this.CajaEscritura = CajaEscritura;
    }

    public void setRegistroTareas(String RegistroTareas) {
        this.RegistroTareas = RegistroTareas;
    }

    public CajaTexto(String CajaEscritura, String RegistroTareas) {
        this.CajaEscritura = CajaEscritura;
        this.RegistroTareas = RegistroTareas;
    }
    

  
}
