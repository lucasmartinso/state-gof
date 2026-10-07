package org.state;

public class MedicoEstadoContratado extends MedicoEstado {
    private MedicoEstadoContratado() {};
    private static MedicoEstadoContratado instance = new MedicoEstadoContratado();
    public static MedicoEstadoContratado getInstance() { return instance; }

    public String getEstado() {
        return "Contratado";
    }

    public boolean contratar(Medico medico) {
        medico.setEstado(MedicoEstadoContratado.getInstance());
        return true;
    }
}
