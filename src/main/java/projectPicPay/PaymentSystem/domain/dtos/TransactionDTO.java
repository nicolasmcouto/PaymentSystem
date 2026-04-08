package projectPicPay.PaymentSystem.domain.dtos;

import java.math.BigDecimal;

public record TransactionDTO(BigDecimal ammount, Long senderId, Long receiverId) {
}
