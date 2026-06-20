package com.example.EMS_BE.utils;

public class EndPointUrl {
  public static final String BASE_URL = "/api/v1";
  public static final String EMPLOYEES_URL = BASE_URL+ "/employees";
  public static final String ID = "/{id}";
  public static final String EMPLOYEE_ID = EMPLOYEES_URL + ID;

}
