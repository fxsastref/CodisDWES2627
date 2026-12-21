package cifpfbmoll.xavier.daw.dwes2627;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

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

}
