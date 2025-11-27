package com.example.demo.nullable.data;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Numbers {

    @JsonProperty("id")
    private Long id;

    @JsonProperty("number")
    private String number;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}
