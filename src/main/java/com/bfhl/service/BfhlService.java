package com.bfhl.service;

import com.bfhl.dto.RequestDto;
import com.bfhl.dto.ResponseDto;

public interface BfhlService {
    ResponseDto processData(RequestDto request);
}
