package org.state;

public class MedicoEstadoTransferido extends MedicoEstado {
    private MedicoEstadoTransferido() {};
    private static MedicoEstadoTransferido instance = new MedicoEstadoTransferido();
    public static MedicoEstadoTransferido getInstance() { return instance; }

    public String getEstado() {
        return "Transferido";
    }
}