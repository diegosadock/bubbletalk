package br.com.bubbletalk.bubble.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.com.bubbletalk.bubble.dto.request.CreateBubbleRequestDTO;
import br.com.bubbletalk.bubble.dto.response.BubbleDetailResponseDTO;
import br.com.bubbletalk.bubble.dto.response.BubbleSummaryResponseDTO;
import br.com.bubbletalk.bubble.mapper.BubbleDetailMapper;
import br.com.bubbletalk.bubble.mapper.BubbleSummaryMapper;
import br.com.bubbletalk.bubble.model.Bubble;
import br.com.bubbletalk.bubble.service.IBubbleService;
import br.com.bubbletalk.user.model.User;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/bubbles")
public class BubbleController {

    private final IBubbleService bubbleService;

    public BubbleController(IBubbleService bubbleService) {
        this.bubbleService = bubbleService;
    }

    /**
     * Cria uma nova bolha
     */
    @PostMapping
    public ResponseEntity<BubbleDetailResponseDTO> create(
            @Valid @RequestBody CreateBubbleRequestDTO dto,
            User user
    ) {
        Bubble bubble = bubbleService.create(dto, user);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(BubbleDetailMapper.toResponse(bubble));
    }

    /**
     * Atualiza uma bolha existente
     */
    @PutMapping("/{publicId}")
    public ResponseEntity<BubbleDetailResponseDTO> update(
            @PathVariable UUID publicId,
            @Valid @RequestBody CreateBubbleRequestDTO dto,
            User user
    ) {
        Bubble bubble = bubbleService.update(publicId, dto, user);
        return ResponseEntity.ok(BubbleDetailMapper.toResponse(bubble));
    }

    /**
     * Remove uma bolha
     */
    @DeleteMapping("/{publicId}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID publicId,
            User user
    ) {
        bubbleService.delete(publicId, user);
        return ResponseEntity.noContent().build();
    }

    /**
     * Busca detalhes de uma bolha pelo publicId
     */
    @GetMapping("/{publicId}")
    public ResponseEntity<BubbleDetailResponseDTO> findByPublicId(
            @PathVariable UUID publicId
    ) {
        Bubble bubble = bubbleService.findByPublicId(publicId);
        return ResponseEntity.ok(BubbleDetailMapper.toResponse(bubble));
    }

    /**
     * Lista TODAS as bolhas públicas
     */
    @GetMapping("/public")
    public ResponseEntity<List<BubbleSummaryResponseDTO>> findPublicBubbles() {
        return ResponseEntity.ok(
                BubbleSummaryMapper.toResponseList(
                        bubbleService.findPublicBubbles()
                )
        );
    }

    /**
     * Lista as bolhas criadas pelo usuário logado
     */
    @GetMapping("/mine")
    public ResponseEntity<List<BubbleSummaryResponseDTO>> findMyBubbles(User user) {
        return ResponseEntity.ok(
                BubbleSummaryMapper.toResponseList(
                        bubbleService.findByCreator(user)
                )
        );
    }
}
