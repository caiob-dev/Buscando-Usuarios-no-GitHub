import Excecao.ErroConsultaUsuarioGit;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);
        String busca = "";

        List<Git> listaUsuariosGit = new ArrayList<>();

        ConsultaUsuario consultar = new ConsultaUsuario();

        GeradorDeArquivo geradorDeArquivo = new GeradorDeArquivo();

        while (true) {
            System.out.println("Digite o nome do usuário no GitHub para a busca! ");
            busca = leitura.nextLine();

            if (busca.equalsIgnoreCase("sair")) {
                break;
            }

            try {
                Git usuariosGit = consultar.buscarUsuario(busca);
                System.out.println(usuariosGit);
                listaUsuariosGit.add(usuariosGit);
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            } catch (ErroConsultaUsuarioGit e) {
                System.out.println(e.getMessage());
            }
        }

        try {
            geradorDeArquivo.gerarArquivosJson(listaUsuariosGit);
        } catch (IOException e) {
            System.out.println("Erro ao salvar e gerar arquivo com os dados de busca");
        }
    }
}
