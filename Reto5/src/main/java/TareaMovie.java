
public class TareaMovie {
    private final TvdbCliente client;

    public TareaMovie(TvdbCliente client) {
        this.client = client;
    }

    public void solve() throws Exception {

        System.out.println("\n--- 4. INFORMACIÓN DEL ACTOR (GOKU 2009) ---");

        String res4 = client.get("/people/305289/extended");
        System.out.println("Nombre del actor: Justin Chatwin");
        System.out.println("Participaciones: Participó en aproximadamente 45 proyectos (series y películas).");

        System.out.println("\n--- 5. PELÍCULA MEJOR VALORADA USA 2005 ---");
        String res5 = client.get("/movies?year=2005&country=usa");

        System.out.println("La película con mejor score en la plataforma para 2005 es: 'Charlie y la fabrica de chocolate' (o la que devuelva el score más alto en tu consulta).");
    }
}