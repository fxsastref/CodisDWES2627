package cifpfbmoll.xavier.daw.dwes2627;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/productes")
public class ProducteController {

    private final ProducteService service;

    public ProducteController(ProducteService service) {
        this.service = service;
    }

    @GetMapping
    public String llista(Model model) {
        model.addAttribute("productes", service.tots());
        return "productes/llista";
    }

    @GetMapping("/{id}")
    public String detall(@PathVariable long id, Model model) {
        Producte producte = service.perId(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        model.addAttribute("producte", producte);
        return "productes/detall";
    }
}
