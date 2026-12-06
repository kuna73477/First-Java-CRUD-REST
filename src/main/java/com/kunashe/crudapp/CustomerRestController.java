package com.kunashe.crudapp;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {

    private final CustomerRepository repository;

    public CustomerRestController(CustomerRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Customer> getAll(@RequestParam(required = false) String name) {
        if (name == null || name.isBlank()) {
            return repository.findAll();
        }
        return repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
    }

        @GetMapping("/statistics")
    public Map<String, Object> getStatistics() {
        Map<String, Object> stats = new LinkedHashMap<>();
        stats.put("totalCustomers", repository.count());
        stats.put("contributorStudentId", "73403");
        return stats;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        return ResponseEntity.of(repository.findById(id));
    }

    @PostMapping
    public ResponseEntity<Customer> create(@RequestBody Customer customer) {
        if (isInvalid(customer)) {
            return ResponseEntity.badRequest().build();
        }
        Customer saved = repository.save(new Customer(customer.getFirstName(), customer.getLastName(), customer.getEmail()));
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable Long id, @RequestBody Customer customer) {
        if (isInvalid(customer)) {
            return ResponseEntity.badRequest().build();
        }
        return repository.findById(id)
                .map(existing -> {
                    existing.setFirstName(customer.getFirstName());
                    existing.setLastName(customer.getLastName());
                    existing.setEmail(customer.getEmail());
                    return ResponseEntity.ok(repository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private boolean isInvalid(Customer customer) {
        return customer.getFirstName() == null || customer.getFirstName().isBlank()
                || customer.getLastName() == null || customer.getLastName().isBlank()
                || customer.getEmail() == null || !customer.getEmail().contains("@");
    }
}
