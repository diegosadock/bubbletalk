package br.com.bubbletalk.bubblemember.mapper;

import br.com.bubbletalk.bubblemember.dto.response.BubbleMemberFullResponseDTO;
import br.com.bubbletalk.bubblemember.model.BubbleMember;

public final class BubbleMemberFullMapper {

    private BubbleMemberFullMapper() {}

    public static BubbleMemberFullResponseDTO toResponse(BubbleMember member) {
        return new BubbleMemberFullResponseDTO(
            member.getUser().getPublicId(),
            member.getUser().getUsername(),
            member.getBubble().getPublicId(),
            member.getBubble().getName(),
            member.getRole(),
            member.getJoinedAt()
        );
    }
}

