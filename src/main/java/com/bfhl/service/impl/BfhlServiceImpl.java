package com.bfhl.service.impl;

import com.bfhl.dto.RequestDto;
import com.bfhl.dto.ResponseDto;
import com.bfhl.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BfhlServiceImpl implements BfhlService {

    // Constants for user details - easily changeable
    private static final String USER_NAME = "shaifali_bachhall";
    private static final String DOB = "25042004"; // Example DOB, change as needed
    private static final String USER_ID = USER_NAME + "_" + DOB;
    private static final String EMAIL = "shaifalibachhall230620@acropolis.in";
    private static final String ROLL_NUMBER = "0827AL231118";

    @Override
    public ResponseDto processData(RequestDto request) {
        if (request == null || request.getData() == null) {
            return ResponseDto.builder()
                    .is_success(false)
                    .build();
        }

        List<String> data = request.getData();
        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        long sum = 0;

        List<Character> allAlphaChars = new ArrayList<>();

        for (String item : data) {
            if (item == null) continue;

            if (isNumeric(item)) {
                int val = Integer.parseInt(item);
                sum += val;
                if (val % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
            } else if (isAlphabet(item)) {
                alphabets.add(item.toUpperCase());
                for (char c : item.toCharArray()) {
                    if (Character.isLetter(c)) {
                        allAlphaChars.add(c);
                    }
                }
            } else {
                specialCharacters.add(item);
            }
        }

        String concatString = generateConcatString(allAlphaChars);

        return ResponseDto.builder()
                .is_success(true)
                .user_id(USER_ID)
                .email(EMAIL)
                .roll_number(ROLL_NUMBER)
                .odd_numbers(oddNumbers)
                .even_numbers(evenNumbers)
                .alphabets(alphabets)
                .special_characters(specialCharacters)
                .sum(String.valueOf(sum))
                .concat_string(concatString)
                .build();
    }

    private boolean isNumeric(String str) {
        if (str == null || str.isEmpty()) return false;
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean isAlphabet(String str) {
        if (str == null || str.isEmpty()) return false;
        return str.chars().allMatch(Character::isLetter);
    }

    private String generateConcatString(List<Character> chars) {
        if (chars.isEmpty()) return "";

        // Reverse the list
        List<Character> reversed = new ArrayList<>(chars);
        Collections.reverse(reversed);

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < reversed.size(); i++) {
            char c = reversed.get(i);
            if (i % 2 == 0) {
                sb.append(Character.toUpperCase(c));
            } else {
                sb.append(Character.toLowerCase(c));
            }
        }
        return sb.toString();
    }
}
