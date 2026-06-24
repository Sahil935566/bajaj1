package com.chitkara.bfhl.controller;

import com.chitkara.bfhl.dto.BfhlRequestDto;
import com.chitkara.bfhl.dto.BfhlResponseDto;
import com.chitkara.bfhl.service.BfhlService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
public class BfhlController {

    private final BfhlService bfhlService;

    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    /**
     * POST /bfhl
     * Accepts a JSON body with a "data" array and returns the processed response.
     */
    @PostMapping
    public ResponseEntity<BfhlResponseDto> processData(@Valid @RequestBody BfhlRequestDto request) {
        BfhlResponseDto response = bfhlService.processData(request);
        return ResponseEntity.ok(response);
    }
}
