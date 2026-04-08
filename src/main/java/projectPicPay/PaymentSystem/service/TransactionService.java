package projectPicPay.PaymentSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import projectPicPay.PaymentSystem.domain.Entity.Transaction;
import projectPicPay.PaymentSystem.domain.Entity.User;
import projectPicPay.PaymentSystem.domain.dtos.TransactionDTO;
import projectPicPay.PaymentSystem.repositories.TransactionRepository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Map;

@Service
public class TransactionService {

    @Autowired
    UserService userService;

    @Autowired
    TransactionRepository transactionRepository ;
    @Autowired
    private RestTemplate restTemplate;

    public void createTransaction(TransactionDTO transaction){

        User sender = this.userService.findUserById(transaction.senderId());
        User receiver = this.userService.findUserById(transaction.receiverId());

        userService.validateTransaction(sender, transaction.ammount());

        boolean isAuthorized = this.authorizeTransaction(sender, transaction.ammount());
        if (!this.authorizeTransaction(sender, transaction.ammount())){
         throw new RuntimeException("transacao nao autorizada");
        }

        Transaction newTransaction = new Transaction();
        newTransaction.setAmmount(transaction.ammount());
        newTransaction.setSender(sender);
        newTransaction.setReciver(receiver);
        newTransaction.setTimestamp(LocalDateTime.now());

        sender.setBalance( sender.getBalance().subtract(transaction.ammount()));
        receiver.setBalance(receiver.getBalance().add(transaction.ammount()));

        this.transactionRepository.save(newTransaction);
        this.userService.saveUser(sender);
        this.userService.saveUser(receiver);

    }

    public boolean authorizeTransaction(User sender, BigDecimal value){

        ResponseEntity<Map> authorizationResponse = restTemplate.getForEntity("//util.devi.tools/api/v2/authorize", Map.class);

            if (authorizationResponse.getStatusCode() == HttpStatus.OK && authorizationResponse.getBody().get("message") == "Autorizado") {
                String message = (String) authorizationResponse.getBody().get("message");
                return "Autorizado".equalsIgnoreCase(message);


        }else return false;
    }
}
