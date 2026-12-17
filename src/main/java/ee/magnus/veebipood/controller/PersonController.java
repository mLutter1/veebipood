package ee.magnus.veebipood.controller;

import ee.magnus.veebipood.entity.Person;
import ee.magnus.veebipood.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class PersonController {

    private final PersonRepository personRepository;

    @GetMapping("persons")
    public ResponseEntity<List<Person>> getPersons() {
        return ResponseEntity.ok(personRepository.findAll());
    }

    @PostMapping("signup")
    public ResponseEntity<Person> signup(@RequestBody Person person){
        if (person.getId() != null) {
            throw new RuntimeException("Category can't have ID when adding");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(personRepository.save(person));
    }

    @PostMapping("login")
    public ResponseEntity<Person> login(@RequestBody Person person){
        if (person.getId() != null) {
            throw new RuntimeException("Category can't have ID when adding");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(person);
    }


    //@DeleteMapping("main-categories/{id}")
    //public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
    //    personRepository.deleteById(id);
    //    return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    //}
}
