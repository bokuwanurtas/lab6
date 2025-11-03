package com.example.lab6.service;


import com.example.lab6.model.ApplicationRequest;
import com.example.lab6.repository.RequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RequestService {
    private final RequestRepository repo;

    public List<ApplicationRequest> all() { return repo.findAll(); }
    public List<ApplicationRequest> pending() { return repo.findByHandled(false); }
    public List<ApplicationRequest> processed() { return repo.findByHandled(true); }
    public ApplicationRequest one(Long id) { return repo.findById(id).orElse(null); }

    public ApplicationRequest create(ApplicationRequest r) {
        r.setHandled(false);
        return repo.save(r);
    }

    public ApplicationRequest process(Long id) {
        ApplicationRequest r = one(id);
        if (r != null) { r.setHandled(true); return repo.save(r); }
        return null;
    }

    public ApplicationRequest update(Long id, ApplicationRequest r) {
        if (repo.existsById(id)) { r.setId(id); return repo.save(r); }
        return null;
    }

    public boolean delete(Long id) {
        if (repo.existsById(id)) { repo.deleteById(id); return true; }
        return false;
    }
}