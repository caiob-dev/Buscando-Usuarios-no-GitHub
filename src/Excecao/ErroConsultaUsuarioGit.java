package Excecao;

public class ErroConsultaUsuarioGit extends Throwable {
    private String message;
    public ErroConsultaUsuarioGit(String message) {
        this.message = message;
    }

    @Override
    public String getMessage() {
        return this.message;
    }
}
