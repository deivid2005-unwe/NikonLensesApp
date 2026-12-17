import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class LensService {
    private final LensRepository repository;

    public LensService(LensRepository repository) {
        this.repository = repository;
    }

    public List<Lens> getAll() throws SQLException {
        return repository.findAll();
    }

    public Optional<Lens> findById(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID трябва да е положително число.");
        }
        return repository.findById(id);
    }

    public boolean addLens(Lens lens) throws SQLException {
        validate(lens);
        return repository.insert(lens);
    }

    public boolean updateLens(Lens lens) throws SQLException {
        validate(lens);
        return repository.update(lens);
    }

    public boolean removeLens(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID трябва да е положително число.");
        }
        return repository.deleteById(id);
    }

    private void validate(Lens lens) {
        if (lens.getId() <= 0) {
            throw new IllegalArgumentException("ID трябва да е положително число.");
        }
        if (lens.getModel() == null || lens.getModel().isBlank()) {
            throw new IllegalArgumentException("Моделът не може да е празен.");
        }
        if (lens.getPrice() <= 0) {
            throw new IllegalArgumentException("Цената трябва да е положително число.");
        }
        if (lens.getQty() < 0) {
            throw new IllegalArgumentException("Количеството не може да е отрицателно.");
        }
    }
}