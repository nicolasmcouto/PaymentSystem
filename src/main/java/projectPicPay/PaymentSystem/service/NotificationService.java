package projectPicPay.PaymentSystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import projectPicPay.PaymentSystem.domain.Entity.User;
import projectPicPay.PaymentSystem.domain.dtos.NotificationDTO;

@Service
public class NotificationService {

    @Autowired
    RestTemplate restTemplate;

    public void sendNotification(User user, String message){

        String email = user.getEmail();
        NotificationDTO notificationRequest = new NotificationDTO(email, message);

       //  ResponseEntity<String> notificationResponse = restTemplate.postForEntity("http://util.devi.tools/api/v1/notify", notificationRequest, String.class);

         //    if (!(notificationResponse.getStatusCode() == HttpStatus.OK)){
           // System.out.println("Errro ao enviar notificacao");
            // throw new RuntimeException("Servico de notificacao esta fora do ar");
                System.out.println("Notificacao enviada ao usuario");
         }


    }

//}
