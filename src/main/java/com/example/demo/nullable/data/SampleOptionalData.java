package com.example.demo.nullable.data;

import java.util.Optional;

public class SampleOptionalData {

  private String name;

  private Optional<String> age;

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public Optional<String> getAge() {
    return age;
  }

  public void setAge(Optional<String> age) {
    this.age = age;
  }
}
