package com.example.demo.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmailDTO {

    private String destinatario;
    private String asunto;
    private String mensaje;

    public String toString() {
        return "EmailSenderDTO{" +
                "to='" + destinatario + '\'' +
                ", subject='" + asunto + '\'' +
                ", body='" + mensaje + '\'' +
                '}';
    }

}
