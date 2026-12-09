import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.jar.JarException;

public class ApiCep {
    HttpClient client = HttpClient.newHttpClient();

    public String GetCep(String cep) throws IOException,InterruptedException {
        String cepFormat = cep.replaceAll("\\D", "");
        URI uri = URI.create("https://viacep.com.br/ws/" + cepFormat + "/json/");
        HttpRequest request = HttpRequest.newBuilder(uri).GET().build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() != 200) {
            throw new IOException("Erro ao consultar o CEP. Status: " + response.statusCode());
        }
        return response.body();
    }
}
