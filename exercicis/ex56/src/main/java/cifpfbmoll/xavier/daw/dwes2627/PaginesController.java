package cifpfbmoll.xavier.daw.dwes2627;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PaginesController {
    @GetMapping("/login") public String login() { return "login"; }
    @GetMapping("/privat") public String privat() { return "privat"; }
}
