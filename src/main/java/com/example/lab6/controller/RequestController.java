// src/main/java/com/example/lab5/controller/RequestController.java
package com.example.lab6.controller;

import com.example.lab6.model.ApplicationRequest;
import com.example.lab6.service.RequestService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/requests")
@CrossOrigin("*")
@RequiredArgsConstructor
public class RequestController {
    private final RequestService svc;

    @GetMapping                public List<ApplicationRequest> all()       { return svc.all(); }
    @GetMapping("/pending")    public List<ApplicationRequest> pending()  { return svc.pending(); }
    @GetMapping("/processed")  public List<ApplicationRequest> done()     { return svc.processed(); }
    @GetMapping("/{id}")       public ResponseEntity<ApplicationRequest> one(@PathVariable Long id) {
        ApplicationRequest r = svc.one(id);
        return r != null ? ResponseEntity.ok(r) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ApplicationRequest create(@RequestBody ApplicationRequest r) {
        return svc.create(r);                     // ← just one line
    }

    @PatchMapping("/{id}/process")
    public ResponseEntity<ApplicationRequest> process(@PathVariable Long id) {
        ApplicationRequest r = svc.process(id);
        return r != null ? ResponseEntity.ok(r) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApplicationRequest> update(@PathVariable Long id,
                                                     @RequestBody ApplicationRequest r) {
        ApplicationRequest u = svc.update(id, r);
        return u != null ? ResponseEntity.ok(u) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        return svc.delete(id) ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}