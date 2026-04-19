package projectPicPay.PaymentSystem.domain.Entity;

import jakarta.persistence.*;
import lombok.*;
import projectPicPay.PaymentSystem.domain.Enums.UserType;
import projectPicPay.PaymentSystem.domain.dtos.UserDTO;

import java.math.BigDecimal;

@Entity(name="users")
@Table(name="users")
@EqualsAndHashCode(of="id")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;

    private String lastName;

    @Column(unique = true)
    private String document;

    @Column(unique = true)
    private String email;

    private String password;

    private BigDecimal balance;
    @Enumerated(EnumType.STRING)
    private UserType userType;

    public UserType getUserType() {
        return userType;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public void setUserType(UserType userType) {
        this.userType = userType;
    }

    public User(UserDTO DTO) {
        this.firstName = DTO.firstName();
        this.lastName = DTO.lastName();
        this.email = DTO.email();
        this.document = DTO.document();
        this.password = DTO.password();
        this.balance = DTO.balance();
        this.userType = DTO.userType();
    }

    public User() { 
    }
}
