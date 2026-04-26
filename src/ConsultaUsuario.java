import Excecao.ErroConsultaUsuarioGit;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ConsultaUsuario {
    public Git buscarUsuario(String git) throws ErroConsultaUsuarioGit {

        URI uri = URI.create("https://api.github.com/users/" + git);

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(uri)
                .header("Accept", "application/vnd.github.v3+json")
                .build();

        try {
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 404) {
                throw new ErroConsultaUsuarioGit("Não foi possível encontrar usuário com este nome");
            }

            String json = response.body();

            return new Gson().fromJson(json, Git.class);
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException("Não foi possível obter usuário a partir da busca");
        }
    }
}
