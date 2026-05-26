package com.bfhl.controller;

import com.bfhl.dto.RequestDto;
import com.bfhl.dto.ResponseDto;
import com.bfhl.service.BfhlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    @PostMapping
    public ResponseEntity<ResponseDto> processData(@RequestBody RequestDto request) {
        ResponseDto response = bfhlService.processData(request);
        return ResponseEntity.ok(response);
    }
}
