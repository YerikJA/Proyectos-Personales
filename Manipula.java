/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edd;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

/**
 *
 * @author PC
 */
public class Manipula implements Serializable
{

    Object arr[] = null;

    public String insertaM(Object c)
    {

        if (!(c instanceof Salas)) //verificación que revisa que lo que esta entrando como c sea una sala y no algo distinto
        {
            System.out.println("Error. Sala invalida");
            return "Error: Objeto inválido. No es una sala.";

        }
        Salas nuevaSala = (Salas) c;

        if (arr != null)
        {
            for (int i = 0; i < arr.length; i++)
            {
                if (arr[i] instanceof Salas)
                {
                    Salas existente = (Salas) arr[i];
                    if (existente.getNumVuelo().equals(nuevaSala.getNumVuelo()))
                    {
                        System.out.println("Error: El número de vuelo " + nuevaSala.getNumVuelo() + " ya está asignado a otra sala. Inserción cancelada.");
                        return "Error: El número de vuelo " + nuevaSala.getNumVuelo() + " ya está asignado a otra sala.";

                    }

                }

            }

        }

        if (arr == null)
        {
            arr = new Object[1];
            arr[0] = c;

        } else
        {
            Object nvo[] = new Object[arr.length + 1];
            System.arraycopy(arr, 0, nvo, 0, arr.length);
            nvo[arr.length] = c;
            arr = nvo;
        }
        return "Exito";
    }

    public void eliminaM(int pos)//remueve
    {
        if (arr == null || pos < 0 || pos >= arr.length)
        {

            System.out.println("Error al intentar eliminar");
            return;

        } else
        {
            if (pos == 0 && arr.length == 1)
            {
                arr = null;

            } else
            {
                Object nvo[] = new Object[arr.length - 1];
                for (int i = 0, j = 0; i < arr.length; i++)
                {
                    if (i != pos)
                    {
                        nvo[j++] = arr[i];
                    }

                }
                arr = nvo;
                System.out.println("Sala en posicion " + pos + " eliminada ");
            }
        }

    }

    public String insertarPasajero(Pasajeros pasajeros)
    {
        if (arr == null)
        {
            return "Vuelo Inexistente";
        }

        for (int i = 0; i < arr.length; i++)
        {
            if (arr[i] instanceof Salas)
            {
                Salas salaActual = (Salas) arr[i];

                if (salaActual.getNumVuelo().equals(pasajeros.getNumVuelo()))
                {

                    salaActual.getPasj().insertar(pasajeros);

                    return "Vuelo validado";
                }

            }
        }
        return "Vuelo Inexistente";
    }

    public int buscarIndiceSalaPorNoSala(int noSala)
    {
        if (arr == null)
        {
            return -1;
        }

        for (int i = 0; i < arr.length; i++)
        {
            if (arr[i] instanceof Salas)
            {
                Salas salaActual = (Salas) arr[i];
                if (salaActual.getNoSalas() == noSala)
                {
                    return i;

                }
            }

        }
        return -1;
    }

    public int buscarIndiceSalaPorVuelo(String numVuelo)
    {
        if (arr == null)
        {
            return -1;
        }

        for (int i = 0; i < arr.length; i++)
        {
            if (arr[i] instanceof Salas)
            {
                Salas salaActual = (Salas) arr[i];
                if (salaActual.getNumVuelo().equals(numVuelo))
                {
                    return i; // Retorna el índice (posición)
                }
            }
        }
        return -1; // no encontre vuelo
    }

    public String abordajeM(String numVuelo)
    {
        int posicionSala = buscarIndiceSalaPorVuelo(numVuelo);
        if (posicionSala == -1)
        {

            return "Error: Vuelo " + numVuelo + " no encontrado para realizar el abordaje.";
        }
        Salas salaAbordar = (Salas) arr[posicionSala];
        String reporte = "";

        System.out.println("--- INICIANDO ABORDAJE VUELO " + numVuelo + " ---");

        ColaCircular colaAbordaje = salaAbordar.getPasj();

//        ColaCircular vueloPasj = new ColaCircular(arr);
        if (colaAbordaje.vacio())
        {
            reporte += "La sala de espera ya estaba vacia. \n";
        } else
        {
            while (!colaAbordaje.vacio())
            {

                Pasajeros pasjAbordo = (Pasajeros) colaAbordaje.elimina();

                reporte += "Pasajero a bordo: " + pasjAbordo.getNombre();
                reporte += "| Asiento: " + pasjAbordo.getAsiento();

            }
        }
        reporte += "\n Abordaje completo. La sala " + numVuelo + " ha sido cerreada";

        eliminaM(posicionSala);
        return reporte;
    }

    public Object consultaSala(int noSalas)
    {
        if (arr == null)
        {
            System.out.println("Error. Sala vacia");

        }
        int posicionInicial = buscarIndiceSalaPorNoSala(noSalas);
        Salas salaConsultada = (Salas) arr[posicionInicial];
        System.out.println("Pasajeros en la Sala No. " + noSalas);
        ColaCircular colaConsulta = salaConsultada.getPasj();

        colaConsulta.verPasajeros();

        System.out.println("Consulta terminada");
        return null;

    }

    public Object cambioSala(String nombre, String numVueloO, String numVueloD)
    {
        if (numVueloO.equals(numVueloD))
        {
            return "Error: El vuelo de origen y destino son el mismo.";
        }
        int indiceSalaO = buscarIndiceSalaPorVuelo(numVueloO);
        int indiceSalaD = buscarIndiceSalaPorVuelo(numVueloD);
        if (indiceSalaO == -1)
        {
            return "Error: Vuelo de origen no encontrado.";
        }
        if (indiceSalaD == -1)
        {
            return "Error: Vuelo de destino no encontrado.";
        }

        Salas salaO = (Salas) arr[indiceSalaO];
        ColaCircular colaO = salaO.getPasj();
        int posicionP = colaO.buscaPasajeros(nombre);
        if (posicionP == -1)
        {
            return "Error: Pasajero '" + nombre + "' no encontrado en el vuelo " + numVueloO;
        }
        Pasajeros pasjReasignado = colaO.eliminaPasajerosPorIndice(posicionP);
        if (pasjReasignado == null)
        {
            return "Error al procesar la reasignación del pasajero.";
        }

        Salas salaD = (Salas) arr[indiceSalaD];

        Object[] tempPasajerosO = new Object[colaO.getTotalElementos()];
        int totalActualO = colaO.getTotalElementos();
        for (int i = 0; i < totalActualO; i++)
        {
            tempPasajerosO[i] = colaO.elimina();
        }
        Object[] nuevoArrayO = new Object[salaO.getNoPasajeros() - 1];
        ColaCircular nuevaColaO = new ColaCircular(nuevoArrayO);
        for (int i = 0; i < tempPasajerosO.length; i++)
        {
            nuevaColaO.insertar(tempPasajerosO[i]);
        }
        salaO.setPasj(nuevaColaO);
        salaO.setNoPasajeros(salaO.getNoPasajeros() - 1);

        ColaCircular colaD = salaD.getPasj();
        Object[] tempPasajerosD = new Object[colaD.getTotalElementos()];
        int totalActualD = colaD.getTotalElementos();
        for (int i = 0; i < totalActualD; i++)
        {
            tempPasajerosD[i] = colaD.elimina();
        }
        Object[] nuevoArrayD = new Object[salaD.getNoPasajeros() + 1];
        ColaCircular nuevaColaD = new ColaCircular(nuevoArrayD);
        for (int i = 0; i < tempPasajerosD.length; i++)
        {
            nuevaColaD.insertar(tempPasajerosD[i]);
        }

        pasjReasignado.setNumVuelo(numVueloD);
        nuevaColaD.insertar(pasjReasignado);
        salaD.setPasj(nuevaColaD);
        salaD.setNoPasajeros(salaD.getNoPasajeros() + 1);

        return "Exito: Pasajero " + nombre + " movido del vuelo " + numVueloO + " al vuelo " + numVueloD;
    }
    
    //para archivos binarios

    public void guardarSistema()
    {
        try
        {
            FileOutputStream fos = new FileOutputStream("aeropuerto.dat");
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(this);
            oos.close();
            System.out.println("¡Sistema guardado exitosamente!");
        } catch (IOException e)
        {
            System.out.println("ERROR: No se pudo guardar el sistema. " + e.getMessage());
        }
    }

    public static Manipula cargarSistema()
    {
        try
        {
            FileInputStream fis = new FileInputStream("aeropuerto.dat");
            ObjectInputStream ois = new ObjectInputStream(fis);
            Manipula sistemaCargado = (Manipula) ois.readObject();
            ois.close();
            System.out.println("¡Sistema cargado exitosamente!");
            return sistemaCargado;
        } catch (IOException | ClassNotFoundException e)
        {
            System.out.println("No se encontró archivo de guardado. Se creará un nuevo sistema.");
            return new Manipula();
        }
    }

}
