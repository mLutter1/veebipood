package ee.magnus.veebipood.dto.supplier;

import lombok.Data;

@Data
public class BothSupplierProducts {
    private int id;
    private String title;
    private String description;
    private String category;
    private double price;
    private double retailPrice;
    private double rating;
    private String image;
}