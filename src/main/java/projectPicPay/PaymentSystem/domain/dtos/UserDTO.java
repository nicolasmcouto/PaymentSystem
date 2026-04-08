package projectPicPay.PaymentSystem.domain.dtos;

import projectPicPay.PaymentSystem.domain.Enums.UserType;

import java.math.BigDecimal;

public record UserDTO(String firstName, String lastName, String document, String email, String password,
                      BigDecimal balance, UserType userType) {
}
