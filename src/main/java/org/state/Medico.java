package org.state;

public class Medico {
    public String nome;
    public String crm;
    private MedicoEstado estado;

    public Medico() {
        this.estado = MedicoEstadoContratado.getInstance();
    }

    public void setEstado(MedicoEstado medico) {
        this.estado = estado;
    }

    public boolean contratar(Medico medico) {
        return this.contratar(this);
    }

    public boolean demitir(Medico medico) {return this.demitir(this);}

    public boolean afastar(Medico medico) {
        return this.afastar(this);
    }

    public boolean denunciar(Medico medico) { return this.denunciar(this);}

    public boolean bonificar(Medico medico) {return this.bonificar(this);}

    public boolean transferir(Medico medico) { return this.transferir(this);}

    public String getNomeEstado() {return estado.getEstado();}

    public String getNome() { return this.nome;}

    public String getCrm() { return this.crm;}

    public void setNome(String nome) { this.nome = nome;}

    public void setCrm(String crm) { this.crm = crm;}

    public MedicoEstado getEstado() { return estado; }
}
