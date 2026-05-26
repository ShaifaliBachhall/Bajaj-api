package com.bfhl.service;

import com.bfhl.dto.RequestDto;
import com.bfhl.dto.ResponseDto;
import com.bfhl.service.impl.BfhlServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BfhlServiceTest {

    private BfhlService bfhlService;

    @BeforeEach
    void setUp() {
        bfhlService = new BfhlServiceImpl();
    }

    @Test
    void testProcessData_Basic() {
        RequestDto request = new RequestDto(Arrays.asList("1", "22", "a", "A", "@"));
        ResponseDto response = bfhlService.processData(request);

        assertTrue(response.is_success());
        assertEquals(Arrays.asList("1"), response.getOdd_numbers());
        assertEquals(Arrays.asList("22"), response.getEven_numbers());
        assertEquals(Arrays.asList("A", "A"), response.getAlphabets());
        assertEquals(Arrays.asList("@"), response.getSpecial_characters());
        assertEquals("23", response.getSum());
    }

    @Test
    void testConcatStringLogic_Example1() {
        // ["A", "ABCD", "DOE"] -> Reverse: E O D D C B A A -> Alternating: EoDdCbAa
        RequestDto request = new RequestDto(Arrays.asList("A", "ABCD", "DOE"));
        ResponseDto response = bfhlService.processData(request);
        assertEquals("EoDdCbAa", response.getConcat_string());
    }

    @Test
    void testConcatStringLogic_Example2() {
        // ["a", "y", "b"] -> Reverse: b y a -> Alternating: ByA
        RequestDto request = new RequestDto(Arrays.asList("a", "y", "b"));
        ResponseDto response = bfhlService.processData(request);
        assertEquals("ByA", response.getConcat_string());
    }

    @Test
    void testEmptyInput() {
        RequestDto request = new RequestDto(List.of());
        ResponseDto response = bfhlService.processData(request);
        assertTrue(response.is_success());
        assertTrue(response.getAlphabets().isEmpty());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcat_string());
    }
}
