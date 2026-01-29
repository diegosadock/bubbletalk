package br.com.bubbletalk.bubblemember.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.bubbletalk.bubble.model.Bubble;
import br.com.bubbletalk.bubble.service.IBubbleService;
import br.com.bubbletalk.bubblemember.model.BubbleMember;
import br.com.bubbletalk.bubblemember.model.BubbleRole;
import br.com.bubbletalk.bubblemember.repository.BubbleMemberRepository;
import br.com.bubbletalk.user.model.User;
import jakarta.persistence.EntityNotFoundException;

@Service
@Transactional
public class BubbleMemberServiceImpl implements IBubbleMemberService {

    private final BubbleMemberRepository bubbleMemberRepository;
    private final IBubbleService bubbleService;

    public BubbleMemberServiceImpl(
            BubbleMemberRepository bubbleMemberRepository,
            IBubbleService bubbleService
    ) {
        this.bubbleMemberRepository = bubbleMemberRepository;
        this.bubbleService = bubbleService;
    }

    @Override
    public BubbleMember join(UUID bubblePublicId, User user) {
        Bubble bubble = bubbleService.findByPublicId(bubblePublicId);

        if (bubbleMemberRepository.existsByUserIdAndBubbleId(
                user.getId(), bubble.getId()
        )) {
            throw new IllegalStateException("User already joined this bubble");
        }

        BubbleMember member = new BubbleMember();
        member.setUser(user);
        member.setBubble(bubble);
        member.setRole(BubbleRole.MEMBER);

        return bubbleMemberRepository.save(member);
    }

    @Override
    public void leave(UUID bubblePublicId, User user) {
        Bubble bubble = bubbleService.findByPublicId(bubblePublicId);

        BubbleMember member = bubbleMemberRepository
                .findByUserIdAndBubbleId(user.getId(), bubble.getId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Membership not found")
                );

        bubbleMemberRepository.delete(member);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BubbleMember> findUserBubbles(User user) {
        return bubbleMemberRepository.findByUserId(user.getId());
    }

    @Override
    @Transactional(readOnly = true)
    public List<BubbleMember> findBubbleMembers(UUID bubblePublicId) {
        Bubble bubble = bubbleService.findByPublicId(bubblePublicId);
        return bubbleMemberRepository.findByBubbleId(bubble.getId());
    }

    @Override
    public BubbleMember changeRole(
            UUID bubblePublicId,
            UUID userPublicId,
            String role,
            User requester
    ) {
        Bubble bubble = bubbleService.findByPublicId(bubblePublicId);

        // requester precisa ser ADMIN ou OWNER
        BubbleMember requesterMember = bubbleMemberRepository
                .findByUserIdAndBubbleId(requester.getId(), bubble.getId())
                .orElseThrow(() ->
                        new SecurityException("Requester is not a member")
                );

        if (requesterMember.getRole() == BubbleRole.MEMBER) {
            throw new SecurityException("Insufficient permissions");
        }

        BubbleMember target = bubbleMemberRepository
                .findByUserPublicIdAndBubbleId(userPublicId, bubble.getId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Target member not found")
                );

        target.setRole(BubbleRole.valueOf(role));
        return bubbleMemberRepository.save(target);
    }
}
