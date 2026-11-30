package org.state;

public class Medico {
    private String nome;
    private String crm;
    private MedicoEstado estado;

    public Medico() {
        this.estado = MedicoEstadoContratado.getInstance();
    }

    public void setEstado(MedicoEstado estado) {
        this.estado = estado;
    }

    public boolean contratar() {
        return estado.contratar(this);
    }

    public boolean demitir() {return estado.demitir(this);}

    public boolean afastar() {
        return estado.afastar(this);
    }

    public boolean denunciar() { return estado.denunciar(this);}

    public boolean bonificar() {return estado.bonificar(this);}

    public boolean transferir() { return estado.transferir(this);}

    public String getNomeEstado() {return estado.getEstado();}

    public String getNome() { return this.nome;}

    public String getCrm() { return this.crm;}

    public void setNome(String nome) { this.nome = nome;}

    public void setCrm(String crm) { this.crm = crm;}

    public MedicoEstado getEstado() { return estado; }
}