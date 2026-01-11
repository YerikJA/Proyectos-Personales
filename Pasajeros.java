/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edd;

import java.io.Serializable;

/**
 *
 * @author PC
 */
public class Pasajeros implements Serializable
{

    private String nombre;
    private String asiento;
    private String numVuelo;

    public Pasajeros(String nombre, String asiento, String numVuelo)
    {
        this.nombre = nombre;
        this.asiento = asiento;
        this.numVuelo = numVuelo;
    }

    public String getNombre()
    {
        return nombre;
    }

    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }

    public String getAsiento()
    {
        return asiento;
    }

    public void setAsiento(String asiento)
    {
        this.asiento = asiento;
    }

    public String getNumVuelo()
    {
        return numVuelo;
    }

    public void setNumVuelo(String numVuelo)
    {
        this.numVuelo = numVuelo;
    }

    @Override
    public String toString()
    {
        return "Pasajeros{" + "nombre=" + nombre + ", asiento=" + asiento + ", numVuelo=" + numVuelo + '}';
    }

}
