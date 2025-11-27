package com.example.demo.nullable;

import com.example.demo.nullable.data.Numbers;
import com.example.demo.nullable.data.SampleData;
import com.example.demo.nullable.data.SampleDataRecord;
import com.example.demo.nullable.data.SampleOptionalData;
import org.openapitools.jackson.nullable.JsonNullable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JsonNullableService {



    public String isNullOrNotSentJsonNullable(SampleData data) {
        SampleData existingData = getExistingData();

        StringBuffer response = new StringBuffer();
        //If the age field is null, then the age key was not sent in the json request
        if(data.getAge() == null) {
            response.append("No age key sent in the json.");
        } else {
            //If age field was sent with an empty string
            if (!data.getAge().isPresent()) {
                response.append("No data sent in the request.");
            }
            else {
                //If age field was specifically set to null
                if(data.getAge().get() == null) {
                    response.append("Age sent is: " + data.getAge().get() + " & will be deleted");
                }
                else {
                    response.append("Age has been updated from " + existingData.getAge().get() + " to " + data.getAge().get());
                }
            }
        }

        return response.toString();
    }

  public String isNullOrNotSentOptional(SampleOptionalData data) {
    SampleData existingData = getExistingData();

    StringBuffer response = new StringBuffer();
    if(data.getAge() == null) {
      response.append("No age key sent in the json.");
    } else {
      if (data.getAge().isPresent()) {
          response.append(
              "Age has been updated from " + existingData.getAge().get() + " to " + data.getAge()
                  .get());
        } else {
          response.append("Age sent is: null & will be deleted");
        }
      }


    return response.toString();
  }

  public String isNullOrNotSentNullableRecord(SampleDataRecord data) {
    SampleData existingData = getExistingData();

    StringBuffer response = new StringBuffer();
    //If the age field is null, then the age key was not sent in the json request
    if(data.age() == null) {
      response.append("No age key sent in the json.");
    } else {
      //If age field was sent with an empty string
      if (!data.age().isPresent()) {
        response.append("No data sent in the request.");
      }
      else {
        //If age field was specifically set to null
        if(data.age().get() == null) {
          response.append("Age sent is: " + data.age().get() + " & will be deleted");
        }
        else {
          response.append("Age has been updated from " + existingData.getAge().get() + " to " + data.age().get());
        }
      }
    }

    return response.toString();
  }

    private static SampleData getExistingData() {
        Numbers numberOne = new Numbers();
        numberOne.setId(1l);
        numberOne.setNumber("1111");

        Numbers numberTwo = new Numbers();
        numberOne.setId(2l);
        numberOne.setNumber("2222");

        SampleData existingData = new SampleData();
        existingData.setAge(JsonNullable.of(25l));
        existingData.setName("Generic Name");
        existingData.setNumbers(List.of(numberOne, numberTwo));
        return existingData;
    }
}
