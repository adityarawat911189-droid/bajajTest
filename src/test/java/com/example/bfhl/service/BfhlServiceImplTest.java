package com.example.bfhl.service;

import com.example.bfhl.dto.RequestDTO;
import com.example.bfhl.dto.ResponseDTO;
import com.example.bfhl.service.impl.BfhlServiceImpl;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class BfhlServiceImplTest {

    private final BfhlService bfhlService = new BfhlServiceImpl();

    @Test
    public void testProcessRequest_SuccessWithMixedData() {
        RequestDTO request = new RequestDTO(Arrays.asList("a", "1", "334", "4", "R", "$"));
        ResponseDTO response = bfhlService.processRequest(request);

        assertTrue(response.isSuccess());
        assertEquals("aditya_rawat_25022005", response.getUserId());
        assertEquals("adityarawat230585@acropolis.in", response.getEmail());
        assertEquals("0827cs231020", response.getRollNumber());
        
        assertEquals(Collections.singletonList("1"), response.getOddNumbers());
        assertEquals(Arrays.asList("334", "4"), response.getEvenNumbers());
        assertEquals(Arrays.asList("A", "R"), response.getAlphabets());
        assertEquals(Collections.singletonList("$"), response.getSpecialCharacters());
        assertEquals("339", response.getSum());
        assertEquals("Ra", response.getConcatString());
    }

    @Test
    public void testProcessRequest_WithEmptyData() {
        RequestDTO request = new RequestDTO(Collections.emptyList());
        ResponseDTO response = bfhlService.processRequest(request);

        assertTrue(response.isSuccess());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcatString());
    }

    @Test
    public void testProcessRequest_WithOnlyNumbers() {
        RequestDTO request = new RequestDTO(Arrays.asList("2", "5", "-3", "0"));
        ResponseDTO response = bfhlService.processRequest(request);

        assertTrue(response.isSuccess());
        assertEquals(Arrays.asList("5", "-3"), response.getOddNumbers());
        assertEquals(Arrays.asList("2", "0"), response.getEvenNumbers());
        assertTrue(response.getAlphabets().isEmpty());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("4", response.getSum()); // 2 + 5 - 3 + 0 = 4
        assertEquals("", response.getConcatString());
    }

    @Test
    public void testProcessRequest_WithOnlyAlphabets() {
        RequestDTO request = new RequestDTO(Arrays.asList("x", "Y", "z"));
        ResponseDTO response = bfhlService.processRequest(request);

        assertTrue(response.isSuccess());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertEquals(Arrays.asList("X", "Y", "Z"), response.getAlphabets());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("0", response.getSum());
        // extracted x, Y, z -> reversed z, Y, x -> concatenated zYx -> alternating: ZyX
        assertEquals("ZyX", response.getConcatString());
    }
}
