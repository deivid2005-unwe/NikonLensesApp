import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        LensRepository repository = new SqlServerLensRepository(
            "localhost",
            1433,
            "nikon_lenses_db",
            "sa",
            "admin"
        );
        LensService service = new LensService(repository);

        SwingUtilities.invokeLater(() -> new NikonLensesFrame(service).setVisible(true));
    }
}