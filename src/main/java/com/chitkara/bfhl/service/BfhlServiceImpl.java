package com.chitkara.bfhl.service;

import com.chitkara.bfhl.dto.BfhlRequestDto;
import com.chitkara.bfhl.dto.BfhlResponseDto;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final String FULL_NAME   = "sahil_kumar";
    private static final String DOB         = "25112004";
    private static final String EMAIL       = "sahil1403.be23@chitkara.edu.in";
    private static final String ROLL_NUMBER = "2310991403";

    @Override
    public BfhlResponseDto processData(BfhlRequestDto request) {

        List<String> data = request.getData();

        List<String> oddNumbers   = new ArrayList<>();
        List<String> evenNumbers  = new ArrayList<>();
        List<String> alphabets    = new ArrayList<>();
        List<String> specialChars = new ArrayList<>();
        long         numericSum   = 0;

        for (String token : data) {
            if (isNumeric(token)) {
                long value = Long.parseLong(token);
                numericSum += value;
                if (value % 2 == 0) {
                    evenNumbers.add(token);
                } else {
                    oddNumbers.add(token);
                }
            } else if (isAlphabetic(token)) {
                alphabets.add(token.toUpperCase());
            } else {
                specialChars.add(token);
            }
        }

        String concatStr = buildConcatString(alphabets);

        return BfhlResponseDto.builder()
                .isSuccess(true)
                .userId(FULL_NAME + "_" + DOB)
                .email(EMAIL)
                .rollNumber(ROLL_NUMBER)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialChars)
                .sum(String.valueOf(numericSum))
                .concatString(concatStr)
                .build();
    }

    private boolean isNumeric(String token) {
        if (token == null || token.isEmpty()) return false;
        for (char c : token.toCharArray()) {
            if (!Character.isDigit(c)) return false;
        }
        return true;
    }

    private boolean isAlphabetic(String token) {
        if (token == null || token.isEmpty()) return false;
        for (char c : token.toCharArray()) {
            if (!Character.isLetter(c)) return false;
        }
        return true;
    }

    private String buildConcatString(List<String> alphabets) {
        List<Character> chars = new ArrayList<>();
        for (String alpha : alphabets) {
            for (char c : alpha.toCharArray()) {
                chars.add(c);
            }
        }

        int left = 0, right = chars.size() - 1;
        while (left < right) {
            char tmp = chars.get(left);
            chars.set(left, chars.get(right));
            chars.set(right, tmp);
            left++;
            right--;
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < chars.size(); i++) {
            char c = chars.get(i);
            sb.append(i % 2 == 0 ? Character.toUpperCase(c) : Character.toLowerCase(c));
        }
        return sb.toString();
    }
}