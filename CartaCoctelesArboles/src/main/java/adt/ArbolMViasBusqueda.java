/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package adt;

import excepciones.ExcepcionDatoNoExiste;
import excepciones.ExcepcionDatoYaExiste;
import excepciones.ExcepcionOrdenInvalido;
import java.util.LinkedList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Nicolas Jr
 */
public class ArbolMViasBusqueda <T extends Comparable<T>> implements IArbolBusqueda<T>{
    protected static final int ORDEN_MINIMO = 3;
    protected static final int POSICION_INVALIDA = -1;
    protected NodoMVias<T> raiz;
    protected int orden;
    
    public ArbolMViasBusqueda(){
        this.orden=ORDEN_MINIMO;
    }
    
    public ArbolMViasBusqueda(int orden) throws ExcepcionOrdenInvalido {
        if (orden<ORDEN_MINIMO){
            throw new ExcepcionOrdenInvalido();
        }
        this.orden=orden;
    }

    @Override
    public void insertar(T datoAInsertar) throws ExcepcionDatoYaExiste {
        if (datoAInsertar==null){
            throw new IllegalArgumentException("Dato a buscar invalido. No puede enviar nulo");
        }
        if (this.esArbolVacio()) {
            this.raiz=new NodoMVias<>(orden, datoAInsertar);
            return;
        }
        NodoMVias<T> nodoEnTurno = this.raiz;
        while (!NodoMVias.esNodoVacio(nodoEnTurno)) {            
            int posicionDeDato = buscarPosicionDeDatoEnNodo(nodoEnTurno, datoAInsertar);
            if (posicionDeDato!=POSICION_INVALIDA) {
                throw new ExcepcionDatoYaExiste();
            }
            if (nodoEnTurno.esHoja()) {
                if (nodoEnTurno.estanDatosLlenos()) {
                    int posicionPorDondeBajar = this.buscarPosicionPorDondeBajar(nodoEnTurno, datoAInsertar);
                    NodoMVias<T> nuevoNodo = new NodoMVias<>(orden, datoAInsertar);
                    nodoEnTurno.setHijo(posicionPorDondeBajar, nuevoNodo);
                }else{
                    this.insertarDatoOrdenadoEnNodo(nodoEnTurno, datoAInsertar);
                }
                nodoEnTurno = NodoMVias.nodoVacio();
            }else{
                int posicionPorDondeBajar = this.buscarPosicionPorDondeBajar(nodoEnTurno, datoAInsertar);
                if (nodoEnTurno.esHijoVacio(posicionPorDondeBajar)) {
                    NodoMVias<T> nuevoNodo = new NodoMVias<>(orden, datoAInsertar);
                    nodoEnTurno.setHijo(posicionPorDondeBajar, nuevoNodo);
                    nodoEnTurno = NodoMVias.nodoVacio();
                }else{
                    nodoEnTurno = nodoEnTurno.getHijo(posicionPorDondeBajar);
                }
            }
        }
    }
    
    protected int buscarPosicionPorDondeBajar(NodoMVias<T> nodoEnTurno, T datoAInsertar){
        int posicion=0;
        while ((posicion<nodoEnTurno.nroDeDatosNoVacios()) && (datoAInsertar.compareTo(nodoEnTurno.getDato(posicion))>0)) {
            posicion++;
        }
        return posicion;
    }
    
    protected void insertarDatoOrdenadoEnNodo(NodoMVias<T> nodoEnTurno, T datoAInsertar){
        int posicion=0;
        while ((posicion<nodoEnTurno.nroDeDatosNoVacios()) && (datoAInsertar.compareTo(nodoEnTurno.getDato(posicion))>0)) {
            posicion++;
        }
        for (int i=nodoEnTurno.nroDeDatosNoVacios(); i>posicion; i--){
            T datoDeNodo=nodoEnTurno.getDato(i-1);
            nodoEnTurno.setDato(i, datoDeNodo);
        }
        nodoEnTurno.setDato(posicion, datoAInsertar);
    }
    
    protected int buscarPosicionDeDatoEnNodo(NodoMVias<T> nodoEnTurno, T datoAInsertar){
        for (int i=0; i<nodoEnTurno.nroDeDatosNoVacios(); i++){
            T datoEnTurno =nodoEnTurno.getDato(i);
            if (datoAInsertar.compareTo(datoEnTurno)==0){
                return i;
            }
        }
        return POSICION_INVALIDA;
    }

    @Override
    public void eliminar(T datoAEliminar) throws ExcepcionDatoNoExiste {
        this.raiz = this.eliminar(raiz, datoAEliminar);
    }

    private NodoMVias<T> eliminar(NodoMVias<T> nodoEnTurno, T datoAEliminar) throws ExcepcionDatoNoExiste{
        if(NodoMVias.esNodoVacio(nodoEnTurno)){
            throw new ExcepcionDatoNoExiste();
        }
        
        int posicionDeDatoAEliminar = buscarPosicionDeDatoEnNodo(nodoEnTurno, datoAEliminar);
        
        if(posicionDeDatoAEliminar == POSICION_INVALIDA){
            int posicionPorDondeBajar = buscarPosicionPorDondeBajar(nodoEnTurno, datoAEliminar);
            NodoMVias<T> supuestoNuevoHijo = eliminar(nodoEnTurno.getHijo(posicionPorDondeBajar)
                                            , datoAEliminar);
            nodoEnTurno.setHijo(posicionPorDondeBajar, supuestoNuevoHijo);
            return nodoEnTurno;
        }
        
        if(nodoEnTurno.esHoja()){ //caso 1
            this.eliminarDatoDePosicion(nodoEnTurno,posicionDeDatoAEliminar);
            if(nodoEnTurno.nroDeDatosNoVacios() == 0){
                return NodoMVias.nodoVacio();
            }
            return nodoEnTurno;
        }
        T datoReemplazo = null;
        if(existenHijosDespuesDePosicion(nodoEnTurno,posicionDeDatoAEliminar)){
            datoReemplazo = buscarSucesorInOrden(nodoEnTurno,posicionDeDatoAEliminar);
        }else if(existenHijosAntesDePosicion(nodoEnTurno,posicionDeDatoAEliminar)){
            datoReemplazo = buscarPredecesorInOrden(nodoEnTurno,posicionDeDatoAEliminar);
        }
        if(datoReemplazo != null){           
            nodoEnTurno = eliminar(nodoEnTurno, datoReemplazo);      
            nodoEnTurno.setDato(posicionDeDatoAEliminar, datoReemplazo);
            return nodoEnTurno;
        }else{      
            this.eliminarDatoManteniendoOrdenLosHijos(nodoEnTurno ,posicionDeDatoAEliminar);
            return nodoEnTurno;
        }           
    }

    private void eliminarDatoManteniendoOrdenLosHijos(NodoMVias<T> nodoEnTurno, int posicionDeDatoAEliminar) {
        int posicionDelDatoFinal = nodoEnTurno.nroDeDatosNoVacios()-1;
        for (int i = posicionDeDatoAEliminar; i < posicionDelDatoFinal; i++) {
            nodoEnTurno.setDato(i, nodoEnTurno.getDato(i+1));
        }
        for (int i = posicionDeDatoAEliminar+2; i <= posicionDelDatoFinal; i++) {               
                if(!nodoEnTurno.esHijoVacio(i)){
                    nodoEnTurno.setHijo(i-1, nodoEnTurno.getHijo(i));
                    nodoEnTurno.setHijo(i, NodoMVias.nodoVacio());
                }   
        }
        nodoEnTurno.setDato(posicionDelDatoFinal, (T)NodoMVias.datoVacio());
    }
    
    protected void eliminarDatoDePosicion(NodoMVias<T> nodoEnTurno, int posicionDeDatoAEliminar) {
        nodoEnTurno.setDato(posicionDeDatoAEliminar, null);
    }

    protected T buscarSucesorInOrden(NodoMVias<T> nodoEnTurno, int posicionDeDatoAEliminar) {
        NodoMVias<T> nodoActual = nodoEnTurno.getHijo(posicionDeDatoAEliminar + 1);
        while (!nodoActual.esHoja()) {
            nodoActual = nodoActual.getHijo(0);
        }
        return nodoActual.getDato(0);
    }

    protected T buscarPredecesorInOrden(NodoMVias<T> nodoEnTurno, int posicionDeDatoAEliminar) {
        NodoMVias<T> nodoActual = nodoEnTurno.getHijo(posicionDeDatoAEliminar);
        while (!nodoActual.esHoja()) {
            nodoActual = nodoActual.getHijo(nodoActual.nroDeDatosNoVacios());
        }
        return nodoActual.getDato(nodoActual.nroDeDatosNoVacios()- 1);
    }

    protected boolean existenHijosDespuesDePosicion(NodoMVias<T> nodoEnTurno, int posicionDeDatoAEliminar) {
        for (int i = posicionDeDatoAEliminar + 1; i <= nodoEnTurno.nroDeDatosNoVacios(); i++) {
            if (!NodoMVias.esNodoVacio(nodoEnTurno.getHijo(i))) {
                return true;
            }
        }
        return false;
    }

    protected boolean existenHijosAntesDePosicion(NodoMVias<T> nodo, int posicion) {
        for (int i = 0; i <= posicion; i++) {
            if (!NodoMVias.esNodoVacio(nodo.getHijo(i))) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public T buscar(T datoABuscar) {
        if (datoABuscar==null) {
            throw new IllegalArgumentException("Dato a buscar invalido. No puede enviar nulo");
        }
        if (!this.esArbolVacio()) {
            NodoMVias<T> nodoEnTurno = this.raiz;
            while (!NodoMVias.esNodoVacio(nodoEnTurno)) {
                int posicionDeDato = this.buscarPosicionDeDatoEnNodo(nodoEnTurno, datoABuscar);
                if (posicionDeDato!=POSICION_INVALIDA) {
                    return nodoEnTurno.getDato(posicionDeDato);
                }
                if (nodoEnTurno.esHoja()) {
                    nodoEnTurno = NodoMVias.nodoVacio();
                }else{
                    int posicionPorDondeBajar = this.buscarPosicionPorDondeBajar(nodoEnTurno, datoABuscar);
                    nodoEnTurno = nodoEnTurno.getHijo(posicionPorDondeBajar);
                }
            }
        }
        return null;
    }

    @Override
    public boolean contiene(T dato) {
        return buscar(dato)!=null;
    }

    @Override
    public int altura() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void vaciar() {
        this.raiz = NodoMVias.nodoVacio();
    }

    @Override
    public boolean esArbolVacio() {
        return NodoMVias.esNodoVacio(raiz);
    }

    @Override
    public void modificar(T datoAModificar, String modificador, int indice) throws ExcepcionDatoNoExiste {
        if (datoAModificar==null) {
            throw new IllegalArgumentException("Dato a buscar invalido. No puede enviar nulo");
        }
        NodoMVias<T> nodoEnTurno=null;
        if (!this.esArbolVacio()) {
            nodoEnTurno = this.raiz;
            while (!NodoMVias.esNodoVacio(nodoEnTurno)) {
                int posicionDeDato = this.buscarPosicionDeDatoEnNodo(nodoEnTurno, datoAModificar);
                if (posicionDeDato!=POSICION_INVALIDA) {
                    break;
                }
                if (nodoEnTurno.esHoja()) {
                    nodoEnTurno = NodoMVias.nodoVacio();
                }else{
                    int posicionPorDondeBajar = this.buscarPosicionPorDondeBajar(nodoEnTurno, datoAModificar);
                    nodoEnTurno = nodoEnTurno.getHijo(posicionPorDondeBajar);
                }
            }
        }                
        if (NodoMVias.esNodoVacio(nodoEnTurno)) {
            throw new ExcepcionDatoNoExiste();  
        }
        Coctel CoctelAModificar = (Coctel) nodoEnTurno.getDato(buscarPosicionDeDatoEnNodo(nodoEnTurno, datoAModificar));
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
    public List<T> sucesoresInOrdenOrdenado(T dato) {
        List<T> listaDelRecorrido = new LinkedList<>();
        this.recorridoEnInOrden(this.raiz, dato, listaDelRecorrido);
        return listaDelRecorrido;
    }
    
    private void recorridoEnInOrden(NodoMVias<T> nodoAux, T datoABuscar, List<T> listaDelRecorrido) {
        if (NodoMVias.esNodoVacio(nodoAux)) {
            return;
        }
        for (int i = 0; i < nodoAux.nroDeDatosNoVacios(); i++) {
            recorridoEnInOrden(nodoAux.getHijo(i), datoABuscar, listaDelRecorrido);

            Coctel coctelDelNodo = (Coctel) nodoAux.getDato(i);
            Coctel coctelDelDatoABuscar = (Coctel) datoABuscar;
            String nombreDelCoctelDelNodo = coctelDelNodo.getNombre();
            String nombreDelDatoABuscar = coctelDelDatoABuscar.getNombre();

            if (esPrefijo(nombreDelDatoABuscar, nombreDelCoctelDelNodo)) {
                insertarOrdenado(listaDelRecorrido, nodoAux.getDato(i));
            }
        }
        recorridoEnInOrden(nodoAux.getHijo(nodoAux.nroDeDatosNoVacios()), datoABuscar, listaDelRecorrido);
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
}
