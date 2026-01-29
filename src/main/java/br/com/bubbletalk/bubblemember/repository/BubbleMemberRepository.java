package br.com.bubbletalk.bubblemember.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.bubbletalk.bubblemember.model.BubbleMember;

public interface BubbleMemberRepository extends JpaRepository<BubbleMember, Long> {

    boolean existsByUserIdAndBubbleId(Long userId, Long bubbleId);

    Optional<BubbleMember> findByUserIdAndBubbleId(Long userId, Long bubbleId);

    List<BubbleMember> findByBubbleId(Long bubbleId);

    List<BubbleMember> findByUserId(Long userId);

    // usado para changeRole
    Optional<BubbleMember> findByUserPublicIdAndBubbleId(UUID userPublicId, Long bubbleId);
}
