package org.example.email_assistant;

import lombok.Data;

@Data
//This is the POJO class for this project
public class EmailRequest {
    private String emailContent;
    private String tone;

}
