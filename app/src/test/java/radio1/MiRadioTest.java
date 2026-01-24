package radio1;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class MiRadioTest {

    @Test
    public void testCambioBanda() {
        MiRadio radio = new MiRadio();
        radio.prenderRadio();
        radio.cambiarFM();
        assertTrue(radio.getFrecuenciaActual().contains("FM"));
    }

    @Test
    public void testLimiteAM() {
        MiRadio radio = new MiRadio();
        radio.prenderRadio();
        radio.cambiarAM();
        for(int i=0; i<108; i++) radio.avanzarEstacion(); 
        radio.avanzarEstacion();
        assertEquals("530 AM", radio.getFrecuenciaActual());
    }

    @Test
    public void testGuardarBoton() {
        MiRadio radio = new MiRadio();
        radio.prenderRadio();
        radio.cambiarFM();
        radio.avanzarEstacion();
        radio.guardarEstacion(1);
        radio.avanzarEstacion();
        radio.cargarEstacion(1);
        assertEquals("88.1 FM", radio.getFrecuenciaActual());
    }
}
