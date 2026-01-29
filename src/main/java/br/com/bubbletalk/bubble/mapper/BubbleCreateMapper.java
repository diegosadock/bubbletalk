package br.com.bubbletalk.bubble.mapper;

import br.com.bubbletalk.bubble.dto.request.CreateBubbleRequestDTO;
import br.com.bubbletalk.bubble.model.Bubble;
import br.com.bubbletalk.user.model.User;

public final class BubbleCreateMapper {

    private BubbleCreateMapper() {}

    public static Bubble toEntity(
            CreateBubbleRequestDTO dto,
            User creator
    ) {
        Bubble bubble = new Bubble();
        bubble.setName(dto.name());
        bubble.setDescription(dto.description());
        bubble.setSpiritualGuidelines(dto.spiritualGuidelines());
        bubble.setIsPublic(dto.isPublic());
        bubble.setBubbleType(dto.bubbleType());
        bubble.setCreatedBy(creator);
        return bubble;
    }
}

