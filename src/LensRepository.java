import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface LensRepository {
    List<Lens> findAll() throws SQLException;
    Optional<Lens> findById(int id) throws SQLException;
    boolean insert(Lens lens) throws SQLException;
    boolean update(Lens lens) throws SQLException;
    boolean deleteById(int id) throws SQLException;
}