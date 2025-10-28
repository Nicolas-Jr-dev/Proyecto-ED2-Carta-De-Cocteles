/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adt;

import excepciones.ExcepcionDatoNoExiste;
import excepciones.ExcepcionDatoYaExiste;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Nicolas Jr
 */
public class ArbolBinarioBusqueda <T extends Comparable<T>>
    implements IArbolBusqueda<T>{
    
    NodoBinario<T> raiz;
    @Override
    public void insertar(T datoAInsertar) throws ExcepcionDatoYaExiste {
        if (datoAInsertar==null) { 
            throw new IllegalArgumentException("No se pueden insertar Datos Nulos");
        }
        if (this.esArbolVacio()) {
            this.raiz = new NodoBinario<>(datoAInsertar);
            return;
        }
        NodoBinario<T> nodoAnterior = NodoBinario.nodoVacio();
        NodoBinario<T> nodoAuxiliar = this.raiz;
        do {
            nodoAnterior=nodoAuxiliar;
            T datoDelNodoAuxiliar = nodoAuxiliar.getDato();
            if (datoAInsertar.compareTo(datoDelNodoAuxiliar)<0) {
                nodoAuxiliar = nodoAuxiliar.getHijoIzquierdo();
            }else if (datoAInsertar.compareTo(datoDelNodoAuxiliar)>0) {
                nodoAuxiliar = nodoAuxiliar.getHijoDerecho();
            }else{
                throw new ExcepcionDatoYaExiste();
            }
        }while (!NodoBinario.esNodoVacio(nodoAuxiliar));
        NodoBinario<T> nuevoNodo = new NodoBinario<>(datoAInsertar);
        T datoDelNodoAnterior = nodoAnterior.getDato();
        if (datoAInsertar.compareTo(datoDelNodoAnterior)<0) {
            nodoAnterior.setHijoIzquierdo(nuevoNodo);
        }else{
            nodoAnterior.setHijoDerecho(nuevoNodo);
        }
    }

    @Override
    public void eliminar(T datoAEliminar) throws ExcepcionDatoNoExiste {
        if (datoAEliminar==null) {
            throw new IllegalArgumentException("No se pueden eliminar Datos Nulos");
        }
        this.raiz = eliminar(raiz, datoAEliminar);
    }
    
    private NodoBinario<T> eliminar(NodoBinario<T> nodoEnTurno, T datoAEliminar) throws ExcepcionDatoNoExiste {
        if (NodoBinario.esNodoVacio(nodoEnTurno)) {
            throw new ExcepcionDatoNoExiste();
        }
        T datoDelNodoEnTurno = nodoEnTurno.getDato();
        if (datoAEliminar.compareTo(datoDelNodoEnTurno)<0) {
            NodoBinario<T> supuestoNuevoHijoIzquierdo = this.eliminar(nodoEnTurno.getHijoIzquierdo(), datoAEliminar);
            nodoEnTurno.setHijoIzquierdo(supuestoNuevoHijoIzquierdo);
            return nodoEnTurno;
        }
        if (datoAEliminar.compareTo(datoDelNodoEnTurno)>0) {
            NodoBinario<T> supuestoNuevoHijoDerecho = this.eliminar(nodoEnTurno.getHijoDerecho(), datoAEliminar);
            nodoEnTurno.setHijoDerecho(supuestoNuevoHijoDerecho);
            return nodoEnTurno;
        }
        //Caso 1
        if (nodoEnTurno.esHoja()) {
            return NodoBinario.nodoVacio();
        }
        //Caso 2.a
        if (!nodoEnTurno.esVacioHijoIzquierdo() && nodoEnTurno.esVacioHijoDerecho()) {
            return nodoEnTurno.getHijoIzquierdo();
        }
        //Caso 2.b
        if (nodoEnTurno.esVacioHijoIzquierdo() && !nodoEnTurno.esVacioHijoDerecho()) {
            return nodoEnTurno.getHijoDerecho();
        }
        //Caso 3
        T datoReemplazo = obtenerDatoSucesorInOrden(nodoEnTurno.getHijoDerecho());
        NodoBinario<T> supuestoNuevoHijoDerecho = eliminar(nodoEnTurno.getHijoDerecho(), datoReemplazo);
        nodoEnTurno.setHijoDerecho(supuestoNuevoHijoDerecho);
        nodoEnTurno.setDato(datoReemplazo);
        return nodoEnTurno;
    }
    
    private T obtenerDatoSucesorInOrden(NodoBinario<T> nodoActual) {
        while (!nodoActual.esVacioHijoIzquierdo()) {
            nodoActual = nodoActual.getHijoIzquierdo();
        }
        return nodoActual.getDato();
    }
    
    @Override
    public void modificar(T datoAModificar, String modificador, int indice) throws ExcepcionDatoNoExiste {
        if (datoAModificar==null) {
            throw new IllegalArgumentException("No se pueden modificar Datos Nulos");
        } 
        NodoBinario<T> nodoAuxiliar = this.raiz;     
        while ((!NodoBinario.esNodoVacio(nodoAuxiliar))){
            T datoDelNodoAuxiliar = nodoAuxiliar.getDato();
            if (datoAModificar.compareTo(datoDelNodoAuxiliar)<0) {
                nodoAuxiliar=nodoAuxiliar.getHijoIzquierdo();
            }else if (datoAModificar.compareTo(datoDelNodoAuxiliar)>0){
                nodoAuxiliar = nodoAuxiliar.getHijoDerecho();
            }else{
                break;
            }
        }
        if (NodoBinario.esNodoVacio(nodoAuxiliar)) {
            throw new ExcepcionDatoNoExiste();  
        }
        Coctel CoctelAModificar = (Coctel) nodoAuxiliar.getDato();
        if (indice==0){
            Coctel nuevoCoctel = new Coctel(
                    modificador,
                    CoctelAModificar.getIngredientes(),
                    CoctelAModificar.getTecnica(),
                    CoctelAModificar.getGarnish(),
                    CoctelAModificar.getCristaleria(),
                    CoctelAModificar.getPreparacion(),
                    CoctelAModificar.getImagePath()
            );            
            this.eliminar((T) CoctelAModificar);           
            try {
                this.insertar((T) nuevoCoctel);
            } catch (ExcepcionDatoYaExiste ex) {
                Logger.getLogger(ArbolBinarioBusqueda.class.getName()).log(Level.SEVERE, null, ex);
            }
            return;
        }        
        switch (indice) {
            case 1: CoctelAModificar.setIngredientes(modificador); break;
            case 2: CoctelAModificar.setTecnica(modificador); break;
            case 3: CoctelAModificar.setGarnish(modificador); break;
            case 4: CoctelAModificar.setCristaleria(modificador); break;
            case 5: CoctelAModificar.setPreparacion(modificador); break;
            default:
                throw new AssertionError();
        }
    }

    @Override
    public T buscar(T datoABuscar) {
        if (datoABuscar==null) {
            throw new IllegalArgumentException("No se pueden buscar Datos Nulos");
        }
        NodoBinario<T> nodoEnTurno= this.raiz;
        while (!NodoBinario.esNodoVacio(nodoEnTurno)){
            T datoDelNodoEnTurno = nodoEnTurno.getDato();
            if (datoABuscar.compareTo(datoDelNodoEnTurno)<0) {
                nodoEnTurno = nodoEnTurno.getHijoIzquierdo();
            }else if (datoABuscar.compareTo(datoDelNodoEnTurno)>0) {
                nodoEnTurno = nodoEnTurno.getHijoDerecho();
            }else{
                return datoDelNodoEnTurno;
            }
        }
        return null;
    }

    @Override
    public boolean contiene(T dato) {
        return buscar(dato)!=null;
    }

    @Override
    public void vaciar() {
        this.raiz=NodoBinario.nodoVacio();
    }

    @Override
    public boolean esArbolVacio() {
        return NodoBinario.esNodoVacio(raiz);
    }

    @Override
    public List<T> sucesoresInOrdenOrdenado(T datoABuscar) {
        List<T> listaDelRecorrido= new LinkedList<>();
        recorridoEnInOrden(this.raiz, datoABuscar, listaDelRecorrido);
        return listaDelRecorrido;
    }
    
    private void recorridoEnInOrden(NodoBinario<T> nodoAux, T datoABuscar, List<T> listaDelRecorrido) {
        if (NodoBinario.esNodoVacio(nodoAux)){
            return;
        }
        Coctel coctelDelNodo = (Coctel) nodoAux.getDato();
        Coctel coctelDelDatoABuscar = (Coctel) datoABuscar;
        String nombreDelCoctelDelNodo = coctelDelNodo.getNombre();
        String nombreDelDatoABuscar = coctelDelDatoABuscar.getNombre();       
        recorridoEnInOrden(nodoAux.getHijoDerecho(), datoABuscar, listaDelRecorrido);
        if (esPrefijo(nombreDelDatoABuscar,nombreDelCoctelDelNodo)){
            insertarOrdenado(listaDelRecorrido, nodoAux.getDato());
        }
        recorridoEnInOrden(nodoAux.getHijoIzquierdo(), datoABuscar, listaDelRecorrido);
    }
    
    private void insertarOrdenado(List<T> listaDelRecorrido, T datoAInsertar) {
        int posicion=0;                     
        while ((posicion<listaDelRecorrido.size()) && (datoAInsertar.compareTo(listaDelRecorrido.get(posicion))>0)) {
            posicion++;
        }
        listaDelRecorrido.add(posicion, datoAInsertar);
    }
    
    private boolean esPrefijo(String nombreABuscar, String nombreDelNodo) {
        for (int i=0; i<nombreABuscar.length(); i++) {
            if (Character.toUpperCase(nombreABuscar.charAt(i))!=Character.toUpperCase(nombreDelNodo.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    @Override
    public int altura(){
        return altura(this.raiz);
    }
    
    protected int altura(NodoBinario<T> nodoEnTurno){
        if (NodoBinario.esNodoVacio(nodoEnTurno)){
            return 0;
        }
        int alturaXIzq=altura(nodoEnTurno.getHijoIzquierdo());
        int alturaXDer=altura(nodoEnTurno.getHijoDerecho());
        if (alturaXIzq>=alturaXDer){
            return alturaXIzq+1;
        }
        return alturaXDer+1;
    }
}
