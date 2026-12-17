package ee.magnus.veebipood.controller;

import ee.magnus.veebipood.dto.AddSubCategoryDto;
import ee.magnus.veebipood.entity.SubCategory;
import ee.magnus.veebipood.mapper.SubCategoryMapper;
import ee.magnus.veebipood.repository.SubCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class SubCategoryController {

    private final SubCategoryRepository subCategoryRepository;
    private final SubCategoryMapper subCategoryMapper;

    @GetMapping("sub-categories")
    public List<SubCategory> getCategories() {
        return subCategoryRepository.findAll();
    }

    @GetMapping("sub-categories-by-main-category")
    public List<SubCategory> getCategoriesByMainCategory(@RequestParam Long mainCategoryId) {
        return subCategoryRepository.findByMainCategory_Id(mainCategoryId);
    }


    @PostMapping("sub-categories")
    public SubCategory saveCategory(@RequestBody AddSubCategoryDto addSubCategoryDto){
        if (addSubCategoryDto.getName() == null || addSubCategoryDto.getName().isBlank()) {
            throw new RuntimeException("Category can't have ID when adding");
        }
        SubCategory subCategory = subCategoryMapper.addSubCategoryDtoToSubCategory(addSubCategoryDto);
        return subCategoryRepository.save(subCategory);
    }

    @DeleteMapping("sub-categories/{id}")
    public List<SubCategory> deleteCategory(@PathVariable Long id) {
        subCategoryRepository.deleteById(id);
        return subCategoryRepository.findAll();
    }

}
