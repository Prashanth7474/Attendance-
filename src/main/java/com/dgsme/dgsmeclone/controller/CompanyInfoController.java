package com.dgsme.dgsmeclone.controller;
import com.dgsme.dgsmeclone.dto.CompanyInfoDTO;
import com.dgsme.dgsmeclone.service.CompanyInfoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/settings/company")
public class CompanyInfoController {

    private final CompanyInfoService service;

    public CompanyInfoController(CompanyInfoService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<CompanyInfoDTO> save(@RequestBody CompanyInfoDTO dto) {
        return ResponseEntity.ok(service.saveCompanyInfo(dto));
    }

    @GetMapping
    public ResponseEntity<List<CompanyInfoDTO>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CompanyInfoDTO> getById(@PathVariable Long id) {
        CompanyInfoDTO companyInfo = service.getById(id);
        return companyInfo != null ? ResponseEntity.ok(companyInfo) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<CompanyInfoDTO> update(@PathVariable Long id, @RequestBody CompanyInfoDTO updatedInfo) {
        CompanyInfoDTO existing = service.getById(id);
        if (existing == null) return ResponseEntity.notFound().build();

        existing.setCompanyName(updatedInfo.getCompanyName());
        existing.setAddress(updatedInfo.getAddress());
        existing.setPhone(updatedInfo.getPhone());
        existing.setEmail(updatedInfo.getEmail());
        existing.setWebsite(updatedInfo.getWebsite());

        return ResponseEntity.ok(service.saveCompanyInfo(existing));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
