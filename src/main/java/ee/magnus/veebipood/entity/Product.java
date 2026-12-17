package ee.magnus.veebipood.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private BigDecimal price;
    private Boolean active;
    private String image;
    @Column(length = 1000)
    private String description;
    private Integer stock;
    @ManyToOne
    private SubCategory subCategory;

    //public String getName() {
    //    return name;
    //}

    //public BigDecimal getPrice() {
    //    // tee € -> $
    //    return price;
    //}

    //public Boolean getActive() {
    //    return active;
    //}

    //public String getImage() {
    //    return image;
    //}

    //public String getDescription() {
    //    return description;
    //}

    //public Integer getStock() {
    //    return stock;
    //}
}
