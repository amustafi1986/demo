package com.example.demo.nullable.data;

import com.fasterxml.jackson.annotation.JsonProperty;
import org.openapitools.jackson.nullable.JsonNullable;

import java.util.List;


public class SampleData {

    @JsonProperty("name")
    private String name;

    @JsonProperty("age")
    private JsonNullable<Long> age;

    private List<Numbers> numbers;

    public JsonNullable<Long> getAge() {
        return age;
    }

    public void setAge(JsonNullable<Long> age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Numbers> getNumbers() {
        return numbers;
    }

    public void setNumbers(List<Numbers> numbers) {
        this.numbers = numbers;
    }
}
