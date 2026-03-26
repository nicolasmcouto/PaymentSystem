package projectPicPay.PaymentSystem.domain;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "common")
@EqualsAndHashCode(of = "id")
@Getter
@Setter
public class commonEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String completeName;

    @Column(unique = true, nullable = false)
    private String cpf;

    @Column(unique = true, nullable = false)
    private String email;

    private String passord;

     public commonEntity(long id, String completeName, String cpf, String email, String passord){
         this.id = id;
         this.completeName = completeName;
         this.cpf = cpf;
         this.email = email;
         this.passord = passord;
     }
}
