package projectPicPay.PaymentSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import projectPicPay.PaymentSystem.domain.Entity.User;
import projectPicPay.PaymentSystem.domain.Enums.UserType;
import projectPicPay.PaymentSystem.domain.dtos.UserDTO;
import projectPicPay.PaymentSystem.repositories.UserRepository;

import java.math.BigDecimal;
import java.util.List;


@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

public void validateTransaction(User sender, BigDecimal ammount) {
    if (sender.getUserType() == UserType.MERCHANT) {
            throw new RuntimeException("Usuario do tipo lojista nao está autorizado a realizar transacao");
    }
    if(sender.getBalance().compareTo(ammount) < 0  ){
        throw new RuntimeException("O usuario nao tem saldo suficiente");
    }
}

public User findUserById(Long id){
    return this.userRepository.findUserById(id).orElseThrow(() -> new RuntimeException("Usuario nao encontrado"));
}

public User createUser(UserDTO userDTO){

    User newuser = new User(userDTO);
    this.saveUser(newuser);
    return newuser;
}

public void saveUser(User user){
    this.userRepository.save(user);
}


    public List<User> getAllUsers() {
    return this.userRepository.findAll();
    }

}
