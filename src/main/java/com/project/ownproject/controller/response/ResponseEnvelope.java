package com.project.ownproject.controller.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseEnvelope<T> {
    private int status;
    private String message;
    private T data;
}
