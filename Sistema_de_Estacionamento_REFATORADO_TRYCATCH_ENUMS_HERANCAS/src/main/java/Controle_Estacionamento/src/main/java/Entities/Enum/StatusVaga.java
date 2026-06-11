package Entities.Enum;

public enum StatusVaga {
        DISPONIVEL ("Vaga disponivel"),
        OCUPADA ("Vaga ocupada"),
        MANUTENCAO ("Vaga em manutenção");

        private final String msgUsuario;


        StatusVaga (String msgUsuario){
            this.msgUsuario = msgUsuario;
        }

    public String getMsgUsuario() {
        return msgUsuario;
    }
}
