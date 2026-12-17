package ee.magnus.veebipood.repository;


import ee.magnus.veebipood.entity.SubCategory;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface SubCategoryRepository extends JpaRepository<SubCategory, Long> {


    List<SubCategory> findByMainCategory_Id(Long id);
}
