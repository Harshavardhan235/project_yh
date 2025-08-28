package com.example.inventory.service;

import com.example.inventory.entity.Supplier;
import com.example.inventory.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierService {
    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    public Supplier create(Supplier s) { return supplierRepository.save(s); }
    public Supplier get(Long id) { return supplierRepository.findById(id).orElseThrow(); }
    public List<Supplier> list() { return supplierRepository.findAll(); }
    public Supplier update(Long id, Supplier s) {
        Supplier existing = get(id);
        existing.setName(s.getName());
        existing.setEmail(s.getEmail());
        existing.setPhone(s.getPhone());
        existing.setAddress(s.getAddress());
        return supplierRepository.save(existing);
    }
    public void delete(Long id) { supplierRepository.deleteById(id); }
}


