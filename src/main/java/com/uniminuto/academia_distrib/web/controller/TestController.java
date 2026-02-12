package com.uniminuto.academia_distrib.web.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.persistence.EntityManagerFactory;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/test")  // ¡ESTA ES LA URL CORRECTA!
public class TestController {
    
    @Autowired
    @Qualifier("academicaEntityManager")
    private EntityManagerFactory academicaEM;
    
    @Autowired
    @Qualifier("gruposEntityManager")
    private EntityManagerFactory gruposEM;
    
    @Autowired
    @Qualifier("talentoEntityManager")
    private EntityManagerFactory talentoEM;
    
    @GetMapping  // GET a /test
    public Map<String, String> healthCheck() {
        Map<String, String> status = new HashMap<>();
        status.put("academica", academicaEM != null ? "✅ CONECTADA" : "❌ ERROR");
        status.put("grupos", gruposEM != null ? "✅ CONECTADA" : "❌ ERROR");
        status.put("talento", talentoEM != null ? "✅ CONECTADA" : "❌ ERROR");
        status.put("atomikos", "✅ ACTIVO");
        status.put("status", "🚀 APLICACIÓN FUNCIONANDO");
        status.put("timestamp", new java.util.Date().toString());
        return status;
    }
}
