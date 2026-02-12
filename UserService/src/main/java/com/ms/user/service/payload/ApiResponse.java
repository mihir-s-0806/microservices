package com.ms.user.service.payload;

import lombok.*;
import org.springframework.http.HttpStatus;

import java.net.http.HttpRequest;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse {

    private String msg;
    private boolean success;
    private HttpStatus status;

}
