package com.dgsme.dgsmeclone.dao;
import java.util.List;
import com.dgsme.dgsmeclone.dto.CompanyInfoDTO;

public interface CompanyInfoDao {
    CompanyInfoDTO saveCompanyInfo(CompanyInfoDTO companyInfoDTO);
    List<CompanyInfoDTO> getAllCompanyInfo();
    CompanyInfoDTO getCompanyInfoById(Long id);
    void deleteCompanyInfo(Long id);
}
