package org.example.ecommercewithjpa.Model;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class MerchantStockModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "int not null")
    @NotNull(message = "Product ID Must be not null")
    @Positive(message = "Product ID Must be positive number")
    private Integer productId;


    @Column(columnDefinition = "int not null")
    @NotNull(message = "Merchant ID Must be not null")
    @Positive(message = "Merchant ID Must be positive number")
    private Integer merchantId;

    @Column(columnDefinition = "int not null")
    @NotNull(message = "Stock Must be not null")
    @Min(10)
    private Integer stock;

}
