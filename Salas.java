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
public class Salas implements Serializable
{

    private int noSalas;
    private String tipo;
    private String numVuelo;
    private String destino;
    private int noPasajeros;
    private ColaCircular pasj;

    public Salas(int noSalas, String tipo, String numVuelo, String destino, int noPasajeros)
    {

        this.noSalas = noSalas;
        this.tipo = tipo;
        this.numVuelo = numVuelo;
        this.destino = destino;
        this.noPasajeros = noPasajeros;
        Object arr[] = new Object[noPasajeros];
        this.pasj = new ColaCircular(arr);

    }

    public int getNoSalas()
    {
        return noSalas;
    }

    public void setNoSalas(int noSalas)
    {
        this.noSalas = noSalas;
    }

    public String getTipo()
    {
        return tipo;
    }

    public void setTipo(String tipo)
    {
        this.tipo = tipo;
    }

    public String getNumVuelo()
    {
        return numVuelo;
    }

    public void setNumVuelo(String numVuelo)
    {
        this.numVuelo = numVuelo;
    }

    public ColaCircular getPasj()
    {
        return pasj;
    }

    public String getDestino()
    {
        return destino;
    }

    public void setDestino(String destino)
    {
        this.destino = destino;
    }

    public int getNoPasajeros()
    {
        return noPasajeros;
    }

    public void setNoPasajeros(int noPasajeros)
    {
        this.noPasajeros = noPasajeros;
    }

    @Override
    public String toString()
    {
        return "Salas{" + "noSalas=" + noSalas + ", tipo=" + tipo + ", numVuelo=" + numVuelo + ", destino=" + destino + ", noPasajeros=" + noPasajeros + '}';
    }

    public void setPasj(ColaCircular pasj)
    {
        this.pasj = pasj;
    }

}
