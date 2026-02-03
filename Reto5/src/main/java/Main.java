
public class Main {
    public static void main(String[] args) {
        try {
            System.out.println("Iniciando Reto 5...");
            String token = TvdbAutenticador.getToken();
            TvdbCliente client = new TvdbCliente(token);

            new DragonBallTarea(client).solve();
            new TareaMovie(client).solve();

        } catch (Exception e) {
            System.err.println("Error ejecutando el reto: " + e.getMessage());
        }
    }
}