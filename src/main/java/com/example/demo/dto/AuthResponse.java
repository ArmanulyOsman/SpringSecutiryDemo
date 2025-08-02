package com.example.demo.dto;

import lombok.Builder;

@Builder
public record AuthResponse (
    String token
){
}
