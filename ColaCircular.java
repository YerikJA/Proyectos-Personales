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
public class ColaCircular implements Serializable
{

    public Object cola[] = null;
    public int atras = -1;
    public int frente = -1;

    public ColaCircular(Object arr[])
    {
        cola = arr;
    }

    //sala esta vacia
    public boolean vacio()
    {
        return atras == -1 ? true : false;
    }
//sala llena

    public boolean lleno()
    {
        if ((atras == cola.length - 1 && frente == 0) || (atras + 1 == frente))
        {
            return true;

        } else
        {
            return false;
        }
    }

    //registro en la sala
    public void insertar(Object obj)
    {

        if (lleno())
        {
            System.out.println("Sala llena. Inserción no permitida");

        } else
        {
            if (atras == -1)
            {
                frente = atras = 0;

            } else
            {
                if (atras == cola.length - 1)
                {
                    atras = 0;

                } else
                {
                    atras++;
                }
            }
            cola[atras] = obj;
        }
    }

    public Object elimina()
    {

        Object obj = cola[frente];

        if (vacio())
        {
            System.out.println("Sala lista para abordar");
            return null;

        } else
        {
            if (frente == atras)
            {
                frente = -1;
                atras = -1;
                return obj;

            } else
            {
                if (frente == cola.length - 1)
                {
                    frente = 0;

                } else
                {
                    frente++;
                }
            }

        }
        return obj;
    }

    public void verPasajeros()
    {
        int actual = frente;
        if (vacio())
        {
            System.out.println("Sala sin pasajeros. Sala vacia");
            return;
        }

        do
        {
            Pasajeros p = (Pasajeros) cola[actual];
            actual = (actual + 1) % cola.length; //lavance circular

        } while (actual != (atras + 1) % cola.length);
    }

    public int buscaPasajeros(String nombre)
    {
        int actual = frente;

        do
        {
            if (cola[actual] != null)
            {
                Pasajeros p = (Pasajeros) cola[actual];
                if (p.getNombre().equals(nombre))
                {
                    System.out.println("Pasajero encontrado: ");
                    return actual;

                }

            }

            actual = (actual + 1) % cola.length;

        } while (actual != (atras + 1) % cola.length);

        return -1;

    }

    public Pasajeros eliminaPasajerosPorIndice(int posicion)
    {
        if (vacio() || posicion == -1 || cola[posicion] == null)
        {
            return null;

        }
        Pasajeros pasjEliminado = (Pasajeros) cola[posicion];

        if (frente == atras)
        {
            frente = atras = -1;
            cola[posicion] = null;
            return pasjEliminado;

        }

        int i = posicion;

        while (i != atras)
        {
            cola[i] = cola[(i + 1) % cola.length];
            i = (i + 1) % cola.length;
        }
        cola[atras] = null;
        if (atras == 0)
        {
            atras = cola.length - 1;
        } else
        {
            atras--;
        }
        return pasjEliminado;

    }

    public int getTotalElementos()
    {
        if (vacio())
        {
            return 0;
        } else
        {
            if (atras >= frente)
            {
                return atras - frente + 1;
            } else
            {
                return cola.length - frente + atras + 1;
            }
        }
    }

}
