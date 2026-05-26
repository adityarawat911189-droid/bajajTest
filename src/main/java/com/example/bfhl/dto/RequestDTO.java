package com.example.bfhl.dto;

import jakarta.validation.constraints.NotNull;
import java.util.List;

public class RequestDTO {
    @NotNull(message = "data field cannot be null")
    private List<String> data;

    public RequestDTO() {}

    public RequestDTO(List<String> data) {
        this.data = data;
    }

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }
}
