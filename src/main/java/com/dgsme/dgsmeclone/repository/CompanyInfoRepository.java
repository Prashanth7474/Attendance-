package com.dgsme.dgsmeclone.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dgsme.dgsmeclone.dto.CompanyInfoDTO;

public interface CompanyInfoRepository extends JpaRepository<CompanyInfoDTO, Long> {
}
