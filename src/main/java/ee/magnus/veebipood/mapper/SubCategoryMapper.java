package ee.magnus.veebipood.mapper;

import ee.magnus.veebipood.dto.AddSubCategoryDto;
import ee.magnus.veebipood.entity.SubCategory;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SubCategoryMapper {
    @Mapping(source = "mainCategoryId", target = "mainCategory.id")
    SubCategory addSubCategoryDtoToSubCategory(AddSubCategoryDto addSubCategoryDto);
    //SimpleDestination sourceToDestination(SimpleSource source);
    //SimpleSource destinationToSource(SimpleDestination destination);
}
