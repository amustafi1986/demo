package com.example.demo.nullable.data;

import org.openapitools.jackson.nullable.JsonNullable;

public record SampleDataRecord(String name, JsonNullable<String> age) {
}
