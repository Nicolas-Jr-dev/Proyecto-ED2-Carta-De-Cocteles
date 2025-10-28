/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package adt;
import excepciones.ExcepcionDatoNoExiste;
import excepciones.ExcepcionDatoYaExiste;
import excepciones.ExcepcionOrdenInvalido;
import java.util.List;
/**
 *
 * @author Nicolas Jr
 */
public interface IArbolBusqueda <T extends Comparable<T>>{
    void insertar(T datoAInsertar) throws ExcepcionDatoYaExiste;
    void eliminar(T datoAEliminar) throws ExcepcionDatoNoExiste;
    void modificar(T datoAModificar, String modificador, int indice) throws ExcepcionDatoNoExiste;
    T buscar(T datoABuscar);
    boolean contiene(T dato);
    void vaciar();
    boolean esArbolVacio();
    List<T> sucesoresInOrdenOrdenado(T dato);    
    int altura();
}
