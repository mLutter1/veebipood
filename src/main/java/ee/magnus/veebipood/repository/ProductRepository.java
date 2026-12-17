package ee.magnus.veebipood.repository;

import ee.magnus.veebipood.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface ProductRepository extends JpaRepository<Product, Long> {


    List<Product> findBySubCategory_Id(Long id);
}
