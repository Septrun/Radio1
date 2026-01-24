package radio1;

/**
 * Interfaz que define el comportamiento estándar de una radio.
 * Permite controlar el encendido, el cambio de banda, la sintonía y la memoria.
 */

public interface IRadio {
    void prenderRadio();
    void apagarRadio();
    void avanzarEstacion();
    void guardarEstacion(int numeroboton);
    void cargarEstacion(int numeroBoton);
    void cambiarFM();
    void cambiarAM();

    boolean isEncendido();
    String getFrecuenciaActual();
}
