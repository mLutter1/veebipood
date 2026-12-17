package ee.magnus.veebipood.controller;

import ee.magnus.veebipood.dto.AddProductDto;
import ee.magnus.veebipood.entity.Product;
import ee.magnus.veebipood.entity.SubCategory;
import ee.magnus.veebipood.mapper.ProductMapper;
import ee.magnus.veebipood.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class ProductController {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    //localhost:4444/products
    @GetMapping("products")
    public List<Product> getProducts(@RequestParam(required = false) Long subCategoryId) {
        if (subCategoryId == null || subCategoryId <= 0) {
            return productRepository.findAll();
        }
        return productRepository.findBySubCategory_Id(subCategoryId);
    }

    @GetMapping("products/{id}")
    public Product getOneProduct(@PathVariable Long id) {
        return productRepository.findById(id).orElseThrow();

    }

    @PostMapping("products")
    public Product saveProduct(@RequestBody AddProductDto addProductDto){
        if (addProductDto.getName() == null || addProductDto.getName().isBlank()) {
            throw new RuntimeException("Product must have a name when adding");
        }
        Product product = productMapper.addProductDtoToProduct(addProductDto);
        return productRepository.save(product);
    }

    @DeleteMapping("products/{id}")
    public List<Product> deleteProduct(@PathVariable Long id) {
        productRepository.deleteById(id);
        return productRepository.findAll();
    }
    @PutMapping("products")
    public Product editProduct(@RequestBody Product product) {
        if (product.getId() == null) {
            throw new RuntimeException("Product must have ID when editing");
        }
        return productRepository.save(product);
    }


    //Kui tooteid on väga palju tooteid siis ükshaaval returnimine

    @PatchMapping("products/{id}/decrease-stock")
    public List<Product> decreaseStock(@PathVariable Long id) {
        Product product = productRepository.findById(id).orElseThrow();
        product.setStock(product.getStock()-1);
        productRepository.save(product);
        return productRepository.findAll();
    }

    @PatchMapping("products/{id}/increase-stock")
    public List<Product> increaseStock(@PathVariable Long id) {
        Product product = productRepository.findById(id).orElseThrow();
        product.setStock(product.getStock()+1);
        productRepository.save(product);
        return productRepository.findAll();
    }

    @PatchMapping("products/{id}/active/{isActive}")
    public List<Product> setActive(@PathVariable Long id, @PathVariable Boolean isActive) {
        Product product = productRepository.findById(id).orElseThrow();
        product.setActive(isActive);
        productRepository.save(product);
        return productRepository.findAll();
    }


    //4444/products/change-active?id=1&
    @PatchMapping("products/change-active/")
    public List<Product> changeActive(@RequestParam Long id, Boolean isActive) {
        Product product = productRepository.findById(id).orElseThrow();
        product.setActive(isActive);
        productRepository.save(product);
        return productRepository.findAll();
    }
}

