package org.state;

public class MedicoEstadoTransferido {
    private MedicoEstadoTransferido() {};
    private static MedicoEstadoTransferido instance = new MedicoEstadoTransferido();
    public static MedicoEstadoTransferido getInstance() { return instance; }

    public String getEstado() {
        return "Afastado";
    }

    public boolean contratar(Medico medico) {
        medico.setEstado(MedicoEstadoTransferido.getInstance());
        return true;
    }
}
