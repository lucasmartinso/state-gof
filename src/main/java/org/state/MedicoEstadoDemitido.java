package org.state;

public class MedicoEstadoDemitido extends MedicoEstado {
    private MedicoEstadoDemitido() {};
    private static MedicoEstadoDemitido instance = new MedicoEstadoDemitido();
    public static MedicoEstadoDemitido getInstance() { return instance; }

    public String getEstado() {
        return "Demitido";
    }

    public boolean contratar(Medico medico) {
        medico.setEstado(MedicoEstadoContratado.getInstance());
        return true;
    }
}