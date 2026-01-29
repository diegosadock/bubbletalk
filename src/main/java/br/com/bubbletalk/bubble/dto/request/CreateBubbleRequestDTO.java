package br.com.bubbletalk.bubble.dto.request;

import br.com.bubbletalk.bubble.model.BubbleType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateBubbleRequestDTO(

    @NotBlank
    @Size(max = 100)
    String name,

    @Size(max = 500)
    String description,

    String spiritualGuidelines,

    @NotNull
    Boolean isPublic,

    @NotNull
    BubbleType bubbleType
) {}
