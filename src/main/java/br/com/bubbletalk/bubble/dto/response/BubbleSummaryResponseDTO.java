package br.com.bubbletalk.bubble.dto.response;

import java.util.UUID;

import br.com.bubbletalk.bubble.model.BubbleType;

public record BubbleSummaryResponseDTO(
	    UUID publicId,
	    String name,
	    String description,
	    BubbleType bubbleType,
	    Boolean isPublic
	) {}
