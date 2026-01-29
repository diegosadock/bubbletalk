package br.com.bubbletalk.bubblemember.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;
import br.com.bubbletalk.bubblemember.model.BubbleRole;


public record BubbleMemberResponseDTO(
    UUID userPublicId,
    String userName,
    BubbleRole role,
    LocalDateTime joinedAt
) {}
