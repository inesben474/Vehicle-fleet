package com.etap.gestion_parc_auto.dto;

import com.etap.gestion_parc_auto.models.enums.Role;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtResponse {
    private String token;
    private String login;
    private Role role;
}
