package com.gra.udtms.repository;

import com.gra.udtms.entity.Taxpayer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaxpayerRepository extends JpaRepository<Taxpayer, Long> {
    Optional<Taxpayer> findByTin(String tin);
    Optional<Taxpayer> findByUserId(Long userId);
    List<Taxpayer> findByVerificationStatus(Taxpayer.VerificationStatus status);
    Boolean existsByTin(String tin);
}
