package cifpfbmoll.xavier.daw.dwes2627;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/llibres")
public class LlibreController {
    private final LlibreRepo repo;

    public LlibreController(LlibreRepo repo) { this.repo = repo; }

    @GetMapping
    public String llista(Model model) {
        model.addAttribute("llibres", repo.findAll());
        return "llibres/llista";
    }

    @GetMapping("/nou")
    public String nou(Model model) {
        model.addAttribute("llibre", new Llibre());
        return "llibres/form";
    }

    @PostMapping
    public String desa(@Valid @ModelAttribute("llibre") Llibre llibre, BindingResult result) {
        if (result.hasErrors()) {
            return "llibres/form";
        }
        repo.save(llibre);
        return "redirect:/llibres";
    }
}
