package projectPicPay.PaymentSystem.domain.Transactions;

import jakarta.persistence.*;
import lombok.*;
import projectPicPay.PaymentSystem.domain.User.User;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity(name="transactions")
@Table(name="transactions")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of="id")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private BigDecimal ammount;

    @ManyToOne
    @JoinColumn(name="sender_id")
    private User sender;

    @ManyToOne
    @JoinColumn(name="reciver_id")
    private User reciver;

    private LocalDateTime timestamp;
}
