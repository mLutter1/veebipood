package ee.magnus.veebipood.dto;

import ee.magnus.veebipood.entity.SubCategory;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
@Data // teeb sama mis @Getter ja kõikk need muud
public class AddProductDto {
    private String name;
    private BigDecimal price;
    private Boolean active;
    private String image;
    private String description;
    private Integer stock;
    private Long subCategoryId;
}
