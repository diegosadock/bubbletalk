package br.com.bubbletalk.bubblemember.mapper;

import java.util.List;
import br.com.bubbletalk.bubblemember.dto.response.MyBubbleResponseDTO;
import br.com.bubbletalk.bubblemember.model.BubbleMember;

public final class MyBubbleMapper {

    private MyBubbleMapper() {}

    public static MyBubbleResponseDTO toResponse(BubbleMember member) {
        return new MyBubbleResponseDTO(
            member.getBubble().getPublicId(),
            member.getBubble().getName(),
            member.getRole(),
            member.getJoinedAt()
        );
    }

    public static List<MyBubbleResponseDTO> toResponseList(
            List<BubbleMember> members
    ) {
        return members.stream()
                .map(MyBubbleMapper::toResponse)
                .toList();
    }
}
