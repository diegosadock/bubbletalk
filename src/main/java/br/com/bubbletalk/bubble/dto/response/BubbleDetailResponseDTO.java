package br.com.bubbletalk.bubble.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;
import br.com.bubbletalk.bubble.model.BubbleType;

public record BubbleDetailResponseDTO(
    UUID publicId,
    String name,
    String description,
    String spiritualGuidelines,
    Boolean isPublic,
    BubbleType bubbleType,
    UUID createdByPublicId,
    String createdByName,
    LocalDateTime createdAt
) {}
