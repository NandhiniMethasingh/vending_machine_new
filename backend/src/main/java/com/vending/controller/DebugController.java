package com.vending.controller;

import com.vending.repository.PersonMtrRepository;
import com.vending.entity.PersonMtr;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/debug")
public class DebugController {
    
    @Autowired
    private PersonMtrRepository personMtrRepository;
    
    @GetMapping("/test-repo")
    public ResponseEntity<Map<String, Object>> testRepository() {
        Map<String, Object> response = new HashMap<>();
        
        try {
            // Test repository injection
            long count = personMtrRepository.count();
            response.put("success", true);
            response.put("message", "Repository working");
            response.put("personCount", count);
            
            // Test saving a person
            PersonMtr person = new PersonMtr();
            person.setPersonFname("Test");
            person.setPersonUid("test-uid");
            person.setPersonStatus(1);
            person.setPersonLocation(1);
            person.setPersonOrgId(1);
            
            PersonMtr saved = personMtrRepository.save(person);
            response.put("savedPersonId", saved.getPersonId());
            
        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            response.put("stackTrace", e.getStackTrace()[0].toString());
        }
        
        return ResponseEntity.ok(response);
    }
}
