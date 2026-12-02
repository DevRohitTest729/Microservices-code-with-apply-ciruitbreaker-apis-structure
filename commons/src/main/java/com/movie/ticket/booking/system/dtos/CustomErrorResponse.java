package com.movie.ticket.booking.system.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CustomErrorResponse {
    private List<String> errorMsg;
    private String errorCode;
}
