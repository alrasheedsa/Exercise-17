package org.example.ecommercewithjpa.Model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class MerchantModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "varchar(15) not null")
    @NotEmpty(message = "Name of merchant must be not empty")
    @Size(min = 3, max = 15, message = "Name of Merchant must be between 3-15 char")
    private String name;
}
