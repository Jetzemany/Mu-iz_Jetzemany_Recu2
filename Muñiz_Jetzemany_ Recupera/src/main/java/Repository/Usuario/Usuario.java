package Repository.Usuario;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table
@Setter
@Getter
@NoArgsConstructor

public class Usuario {
    private Long id;
    private String nombre;
    private boolean activo;
}



