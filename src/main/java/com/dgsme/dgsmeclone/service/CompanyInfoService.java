package com.dgsme.dgsmeclone.service;
import com.dgsme.dgsmeclone.dto.CompanyInfoDTO;
import com.dgsme.dgsmeclone.repository.CompanyInfoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CompanyInfoService {

    private final CompanyInfoRepository repository;

    public CompanyInfoService(CompanyInfoRepository repository) {
        this.repository = repository;
    }

    // Save or update
    public CompanyInfoDTO saveCompanyInfo(CompanyInfoDTO companyInfo) {
        return repository.save(companyInfo);
    }

    // Get all
    public List<CompanyInfoDTO> getAll() {
        return repository.findAll();
    }

    // Get by Id
    public CompanyInfoDTO getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Delete
    public void deleteById(Long id) {
        repository.deleteById(id);
    }
}
