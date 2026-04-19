package com.duoc.Semana6.Exception;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//como se verá el msje de errror en JSON
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {
    private LocalDate timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
}
