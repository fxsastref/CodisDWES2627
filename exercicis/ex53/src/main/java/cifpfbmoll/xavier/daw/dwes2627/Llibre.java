package cifpfbmoll.xavier.daw.dwes2627;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Llibre {
    @Id @GeneratedValue
    private Long id;
    @NotBlank
    private String titol;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitol() { return titol; }
    public void setTitol(String titol) { this.titol = titol; }
}
