package org.example.ecommercewithjpa.Model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class ProductModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(columnDefinition = "varchar(20) not null")
    @NotEmpty(message = "Name Of product must be not empty")
    @Size(min = 3, max = 20, message = "Name of product must be between 3-20 char")
    private String name;

    @Column(columnDefinition = "int not null")
    @NotNull(message = "Price must be not null")
    @PositiveOrZero(message = "Price must be zero or positive number")
    private Integer price;


    @Column(columnDefinition = "int not null")
    @NotNull(message = "Category ID Must be not null")
    @Positive(message = "Category ID Must be positive number")
    private Integer categoryId;

    @Column(columnDefinition = "int default 0 not null")
    private Integer salesCount = 0;
}
