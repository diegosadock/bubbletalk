package br.com.bubbletalk.bubblemember.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import br.com.bubbletalk.bubble.dto.request.ChangeBubbleRoleRequestDTO;
import br.com.bubbletalk.bubblemember.dto.response.BubbleMemberFullResponseDTO;
import br.com.bubbletalk.bubblemember.dto.response.BubbleMemberResponseDTO;
import br.com.bubbletalk.bubblemember.dto.response.MyBubbleResponseDTO;
import br.com.bubbletalk.bubblemember.mapper.BubbleMemberFullMapper;
import br.com.bubbletalk.bubblemember.mapper.BubbleMemberMapper;
import br.com.bubbletalk.bubblemember.mapper.MyBubbleMapper;
import br.com.bubbletalk.bubblemember.model.BubbleMember;
import br.com.bubbletalk.bubblemember.service.IBubbleMemberService;
import br.com.bubbletalk.user.model.User;

@RestController
@RequestMapping
public class BubbleMemberController {

    private final IBubbleMemberService bubbleMemberService;

    public BubbleMemberController(IBubbleMemberService bubbleMemberService) {
        this.bubbleMemberService = bubbleMemberService;
    }

    /**
     * Entrar em uma bubble
     */
    @PostMapping("/bubbles/{bubblePublicId}/members")
    public ResponseEntity<BubbleMemberFullResponseDTO> joinBubble(
            @PathVariable UUID bubblePublicId,
            @AuthenticationPrincipal User authenticatedUser
    ) {
        BubbleMember member = bubbleMemberService.join(bubblePublicId, authenticatedUser);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(BubbleMemberFullMapper.toResponse(member));
    }

    /**
     * Sair da bubble (usuário autenticado)
     */
    @DeleteMapping("/bubbles/{bubblePublicId}/members/me")
    public ResponseEntity<Void> leaveBubble(
            @PathVariable UUID bubblePublicId,
            @AuthenticationPrincipal User authenticatedUser
    ) {
        bubbleMemberService.leave(bubblePublicId, authenticatedUser);
        return ResponseEntity.noContent().build();
    }

    /**
     * Listar membros de uma bubble
     */
    @GetMapping("/bubbles/{bubblePublicId}/members")
    public ResponseEntity<List<BubbleMemberResponseDTO>> findBubbleMembers(
            @PathVariable UUID bubblePublicId
    ) {
        return ResponseEntity.ok(
                BubbleMemberMapper.toResponseList(
                        bubbleMemberService.findBubbleMembers(bubblePublicId)
                )
        );
    }

    /**
     * Listar bubbles do usuário autenticado
     */
    @GetMapping("/users/me/bubbles")
    public ResponseEntity<List<MyBubbleResponseDTO>> findMyBubbles(
            @AuthenticationPrincipal User authenticatedUser
    ) {
        return ResponseEntity.ok(
                MyBubbleMapper.toResponseList(
                        bubbleMemberService.findUserBubbles(authenticatedUser)
                )
        );
    }

    /**
     * Alterar o papel (role) de um membro da bubble
     */
    @PatchMapping("/bubbles/{bubblePublicId}/members/{userPublicId}")
    public ResponseEntity<BubbleMemberFullResponseDTO> changeMemberRole(
            @PathVariable UUID bubblePublicId,
            @PathVariable UUID userPublicId,
            @RequestBody ChangeBubbleRoleRequestDTO request,
            @AuthenticationPrincipal User requester
    ) {
        BubbleMember member = bubbleMemberService.changeRole(
                bubblePublicId,
                userPublicId,
                request.role(),
                requester
        );

        return ResponseEntity.ok(
                BubbleMemberFullMapper.toResponse(member)
        );
    }
}
