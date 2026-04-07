package projectPicPay.PaymentSystem.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import projectPicPay.PaymentSystem.domain.User.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User , Long> {

    Optional<User> findUserByDocument(String document);

    Optional<User> findUserById(String document);

}
