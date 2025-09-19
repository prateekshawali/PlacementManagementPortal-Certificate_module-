package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/certificates")
public class CertificateController {

    @Autowired
    private CertificateService service;

    // ✅ Create Certificate
    @PostMapping("/create")
    public ResponseEntity<Certificate> createCertificate(@RequestBody Certificate cert) {
        return ResponseEntity.ok(service.saveCertificate(cert));
    }

    // ✅ Verify Certificate by Unique Code
    @GetMapping("/verify/{code}")
    public ResponseEntity<Certificate> verify(@PathVariable("code") String code) {
        return ResponseEntity.ok(service.verifyCertificate(code));
    }

    // ✅ Get Certificates by Hall Ticket Number
    @GetMapping("/student/{hallTicket}")
    public ResponseEntity<List<Certificate>> getByHallTicket(@PathVariable("hallTicket") String hallTicket) {
        List<Certificate> certs = service.getCertificatesByHallTicket(hallTicket);
        if (certs == null || certs.isEmpty()) {
            return ResponseEntity.ok(Collections.emptyList()); // return [] instead of 500
        }
        return ResponseEntity.ok(certs);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, Object>> deleteCertificate(@PathVariable("id") Long id) {
        service.deleteCertificate(id);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Certificate deleted successfully");
        response.put("id", id);

        return ResponseEntity.ok(response);
    }



    // ✅ Update Certificate Status (Admin use)
    @PutMapping("/{id}/status")
    public ResponseEntity<Certificate> updateStatus(@PathVariable("id") Long id,
                                                    @RequestParam("status") String status) {
        return ResponseEntity.ok(service.updateStatus(id, status));
    }
}
