package projectPicPay.PaymentSystem.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import projectPicPay.PaymentSystem.domain.Entity.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}
