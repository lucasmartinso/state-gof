package org.state;

public class MedicoEstadoBonificado extends MedicoEstado {
    private MedicoEstadoBonificado() {};
    private static MedicoEstadoBonificado instance = new MedicoEstadoBonificado();
    public static MedicoEstadoBonificado getInstance() { return instance; }

    public String getEstado() {
        return "Bonificado";
    }

    public boolean contratar(Medico medico) {
        medico.setEstado(MedicoEstadoContratado.getInstance());
        return true;
    }

    public boolean denunciar(Medico medico) {
        medico.setEstado(MedicoEstadoDenunciado.getInstance());
        return true;
    }

    public boolean transferir(Medico medico) {
        medico.setEstado(MedicoEstadoTransferido.getInstance());
        return true;
    }
}