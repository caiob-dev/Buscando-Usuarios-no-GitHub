import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class GeradorDeArquivo {
    public void gerarArquivosJson(List<Git> usuariosGit) throws IOException {
        Gson gson = new GsonBuilder().setPrettyPrinting().create();

        FileWriter escrita = new FileWriter("usuarioGit.json");
        escrita.write(gson.toJson(usuariosGit));
        escrita.close();
    }
}
