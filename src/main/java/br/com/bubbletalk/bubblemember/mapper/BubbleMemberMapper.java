package br.com.bubbletalk.bubblemember.mapper;

import java.util.List;

import br.com.bubbletalk.bubblemember.dto.response.BubbleMemberResponseDTO;
import br.com.bubbletalk.bubblemember.model.BubbleMember;

public final class BubbleMemberMapper {

    private BubbleMemberMapper() {}

    public static BubbleMemberResponseDTO toResponse(BubbleMember member) {
        return new BubbleMemberResponseDTO(
            member.getUser().getPublicId(),
            member.getUser().getUsername(),
            member.getRole(),
            member.getJoinedAt()
        );
    }

    public static List<BubbleMemberResponseDTO> toResponseList(
            List<BubbleMember> members
    ) {
        return members.stream()
                .map(BubbleMemberMapper::toResponse)
                .toList();
    }
}

