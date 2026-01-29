package br.com.bubbletalk.bubble.mapper;

import java.util.List;
import br.com.bubbletalk.bubble.dto.response.BubbleSummaryResponseDTO;
import br.com.bubbletalk.bubble.model.Bubble;

public final class BubbleSummaryMapper {

    private BubbleSummaryMapper() {}

    public static BubbleSummaryResponseDTO toResponse(Bubble bubble) {
        return new BubbleSummaryResponseDTO(
            bubble.getPublicId(),
            bubble.getName(),
            bubble.getDescription(),
            bubble.getBubbleType(),
            bubble.getIsPublic()
        );
    }

    public static List<BubbleSummaryResponseDTO> toResponseList(
            List<Bubble> bubbles
    ) {
        return bubbles.stream()
                .map(BubbleSummaryMapper::toResponse)
                .toList();
    }
}
