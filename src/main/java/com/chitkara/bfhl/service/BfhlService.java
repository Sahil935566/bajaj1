package com.chitkara.bfhl.service;

import com.chitkara.bfhl.dto.BfhlRequestDto;
import com.chitkara.bfhl.dto.BfhlResponseDto;

public interface BfhlService {

    /**
     * Processes the input data array and returns categorized results.
     *
     * @param request the request containing data array
     * @return populated BfhlResponseDto with all computed fields
     */
    BfhlResponseDto processData(BfhlRequestDto request);
}
