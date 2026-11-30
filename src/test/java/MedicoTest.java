import org.state.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MedicoTest {

    Medico medico;

    @BeforeEach
    void setUp() {
        medico = new Medico();
    }

    @Test
    void deveIniciarContratado() {
        assertEquals("Contratado", medico.getNomeEstado());
    }

    // Medico contratado

    @Test
    void naoDeveContratarMedicoContratado() {
        medico.setEstado(MedicoEstadoContratado.getInstance());
        assertFalse(medico.contratar());
    }

    @Test
    void deveDemitirMedicoContratado() {
        medico.setEstado(MedicoEstadoContratado.getInstance());
        assertTrue(medico.demitir());
        assertEquals(MedicoEstadoDemitido.getInstance(), medico.getEstado());
    }

    @Test
    void deveAfastarMedicoContratado() {
        medico.setEstado(MedicoEstadoContratado.getInstance());
        assertTrue(medico.afastar());
        assertEquals(MedicoEstadoAfastado.getInstance(), medico.getEstado());
    }

    @Test
    void deveDenunciarMedicoContratado() {
        medico.setEstado(MedicoEstadoContratado.getInstance());
        assertTrue(medico.denunciar());
        assertEquals(MedicoEstadoDenunciado.getInstance(), medico.getEstado());
    }

    @Test
    void deveBonificarMedicoContratado() {
        medico.setEstado(MedicoEstadoContratado.getInstance());
        assertTrue(medico.bonificar());
        assertEquals(MedicoEstadoBonificado.getInstance(), medico.getEstado());
    }

    @Test
    void deveTransferirMedicoContratado() {
        medico.setEstado(MedicoEstadoContratado.getInstance());
        assertTrue(medico.transferir());
        assertEquals(MedicoEstadoTransferido.getInstance(), medico.getEstado());
    }

    // Medico afastado

    @Test
    void deveContratarMedicoAfastado() {
        medico.setEstado(MedicoEstadoAfastado.getInstance());
        assertTrue(medico.contratar());
        assertEquals(MedicoEstadoContratado.getInstance(), medico.getEstado());
    }

    @Test
    void deveDemitirMedicoAfastado() {
        medico.setEstado(MedicoEstadoAfastado.getInstance());
        assertTrue(medico.demitir());
        assertEquals(MedicoEstadoDemitido.getInstance(), medico.getEstado());
    }

    @Test
    void naoDeveAfastarMedicoAfastado() {
        medico.setEstado(MedicoEstadoAfastado.getInstance());
        assertFalse(medico.afastar());
    }

    @Test
    void naoDeveDenunciarMedicoAfastado() {
        medico.setEstado(MedicoEstadoAfastado.getInstance());
        assertFalse(medico.denunciar());
    }

    @Test
    void naoDeveBonificarMedicoAfastado() {
        medico.setEstado(MedicoEstadoAfastado.getInstance());
        assertFalse(medico.bonificar());
    }

    @Test
    void naoDeveTransferirMedicoAfastado() {
        medico.setEstado(MedicoEstadoAfastado.getInstance());
        assertFalse(medico.transferir());
    }

    // Medico denunciado

    @Test
    void naoDeveContratarMedicoDenunciado() {
        medico.setEstado(MedicoEstadoDenunciado.getInstance());
        assertFalse(medico.contratar());
    }

    @Test
    void deveDemitirMedicoDenunciado() {
        medico.setEstado(MedicoEstadoDenunciado.getInstance());
        assertTrue(medico.demitir());
        assertEquals(MedicoEstadoDemitido.getInstance(), medico.getEstado());
    }

    @Test
    void deveAfastarMedicoDenunciado() {
        medico.setEstado(MedicoEstadoDenunciado.getInstance());
        assertTrue(medico.afastar());
        assertEquals(MedicoEstadoAfastado.getInstance(), medico.getEstado());
    }

    @Test
    void naoDeveDenunciarMedicoDenunciado() {
        medico.setEstado(MedicoEstadoDenunciado.getInstance());
        assertFalse(medico.denunciar());
    }

    @Test
    void naoDeveBonificarMedicoDenunciado() {
        medico.setEstado(MedicoEstadoDenunciado.getInstance());
        assertFalse(medico.bonificar());
    }

    @Test
    void naoDeveTransferirMedicoDenunciado() {
        medico.setEstado(MedicoEstadoDenunciado.getInstance());
        assertFalse(medico.transferir());
    }

    // Medico bonificado

    @Test
    void deveContratarMedicoBonificado() {
        medico.setEstado(MedicoEstadoBonificado.getInstance());
        assertTrue(medico.contratar());
        assertEquals(MedicoEstadoContratado.getInstance(), medico.getEstado());
    }

    @Test
    void naoDeveDemitirMedicoBonificado() {
        medico.setEstado(MedicoEstadoBonificado.getInstance());
        assertFalse(medico.demitir());
    }

    @Test
    void naoDeveAfastarMedicoBonificado() {
        medico.setEstado(MedicoEstadoBonificado.getInstance());
        assertFalse(medico.afastar());
    }

    @Test
    void deveDenunciarMedicoBonificado() {
        medico.setEstado(MedicoEstadoBonificado.getInstance());
        assertTrue(medico.denunciar());
        assertEquals(MedicoEstadoDenunciado.getInstance(), medico.getEstado());
    }

    @Test
    void naoDeveBonificarMedicoBonificado() {
        medico.setEstado(MedicoEstadoBonificado.getInstance());
        assertFalse(medico.bonificar());
    }

    @Test
    void deveTransferirMedicoBonificado() {
        medico.setEstado(MedicoEstadoBonificado.getInstance());
        assertTrue(medico.transferir());
        assertEquals(MedicoEstadoTransferido.getInstance(), medico.getEstado());
    }

    // Medico transferido

    @Test
    void naoDeveContratarMedicoTransferido() {
        medico.setEstado(MedicoEstadoTransferido.getInstance());
        assertFalse(medico.contratar());
    }

    @Test
    void naoDeveDemitirMedicoTransferido() {
        medico.setEstado(MedicoEstadoTransferido.getInstance());
        assertFalse(medico.demitir());
    }

    @Test
    void naoDeveAfastarMedicoTransferido() {
        medico.setEstado(MedicoEstadoTransferido.getInstance());
        assertFalse(medico.afastar());
    }

    @Test
    void naoDeveDenunciarMedicoTransferido() {
        medico.setEstado(MedicoEstadoTransferido.getInstance());
        assertFalse(medico.denunciar());
    }

    @Test
    void naoDeveBonificarMedicoTransferido() {
        medico.setEstado(MedicoEstadoTransferido.getInstance());
        assertFalse(medico.bonificar());
    }

    @Test
    void naoDeveTransferirMedicoTransferido() {
        medico.setEstado(MedicoEstadoTransferido.getInstance());
        assertFalse(medico.transferir());
    }

    // Medico demitido

    @Test
    void deveContratarMedicoDemitido() {
        medico.setEstado(MedicoEstadoDemitido.getInstance());
        assertTrue(medico.contratar());
        assertEquals(MedicoEstadoContratado.getInstance(), medico.getEstado());
    }

    @Test
    void naoDeveDemitirMedicoDemitido() {
        medico.setEstado(MedicoEstadoDemitido.getInstance());
        assertFalse(medico.demitir());
    }

    @Test
    void naoDeveAfastarMedicoDemitido() {
        medico.setEstado(MedicoEstadoDemitido.getInstance());
        assertFalse(medico.afastar());
    }

    @Test
    void naoDeveDenunciarMedicoDemitido() {
        medico.setEstado(MedicoEstadoDemitido.getInstance());
        assertFalse(medico.denunciar());
    }

    @Test
    void naoDeveBonificarMedicoDemitido() {
        medico.setEstado(MedicoEstadoDemitido.getInstance());
        assertFalse(medico.bonificar());
    }

    @Test
    void naoDeveTransferirMedicoDemitido() {
        medico.setEstado(MedicoEstadoDemitido.getInstance());
        assertFalse(medico.transferir());
    }

}