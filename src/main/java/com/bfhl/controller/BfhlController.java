package com.bfhl.controller;

import com.bfhl.dto.RequestDto;
import com.bfhl.dto.ResponseDto;
import com.bfhl.service.BfhlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }
    @GetMapping("/health")
    public Map<String, Object> health(){
        return Map.of("success", true,
                "status","UP");
    }

    @PostMapping
    public ResponseEntity<ResponseDto> processData(@RequestBody RequestDto request) {
        ResponseDto response = bfhlService.processData(request);
        return ResponseEntity.ok(response);
    }
}
