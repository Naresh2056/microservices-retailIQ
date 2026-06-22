package com.example.service;

import com.example.entity.Role;
import com.example.repository.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

@Service
public class RoleService {

    private final RoleRepository repository;

    public RoleService(RoleRepository repository) {
        this.repository = repository;
    }

    public Role save(Role role) {
        return repository.save(role);
    }

    public Role getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Role not found with id: " + id));
    }


    @Transactional
    public void delete(Long id) {
        Role role = getById(id);
        repository.delete(role);
    }

    public List<Role> getAllRoles() {
        return repository.findAll();
    }

    public Page<Role> getAll(Pageable pageable) {
        return repository.findAll(pageable);
    }
}