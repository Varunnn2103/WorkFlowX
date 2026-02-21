package com.workflowx.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank  //this is used for no empty username should be submitted
    private String name;

    @Email // this is for the email format of the string it will receive
    private String email;

    @NotBlank  // this is used for no empty password should be submitted
    private String password;


}
