package br.com.bubbletalk.bubble.service;

import java.util.List;
import java.util.UUID;

import br.com.bubbletalk.bubble.dto.request.CreateBubbleRequestDTO;
import br.com.bubbletalk.bubble.model.Bubble;
import br.com.bubbletalk.user.model.User;

public interface IBubbleService {

    Bubble create(CreateBubbleRequestDTO dto, User creator);

    Bubble update(UUID publicId, CreateBubbleRequestDTO dto, User user);

    void delete(UUID publicId, User user);

    Bubble findByPublicId(UUID publicId);

    List<Bubble> findPublicBubbles();

    List<Bubble> findByCreator(User user);
}
