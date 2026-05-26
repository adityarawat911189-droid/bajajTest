package com.example.bfhl.service.impl;

import com.example.bfhl.dto.RequestDTO;
import com.example.bfhl.dto.ResponseDTO;
import com.example.bfhl.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final String USER_ID = "aditya_rawat_25022005";
    private static final String EMAIL = "adityarawat230585@acropolis.in";
    private static final String ROLL_NUMBER = "0827cs231020";

    @Override
    public ResponseDTO processRequest(RequestDTO requestDTO) {
        List<String> data = requestDTO.getData();
        
        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        
        int sum = 0;
        List<String> extractedAlphabetsForConcat = new ArrayList<>();

        if (data != null) {
            for (String item : data) {
                if (item == null) {
                    continue;
                }
                
                // Trim item to handle spaces if any
                String trimmed = item.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }

                if (isNumber(trimmed)) {
                    try {
                        int num = Integer.parseInt(trimmed);
                        sum += num;
                        if (num % 2 == 0) {
                            evenNumbers.add(trimmed);
                        } else {
                            oddNumbers.add(trimmed);
                        }
                    } catch (NumberFormatException e) {
                        // In case it's too large for an int, treat as special character or string
                        specialCharacters.add(trimmed);
                    }
                } else if (isAlphabet(trimmed)) {
                    extractedAlphabetsForConcat.add(trimmed);
                    alphabets.add(trimmed.toUpperCase());
                } else {
                    specialCharacters.add(trimmed);
                }
            }
        }

        // Process concat_string: all alphabets extracted, reversed, alternating case
        String concatString = generateConcatString(extractedAlphabetsForConcat);

        return new ResponseDTO(
                true,
                USER_ID,
                EMAIL,
                ROLL_NUMBER,
                oddNumbers,
                evenNumbers,
                alphabets,
                specialCharacters,
                String.valueOf(sum),
                concatString
        );
    }

    private boolean isNumber(String str) {
        return str.matches("^-?\\d+$");
    }

    private boolean isAlphabet(String str) {
        return str.matches("^[a-zA-Z]+$");
    }

    private String generateConcatString(List<String> alphabetsList) {
        if (alphabetsList == null || alphabetsList.isEmpty()) {
            return "";
        }
        
        // Copy and reverse
        List<String> reversed = new ArrayList<>(alphabetsList);
        Collections.reverse(reversed);
        
        // Join into a single string
        String joined = String.join("", reversed);
        
        // Convert to alternating case (e.g. index 0 Uppercase, index 1 Lowercase, etc.)
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < joined.length(); i++) {
            char ch = joined.charAt(i);
            if (i % 2 == 0) {
                sb.append(Character.toUpperCase(ch));
            } else {
                sb.append(Character.toLowerCase(ch));
            }
        }
        
        return sb.toString();
    }
}
