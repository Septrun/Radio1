package radio1;

/**
 * Implementación de la radio.
 * Maneja lógica y el almacenamiento en arreglos.
 */

public class MiRadio implements IRadio {
    private boolean encendido = false;
    private boolean esAM = true; 
    private int estacionAM = 530;
    private double estacionFM = 87.9;
    
/** Arreglos para memorizar 12 estaciones. */
    private int[] botonesAM = new int[12];
    private double[] botonesFM = new double[12];

    @Override
    public void prenderRadio() { this.encendido = true; }

    @Override
    public void apagarRadio() { this.encendido = false; }

    @Override
    public void cambiarAM() { this.esAM = true; }

    @Override
    public void cambiarFM() { this.esAM = false; }

    @Override
    public void avanzarEstacion() {
        if (!encendido) return;
        if (esAM) {
            estacionAM += 10;
            if (estacionAM > 1610) estacionAM = 530;
        } else {
            estacionFM += 0.2;
            estacionFM = Math.round(estacionFM * 10.0) / 10.0;
            if (estacionFM > 107.9) estacionFM = 87.9;
        }
    }

    @Override
    public void guardarEstacion(int boton) {
        if (!encendido || boton < 1 || boton > 12) return;
        if (esAM) botonesAM[boton - 1] = estacionAM;
        else botonesFM[boton - 1] = estacionFM;
    }

    @Override
    public void cargarEstacion(int boton) {
        if (!encendido || boton < 1 || boton > 12) return;
        if (esAM) {
            if (botonesAM[boton - 1] != 0) estacionAM = botonesAM[boton - 1];
        } else {
            if (botonesFM[boton - 1] != 0) estacionFM = botonesFM[boton - 1];
        }
    }

    @Override
    public boolean isEncendido() { return encendido; }

    @Override
    public String getFrecuenciaActual() {
        return esAM ? estacionAM + " AM" : estacionFM + " FM";
    }
}
