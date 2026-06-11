package Entities.Enum;

public enum TipoVeiculo {
    CARRO ("Carro selecionado"),
    MOTO ("Moto selecionado"),
    CAMINHAO ("Caminhão selecionado");

    private final String msgUser;

    TipoVeiculo (String msgUser){
        this.msgUser = msgUser;
    }

    public String getMsguser() {
        return msgUser;
    }
}