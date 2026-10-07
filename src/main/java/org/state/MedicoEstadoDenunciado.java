package org.state;

public class MedicoEstadoDenunciado {
    private MedicoEstadoDenunciado() {};
    private static MedicoEstadoDenunciado instance = new MedicoEstadoDenunciado();
    public static MedicoEstadoDenunciado getInstance() { return instance; }

    public String getEstado() {
        return "Afastado";
    }

    public boolean contratar(Medico medico) {
        medico.setEstado(MedicoEstadoDenunciado.getInstance());
        return true;
    }
}
