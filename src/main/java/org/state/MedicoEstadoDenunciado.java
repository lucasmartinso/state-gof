package org.state;

public class MedicoEstadoDenunciado extends MedicoEstado {
    private MedicoEstadoDenunciado() {};
    private static MedicoEstadoDenunciado instance = new MedicoEstadoDenunciado();
    public static MedicoEstadoDenunciado getInstance() { return instance; }

    public String getEstado() {
        return "Denunciado";
    }

    public boolean afastar(Medico medico) {
        medico.setEstado(MedicoEstadoAfastado.getInstance());
        return true;
    }

    public boolean demitir(Medico medico) {
        medico.setEstado(MedicoEstadoDemitido.getInstance());
        return true;
    }
}