package radio1;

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