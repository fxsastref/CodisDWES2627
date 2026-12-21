package cifpfbmoll.xavier.daw.dwes2627;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ProducteService {

    private final List<Producte> productes = List.of(
            new Producte(1, "Teclat", 29.95, 5),
            new Producte(2, "Ratolí", 14.50, 0),
            new Producte(3, "Monitor", 179.00, 2));

    public List<Producte> tots() {
        return productes;
    }

    public Optional<Producte> perId(long id) {
        return productes.stream().filter(p -> p.id() == id).findFirst();
    }

    public List<Producte> cerca(String text) {
        String q = text.strip().toLowerCase();
        return productes.stream()
                .filter(p -> p.nom().toLowerCase().contains(q))
                .toList();
    }
}
