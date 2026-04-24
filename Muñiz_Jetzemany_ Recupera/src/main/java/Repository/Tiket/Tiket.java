package Repository.Tiket;


import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table (name = "Tiket")
@Setter
@Getter
@NoArgsConstructor

public class Tiket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)

    private double tiket;

    @ManyToOne
    @JoinColumns(nombre)

}
