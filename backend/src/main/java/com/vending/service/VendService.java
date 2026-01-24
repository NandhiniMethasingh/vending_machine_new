package com.vending.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vending.dto.VendRequestDto;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class VendService {

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    private static final String PI_URL = "http://172.16.109.147:8080/dispense";

    public void sendToPi(List<VendRequestDto> items) {

        try {
            //  FORCE JSON STRING (critical)
            String jsonBody = objectMapper.writeValueAsString(items);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setAccept(List.of(MediaType.APPLICATION_JSON));

            HttpEntity<String> entity =
                    new HttpEntity<>(jsonBody, headers);

            ResponseEntity<String> response =
                    restTemplate.exchange(
                            PI_URL,
                            HttpMethod.POST,
                            entity,
                            String.class
                    );

            System.out.println("Pi response: " + response.getBody());

        } catch (Exception e) {
            throw new RuntimeException("Failed to send vend command to Pi", e);
        }
    }
}
