package br.com.bubbletalk.bubble.dto.request;

import jakarta.validation.constraints.NotBlank;

public record ChangeBubbleRoleRequestDTO(@NotBlank String role) {

}
