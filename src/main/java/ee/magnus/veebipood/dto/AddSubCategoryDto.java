package ee.magnus.veebipood.dto;

import lombok.Data;

@Data
public class AddSubCategoryDto {
    private String name;
    private Long mainCategoryId;
}
