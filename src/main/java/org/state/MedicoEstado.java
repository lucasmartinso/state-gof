package org.state;

public abstract class MedicoEstado {
    public abstract String getEstado();

    public boolean contratar(Medico medico) {
        return false;
    }

    public boolean demitir(Medico medico) {
        return false;
    }

    public boolean afastar(Medico medico) {
        return false;
    }

    public boolean denunciar(Medico medico) { return false;}

    public boolean bonificar(Medico medico) {return false;}

    public boolean transferir(Medico medico) {
        return false;
    }
}
