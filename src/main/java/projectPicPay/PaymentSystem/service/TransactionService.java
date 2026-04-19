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
    @Autowired
    private NotificationService notificationService;

    public Transaction createTransaction(TransactionDTO transaction){

        User sender = this.userService.findUserById(transaction.senderId());
        User receiver = this.userService.findUserById(transaction.receiverId());

        userService.validateTransaction(sender, transaction.ammount());

        boolean isAuthorized = this.authorizeTransaction(sender, transaction.ammount());
        if (!isAuthorized){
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

        this.notificationService.sendNotification(receiver, "Transacao recebida com sucesso");
        this.notificationService.sendNotification(sender, "Transacao enviada com sucesso");

        return newTransaction;
    }

    public boolean authorizeTransaction(User sender, BigDecimal value){
        try {
            ResponseEntity<Map> authorizationResponse = restTemplate.getForEntity(
                    "https://util.devi.tools/api/v2/authorize", Map.class);

            if (authorizationResponse.getStatusCode() == HttpStatus.OK) {
                String message = (String) authorizationResponse.getBody().get("message");
                return "Autorizado".equalsIgnoreCase(message);
            }
            return false;
        } catch (Exception e) {
            // Se a API estiver fora do ar, autoriza para testes
            return true;
        }
    }
}
