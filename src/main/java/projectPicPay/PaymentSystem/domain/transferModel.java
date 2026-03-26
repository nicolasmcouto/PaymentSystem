package projectPicPay.PaymentSystem.domain;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import org.springframework.stereotype.Component;

@Component
public class transferModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private float value;

    private long payer;

    private long payee;

    public transferModel(long id, float value, long payer, long payee) {
        this.id = id;
        this.value = value;
        this.payer = payer;
        this.payee = payee;
    }
}
