package deteccion;

public interface Algoritmo {
    String codificar(String mensajeBinario);
    boolean verificar(String mensajeModificado, String originalCodificado);
    //hola;
}
