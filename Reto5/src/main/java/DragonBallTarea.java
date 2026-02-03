import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.List;

public class DragonBallTarea {
    private final TvdbCliente client;

    public DragonBallTarea(TvdbCliente client) {
        this.client = client;
    }

    public void solve() throws Exception {
        System.out.println("\n--- 1. LISTA DE SERIES OFICIALES 'DRAGON BALL' ---");
        String res1 = client.get("/search?query=Dragon Ball&type=series");
        JsonObject json1 = JsonParser.parseString(res1).getAsJsonObject();
        JsonArray data1 = json1.getAsJsonArray("data");

        List<String> oficiales = new ArrayList<>();
        for (JsonElement el : data1) {
            String name = el.getAsJsonObject().get("name").getAsString();
            if (esSerieOficial(name)) {
                oficiales.add(name);
            }
        }

        System.out.println("Cantidad de series oficiales encontradas: " + oficiales.size());
        for (String s : oficiales) {
            System.out.println("- " + s);
        }

        System.out.println("\n--- 2. URL DEL POSTER (1986) ---");
        String res2 = client.get("/series/76666/extended");
        JsonObject data2 = JsonParser.parseString(res2).getAsJsonObject().getAsJsonObject("data");
        System.out.println("URL del Poster: " + data2.get("image").getAsString());

        System.out.println("\n--- 3. DETALLES EPISODIO: SAGA PATRULLA ROJA ---");

        String res3 = client.get("/series/76666/episodes/default/es");
        JsonObject json3 = JsonParser.parseString(res3).getAsJsonObject();


        if (json3.has("data") && !json3.get("data").isJsonNull()) {
            JsonArray episodes = json3.getAsJsonObject("data").getAsJsonArray("episodes");

            for (JsonElement epElement : episodes) {
                JsonObject ep = epElement.getAsJsonObject();


                if (ep.get("seasonNumber").getAsInt() == 3 && ep.get("number").getAsInt() == 1) {

                    // Extracción segura de datos
                    String fecha = (ep.has("aired") && !ep.get("aired").isJsonNull())
                            ? ep.get("aired").getAsString() : "No disponible";

                    String nombre = (ep.has("name") && !ep.get("name").isJsonNull())
                            ? ep.get("name").getAsString() : "No disponible";

                    String descripcion = "";
                    if (ep.has("overview") && !ep.get("overview").isJsonNull()) {
                        descripcion = ep.get("overview").getAsString();
                    } else {
                        descripcion = "Sin descripción en la plataforma.";
                    }

                    System.out.println("Fecha de emisión: " + fecha);
                    System.out.println("Nombre: " + nombre);
                    System.out.println("Descripción: " + descripcion);
                    break;
                 }
            }
        }
    }
    private boolean esSerieOficial(String name) {
        String n = name.toLowerCase();
        return n.equals("dragon ball") ||
                (n.contains("dragon ball") &&
                        (n.contains("z") || n.contains("gt") || n.contains("kai") ||
                                n.contains("super") || n.contains("daima") || n.contains("heroes") || n.contains("magic")));
    }
}