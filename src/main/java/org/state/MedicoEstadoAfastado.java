package org.state;

public class MedicoEstadoAfastado extends MedicoEstado {
    private MedicoEstadoAfastado() {};
    private static MedicoEstadoAfastado instance = new MedicoEstadoAfastado();
    public static MedicoEstadoAfastado getInstance() { return instance; }

    public String getEstado() {
        return "Afastado";
    }

    public boolean contratar(Medico medico) {
        medico.setEstado(MedicoEstadoContratado.getInstance());
        return true;
    }

    public boolean demitir(Medico medico) {
        medico.setEstado(MedicoEstadoDemitido.getInstance());
        return true;
    }
}