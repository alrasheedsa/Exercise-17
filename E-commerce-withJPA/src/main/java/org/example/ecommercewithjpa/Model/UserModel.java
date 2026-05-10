package org.example.ecommercewithjpa.Model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Check(constraints = "role IN ('Admin', 'Customer')")
public class UserModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @Column(columnDefinition = "varchar(20) not null unique")
    @NotEmpty(message = "Username must be not empty")
    @Size(min = 5, max = 20, message = "Username must be between 5-20 char")
    private String username;

    @Column(columnDefinition = "varchar(30) not null")
    @NotEmpty(message = "Password must be not empty")
    @Size(min = 8, max = 30, message = "Password must be between 6-30 char")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@#$%^&+=]).{8,30}$", message = "Enter Strong Password")
    private String password;

    @Column(columnDefinition = "varchar(40) not null unique")
    @NotEmpty(message = "Email must be not empty")
    @Size(max = 40, message = "Email must be maximum 40 char")
    @Email(message = "Enter Valid email (example@gmail.com)")
    private String email;

    @Column(columnDefinition = "varchar(8) not null")
    @NotEmpty(message = "Role must be not empty")
    @Pattern(regexp = "^(?i)(Admin|Customer)$", message = "Role must be -Admin- or -Customer-")
    private String role;


    @Column(columnDefinition = "int not null")
    @NotNull(message = "Balance must be not null")
    @PositiveOrZero(message = "Balance must be positive or zero number")
    private Integer balance;
}
