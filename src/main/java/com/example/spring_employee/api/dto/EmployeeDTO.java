package com.example.spring_employee.api.dto;


import com.example.spring_employee.api.annotations.EmployeeRoleValidation;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {

   private Long id;

   @NotBlank(message= "null name is not valid")
   @Size(min=3, max=10, message="no of character should be in range of 3 and 10")
   private String name;

   @NotBlank(message="employee age cannot be blank")
   @Email(message="write valid email")
   private String email;

   @NotNull(message="employee agw cannot be blank")
   @Max(value=32,message="not eligible")
   @Min(value=18,message="not eligible")
   private Integer age;

   @NotBlank(message="employee role cannot be blank")
   @EmployeeRoleValidation
   private String role; // admin, employee

   @NotNull
   @DecimalMin(value="100000.00")
   @DecimalMax(value="1000000.00")
   @Digits(integer = 6, fraction = 2, message= "the salary can be in form xxxxx.yy")
   private Double salary;

   @PastOrPresent(message="future dates are not valid")
   private LocalDate dateOfJoining;
   @JsonProperty("isActive")
   @AssertTrue(message="employee should be active")
   private Boolean isActive;
}
