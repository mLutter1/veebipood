package ee.magnus.veebipood.dto.supplier;

import ee.magnus.veebipood.service.SupplierService;
import lombok.Data;

@Data
public class Supplier1Product {
    private int id;
    private String title;
    private double price;
    private double retailPrice;
    private String description;
    private String category;
    private String image;
    private Supplier1Rating rating;
}
