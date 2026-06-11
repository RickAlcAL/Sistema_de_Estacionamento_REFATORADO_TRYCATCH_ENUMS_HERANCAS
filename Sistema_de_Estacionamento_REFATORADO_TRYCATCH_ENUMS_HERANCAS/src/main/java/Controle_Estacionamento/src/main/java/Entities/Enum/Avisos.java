package Entities.Enum;

public enum Avisos {
    CONFIRMADO ("Ação confirmada"),
    SAIDA("Encerrando aguarde..."),
    ERRO ("Erro... tente novamente"),
    AUTENTICACAO ("Insira um valor valido !!!");

    private final String user;

    Avisos (String user) {
        this.user = user;
    }

    public String getUser() {
        return user;
    }
}
