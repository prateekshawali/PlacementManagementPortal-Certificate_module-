package com.example.demo;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;

public interface CertificateRepository extends JpaRepository<Certificate, Long> {
    Optional<Certificate> findByUniqueCode(String uniqueCode);
    List<Certificate> findByHallTicketNo(String hallTicketNo);
}