package org.example.roommateshow.person;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Person {
    private String name;
    private Integer age;
    private String gender;
    private String occupation;
    private List<String> hobby;
    private String intro;
    private String avatar;
}
