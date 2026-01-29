package br.com.bubbletalk.bubblemember.service;

import java.util.List;
import java.util.UUID;

import br.com.bubbletalk.bubblemember.model.BubbleMember;
import br.com.bubbletalk.user.model.User;

public interface IBubbleMemberService {

    BubbleMember join(UUID bubblePublicId, User user);

    void leave(UUID bubblePublicId, User user);

    List<BubbleMember> findUserBubbles(User user);

    List<BubbleMember> findBubbleMembers(UUID bubblePublicId);

    BubbleMember changeRole(
            UUID bubblePublicId,
            UUID userPublicId,
            String role,
            User requester
    );
}
