package projectPicPay.PaymentSystem.domain;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "shopkeeper")
@EqualsAndHashCode(of = "id")
@Getter
@Setter
public class shopkeeperEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String completeName;

    @Column(unique = true, nullable = false)
    private String cnpj;

    @Column(unique = true, nullable = false)
    private String email;

    private String passord;

    public shopkeeperEntity(long id, String completeName, String cnpj, String email, String passord){
        this.id = id;
        this.completeName = completeName;
        this.cnpj = cnpj;
        this.email = email;
        this.passord = passord;
    }
}
