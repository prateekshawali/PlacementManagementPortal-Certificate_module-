package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CertificateService {

    @Autowired
    private CertificateRepository repo;

    public Certificate saveCertificate(Certificate cert) {
        cert.setUniqueCode(UUID.randomUUID().toString());
        cert.setStatus("PENDING");
        return repo.save(cert);
    }

    public Certificate verifyCertificate(String code) {
        return repo.findByUniqueCode(code)
                   .orElseThrow(() -> new RuntimeException("Certificate not found"));
    }
    public void deleteCertificate(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Certificate not found with id: " + id);
        }
        repo.deleteById(id);
    }



    public List<Certificate> getCertificatesByHallTicket(String hallTicket) {
        return repo.findByHallTicketNo(hallTicket);
    }

    public Certificate updateStatus(Long id, String status) {
        Certificate cert = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Certificate not found"));
        cert.setStatus(status);
        return repo.save(cert);
    }
}
