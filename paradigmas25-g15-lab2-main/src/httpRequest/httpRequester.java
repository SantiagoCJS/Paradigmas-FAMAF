package httpRequest;  // Correcto

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/* Esta clase se encarga de realizar efectivamente el pedido de feed al servidor de noticias
 * Leer sobre como hacer una http request en java
 * https://www.baeldung.com/java-http-request
 * */

public class httpRequester {
	
	public String getFeedRss(String urlFeed){
		String feedRssXml = null;
		//creamos la solicitud http
		HttpRequest request = HttpRequest.newBuilder()
		.uri(URI.create(urlFeed))
		.GET()
		.build();

		//ahora creamos al cliente y enviamos la solicitud
		try{
			HttpClient client = HttpClient.newHttpClient();
			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

			//guardamos el cuerpo de la respuesta en feedRssXml
			feedRssXml = response.body();
			//System.out.println("Cuerpo de la respuesta (RSS): " + feedRssXml);
			}
        
        catch (IOException | InterruptedException e) {
        e.printStackTrace();  // Manejo de errores
        }

		return feedRssXml;
	}

	public String getFeedReedit(String urlFeed) {
		String feedReeditJson = null;
		HttpRequest request = HttpRequest.newBuilder()
		.uri(URI.create(urlFeed))
		.header("Accept","aplication/json")
		.GET()
		.build();

				//ahora creamos al cliente y enviamos la solicitud
		try{
			HttpClient client = HttpClient.newHttpClient();
			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

			//guardamos el cuerpo de la respuesta en feedReeditJson
			feedReeditJson = response.body();
			//System.out.println("Cuerpo de la respuesta: " + feedReeditJson);
			}
        
        catch (IOException | InterruptedException e) {
        e.printStackTrace();  // Manejo de errores
        }

		return feedReeditJson;
	}

	public File getFeedRssAsFile(String urlFeed) throws IOException {
        // Obtener el contenido del RSS
        String content = getFeedRss(urlFeed);

        // Crear un archivo temporal con extensión .xml
        File tempFile = File.createTempFile("feed-", ".xml");
        tempFile.deleteOnExit();

        // Escribir el contenido String en el archivo
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write(content);
        }

        return tempFile;
    }

	public File getFeedRedditAsFile(String urlFeed) throws IOException {
        // Obtener el contenido del Reddit
        String content = getFeedReedit(urlFeed);

        // Crear un archivo temporal con extensión .json
        File tempFile = File.createTempFile("feed-", ".json");
        tempFile.deleteOnExit();

        // Escribir el contenido String en el archivo
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(tempFile))) {
            writer.write(content);
        }

        return tempFile;
    }

}
