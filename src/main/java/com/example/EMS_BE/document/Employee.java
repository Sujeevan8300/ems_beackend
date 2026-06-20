package com.example.EMS_BE.document;

import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Getter
@Setter
public class Employee {
  @Id
  private String id;
  private String name;
  private String designation;
  private double salary;
}
