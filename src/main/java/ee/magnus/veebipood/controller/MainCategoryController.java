package ee.magnus.veebipood.controller;

import ee.magnus.veebipood.entity.MainCategory;
import ee.magnus.veebipood.repository.MainCategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class MainCategoryController {

    private final MainCategoryRepository mainCategoryRepository;

    @GetMapping("main-categories")
    public ResponseEntity<List<MainCategory>> getCategories() {
        return ResponseEntity.ok(mainCategoryRepository.findAll());
    }

    @PostMapping("main-categories")
    public ResponseEntity<MainCategory> saveCategory(@RequestBody MainCategory category){
        if (category.getId() != null) {
            throw new RuntimeException("Category can't have ID when adding");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(mainCategoryRepository.save(category));
    }

    @DeleteMapping("main-categories/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        mainCategoryRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
