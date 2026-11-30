package org.state;

public class MedicoEstadoContratado extends MedicoEstado {
    private MedicoEstadoContratado() {};
    private static MedicoEstadoContratado instance = new MedicoEstadoContratado();
    public static MedicoEstadoContratado getInstance() { return instance; }

    public String getEstado() {
        return "Contratado";
    }

    public boolean demitir(Medico medico) {
        medico.setEstado(MedicoEstadoDemitido.getInstance());
        return true;
    }

    public boolean afastar(Medico medico) {
        medico.setEstado(MedicoEstadoAfastado.getInstance());
        return true;
    }

    public boolean denunciar(Medico medico) {
        medico.setEstado(MedicoEstadoDenunciado.getInstance());
        return true;
    }

    public boolean bonificar(Medico medico) {
        medico.setEstado(MedicoEstadoBonificado.getInstance());
        return true;
    }

    public boolean transferir(Medico medico) {
        medico.setEstado(MedicoEstadoTransferido.getInstance());
        return true;
    }
}