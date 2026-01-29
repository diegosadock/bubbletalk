package br.com.bubbletalk.bubble.mapper;

import br.com.bubbletalk.bubble.dto.response.BubbleDetailResponseDTO;
import br.com.bubbletalk.bubble.model.Bubble;

public final class BubbleDetailMapper {

    private BubbleDetailMapper() {}

    public static BubbleDetailResponseDTO toResponse(Bubble bubble) {
        return new BubbleDetailResponseDTO(
            bubble.getPublicId(),
            bubble.getName(),
            bubble.getDescription(),
            bubble.getSpiritualGuidelines(),
            bubble.getIsPublic(),
            bubble.getBubbleType(),
            bubble.getCreatedBy().getPublicId(),
            bubble.getCreatedBy().getUsername(),
            bubble.getCreatedAt()
        );
    }
}
