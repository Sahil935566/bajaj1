package com.chitkara.bfhl.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class BfhlResponseDto {


    @JsonProperty("is_success")
    private boolean isSuccess;

    @JsonProperty("user_id")
    private String userId;

    @JsonProperty("email")
    private String email;

    @JsonProperty("roll_number")
    private String rollNumber;

    @JsonProperty("odd_numbers")
    private List<String> oddNumbers;

    @JsonProperty("even_numbers")
    private List<String> evenNumbers;

    @JsonProperty("alphabets")
    private List<String> alphabets;

    @JsonProperty("special_characters")
    private List<String> specialCharacters;

    @JsonProperty("sum")
    private String sum;

    @JsonProperty("concat_string")
    private String concatString;

    // Getters
    public boolean isSuccess() {
        return isSuccess;
    }

    public String getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public List<String> getOddNumbers() {
        return oddNumbers;
    }

    public List<String> getEvenNumbers() {
        return evenNumbers;
    }

    public List<String> getAlphabets() {
        return alphabets;
    }

    public List<String> getSpecialCharacters() {
        return specialCharacters;
    }

    public String getSum() {
        return sum;
    }

    public String getConcatString() {
        return concatString;
    }

    // Builder
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final BfhlResponseDto obj = new BfhlResponseDto();

        public Builder isSuccess(boolean v) {
            obj.isSuccess = v;
            return this;
        }

        public Builder userId(String v) {
            obj.userId = v;
            return this;
        }

        public Builder email(String v) {
            obj.email = v;
            return this;
        }

        public Builder rollNumber(String v) {
            obj.rollNumber = v;
            return this;
        }

        public Builder oddNumbers(List<String> v) {
            obj.oddNumbers = v;
            return this;
        }

        public Builder evenNumbers(List<String> v) {
            obj.evenNumbers = v;
            return this;
        }

        public Builder alphabets(List<String> v) {
            obj.alphabets = v;
            return this;
        }

        public Builder specialCharacters(List<String> v) {
            obj.specialCharacters = v;
            return this;
        }

        public Builder sum(String v) {
            obj.sum = v;
            return this;
        }

        public Builder concatString(String v) {
            obj.concatString = v;
            return this;
        }

        public BfhlResponseDto build() {
            return obj;
        }
    }


}
