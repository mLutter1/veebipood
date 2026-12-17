package ee.magnus.veebipood.mapper;

import ee.magnus.veebipood.dto.supplier.Supplier1Product;
import ee.magnus.veebipood.dto.supplier.Supplier2Product;
import ee.magnus.veebipood.dto.supplier.BothSupplierProducts;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface SupplierMapper {
    @Mapping(source = "rating.rate", target = "rating")
    BothSupplierProducts supplier1ProductToBothSupplierProducts(Supplier1Product supplier1Product);

    @Mapping(source = "thumbnail", target = "image")
    BothSupplierProducts supplier2ProductToBothSupplierProducts(Supplier2Product supplier2Product);
}