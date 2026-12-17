import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SqlServerLensRepository implements LensRepository {
    private final String url;

    public SqlServerLensRepository(String host, int port, String database, String user, String password) {
        this.url = String.format(
            "jdbc:sqlserver://%s:%d;databaseName=%s;encrypt=true;trustServerCertificate=true;user=%s;password=%s;",
            host, port, database, user, password
        );
    }

    private Connection openConnection() throws SQLException {
        return DriverManager.getConnection(url);
    }

    private Lens mapRow(ResultSet rs) throws SQLException {
        return new Lens(
            rs.getInt("id"),
            rs.getString("model"),
            rs.getString("mount"),
            rs.getString("lens_type"),
            rs.getDouble("price"),
            rs.getInt("qty"),
            rs.getString("status")
        );
    }

    @Override
    public List<Lens> findAll() throws SQLException {
        List<Lens> result = new ArrayList<>();
        String sql = "SELECT id, model, mount, lens_type, price, qty, status FROM lenses ORDER BY id";

        try (Connection conn = openConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                result.add(mapRow(rs));
            }
        }
        return result;
    }

    @Override
    public Optional<Lens> findById(int id) throws SQLException {
        String sql = "SELECT id, model, mount, lens_type, price, qty, status FROM lenses WHERE id = ?";

        try (Connection conn = openConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                return rs.next() ? Optional.of(mapRow(rs)) : Optional.empty();
            }
        }
    }

    @Override
    public boolean insert(Lens lens) throws SQLException {
        String sql = "INSERT INTO lenses (id, model, mount, lens_type, price, qty) VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = openConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, lens.getId());
            pstmt.setString(2, lens.getModel());
            pstmt.setString(3, lens.getMount());
            pstmt.setString(4, lens.getLensType());
            pstmt.setDouble(5, lens.getPrice());
            pstmt.setInt(6, lens.getQty());
            return pstmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean update(Lens lens) throws SQLException {
        String sql = "UPDATE lenses SET model = ?, mount = ?, lens_type = ?, price = ?, qty = ? WHERE id = ?";

        try (Connection conn = openConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, lens.getModel());
            pstmt.setString(2, lens.getMount());
            pstmt.setString(3, lens.getLensType());
            pstmt.setDouble(4, lens.getPrice());
            pstmt.setInt(5, lens.getQty());
            pstmt.setInt(6, lens.getId());
            return pstmt.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteById(int id) throws SQLException {
        String sql = "DELETE FROM lenses WHERE id = ?";

        try (Connection conn = openConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }
}