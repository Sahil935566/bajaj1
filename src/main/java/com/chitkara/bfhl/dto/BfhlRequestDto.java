package com.chitkara.bfhl.dto;

import jakarta.validation.constraints.NotNull;
import java.util.List;

public class BfhlRequestDto {

    @NotNull(message = "data field must not be null")
    private List<String> data;

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }
}