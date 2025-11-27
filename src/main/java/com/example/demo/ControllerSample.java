package com.example.demo;

import com.example.demo.nullable.JsonNullableService;
import com.example.demo.nullable.data.SampleData;
import com.example.demo.nullable.data.SampleDataRecord;
import com.example.demo.nullable.data.SampleOptionalData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ControllerSample {

  @Autowired
  JsonNullableService jsonNullableService;

  @PostMapping(value = "/nullable", consumes = "application/ppe-issue-creation-v1+json",
      produces = "application/ppe-issue-v1+json")
  public String nullableRequest(@RequestBody SampleData data) {
      return jsonNullableService.isNullOrNotSentJsonNullable(data);
  }

  @PostMapping(value = "/optional", consumes = "application/ppe-issue-creation-v1+json",
      produces = "application/ppe-issue-v1+json")
  public String optionalRequest(@RequestBody SampleOptionalData data) {
    return jsonNullableService.isNullOrNotSentOptional(data);
  }

  @PostMapping(value = "/nullablerecord", consumes = "application/ppe-issue-creation-v1+json",
      produces = "application/ppe-issue-v1+json")
  public String nullableRecordRequest(@RequestBody SampleDataRecord data) {
    return jsonNullableService.isNullOrNotSentNullableRecord(data);
  }

}
