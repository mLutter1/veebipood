package ee.magnus.veebipood.mapper;

import ee.magnus.veebipood.dto.AddProductDto;
import ee.magnus.veebipood.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(source = "subCategoryId", target = "subCategory.id")
    Product addProductDtoToProduct(AddProductDto addProductDto);
    //SimpleDestination sourceToDestination(SimpleSource source);
    //SimpleSource destinationToSource(SimpleDestination destination);
}
