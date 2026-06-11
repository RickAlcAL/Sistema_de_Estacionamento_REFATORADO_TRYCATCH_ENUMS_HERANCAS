package Entities.Estacionamento;

import Entities.Enum.StatusVaga;
import Entities.Enum.TipoVeiculo;
import Entities.Veiculo.Veiculo;
import java.util.ArrayList;

public final class Estacionamento extends Veiculo{
    private StatusVaga[] vagas = {
            StatusVaga.DISPONIVEL,
            StatusVaga.DISPONIVEL,
            StatusVaga.DISPONIVEL,
            StatusVaga.OCUPADA,
            StatusVaga.MANUTENCAO // Exemplo de vaga que inicia em manutenção (3º estado)
    };
    private final ArrayList<Veiculo> veiculosEstacionados = new ArrayList<>();
    private final ArrayList<Integer> vagaOcupada = new ArrayList<>();

    public Estacionamento(String placa, TipoVeiculo tipo, StatusVaga[] vagas) {
        super(placa, tipo);
        this.vagas = vagas;
    }

    public Estacionamento(String placa, TipoVeiculo tipo) {
        super(placa, tipo);
    }

    public Estacionamento() {
        super();
    }

    // Getters e Setters
    public StatusVaga[] getVagas() {
        return vagas;
    }

    public ArrayList<Veiculo> getVeiculosEstacionados() {
        return veiculosEstacionados;
    }

    public ArrayList<Integer> getVagaOcupada() {
        return vagaOcupada;
    }


    // Método que exibe as vagas livres
    public String exibirVagas() {
        StringBuilder vagasDisponiveis = new StringBuilder("Vagas disponíveis:");
        for (int i = 0; i < vagas.length; i++) {
            if (vagas[i] == StatusVaga.DISPONIVEL) {
                vagasDisponiveis.append("\nVaga ").append(i);
            }
        }
        return vagasDisponiveis.toString();
    }

    // Verifica se a vaga está livre para uso
    public boolean verificarVaga(int vaga) {
        return vagas[vaga] == StatusVaga.DISPONIVEL;
    }

    // Registra a ocupação da vaga
    public void ocuparVaga(int vaga, Veiculo veiculo) {
        vagas[vaga] = StatusVaga.OCUPADA;
        veiculosEstacionados.add(veiculo);
        vagaOcupada.add(vaga);
    }

    // Libera a vaga voltando para DISPONIVEL
    public void desocuparVaga(int vaga) {
        vagas[vaga] = StatusVaga.DISPONIVEL;
    }

    // Verifica se o veículo já existe no sistema
    public boolean verificarVeiculo(String placaInput, TipoVeiculo tipoInput) {
        for (Veiculo v : veiculosEstacionados) {
            if (v.getPlaca().equalsIgnoreCase(placaInput) && v.getTipo() == tipoInput) {
                return true;
            }
        }
        return false;
    }

    // Retira o veículo
    public void retirarVeiculo(String placaInput, TipoVeiculo tipoInput) {
        for (int i = 0; i < veiculosEstacionados.size(); i++) {
            Veiculo v = veiculosEstacionados.get(i);

            if (v.getPlaca().equalsIgnoreCase(placaInput) && v.getTipo() == tipoInput) {
                int vagaLiberada = vagaOcupada.get(i);
                desocuparVaga(vagaLiberada);
                veiculosEstacionados.remove(i);
                vagaOcupada.remove(i);
                break;
            }
        }
    }
}