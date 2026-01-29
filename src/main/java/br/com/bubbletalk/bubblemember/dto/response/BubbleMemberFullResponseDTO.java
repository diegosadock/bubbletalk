package br.com.bubbletalk.bubblemember.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

import br.com.bubbletalk.bubblemember.model.BubbleRole;

public record BubbleMemberFullResponseDTO(
	    UUID userPublicId,
	    String userName,
	    UUID bubblePublicId,
	    String bubbleName,
	    BubbleRole role,
	    LocalDateTime joinedAt
	) {}

