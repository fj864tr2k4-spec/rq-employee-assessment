package com.reliaquest.api.model.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreateEmployeeRequest {
    @NotBlank
    private String name;

    @NotNull @Positive private Integer salary;

    @NotNull @Min(value = 16)
    @Max(value = 75)
    private Integer age;

    @NotBlank
    private String title;
}
