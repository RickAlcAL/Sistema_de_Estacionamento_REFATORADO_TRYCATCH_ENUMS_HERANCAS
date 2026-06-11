package Entities.Veiculo;

import Entities.Enum.TipoVeiculo;

public class Veiculo {

    protected String placa;
    protected TipoVeiculo tipo;

    public Veiculo(String placa, TipoVeiculo tipo) {
        this.placa = placa;
        this.tipo = tipo;
    }

    public Veiculo() {

    }

    // Getters e Setters
    public String getPlaca() {
        return placa;
    }

    public TipoVeiculo getTipo() {
        return tipo;
    }

}