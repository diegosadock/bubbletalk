package br.com.bubbletalk.bubble.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.bubbletalk.bubble.dto.request.CreateBubbleRequestDTO;
import br.com.bubbletalk.bubble.mapper.BubbleCreateMapper;
import br.com.bubbletalk.bubble.model.Bubble;
import br.com.bubbletalk.bubble.repository.BubbleRepository;
import br.com.bubbletalk.bubble.service.IBubbleService;
import br.com.bubbletalk.user.model.User;
import jakarta.persistence.EntityNotFoundException;

@Service
@Transactional
public class BubbleServiceImpl implements IBubbleService {

    private final BubbleRepository bubbleRepository;

    public BubbleServiceImpl(BubbleRepository bubbleRepository) {
        this.bubbleRepository = bubbleRepository;
    }

    @Override
    public Bubble create(CreateBubbleRequestDTO dto, User creator) {
        Bubble bubble = BubbleCreateMapper.toEntity(dto, creator);
        return bubbleRepository.save(bubble);
    }

    @Override
    public Bubble update(UUID publicId, CreateBubbleRequestDTO dto, User user) {
        Bubble bubble = findByPublicId(publicId);

        if (!bubble.getCreatedBy().getId().equals(user.getId())) {
            throw new SecurityException("Only creator can update the bubble");
        }

        bubble.setName(dto.name());
        bubble.setDescription(dto.description());
        bubble.setSpiritualGuidelines(dto.spiritualGuidelines());
        bubble.setIsPublic(dto.isPublic());
        bubble.setBubbleType(dto.bubbleType());

        return bubbleRepository.save(bubble);
    }

    @Override
    public void delete(UUID publicId, User user) {
        Bubble bubble = findByPublicId(publicId);

        if (!bubble.getCreatedBy().getId().equals(user.getId())) {
            throw new SecurityException("Only creator can delete the bubble");
        }

        bubbleRepository.delete(bubble);
    }

    @Override
    @Transactional(readOnly = true)
    public Bubble findByPublicId(UUID publicId) {
        return bubbleRepository.findByPublicId(publicId)
                .orElseThrow(() ->
                        new EntityNotFoundException("Bubble not found")
                );
    }

    @Override
    @Transactional(readOnly = true)
    public List<Bubble> findPublicBubbles() {
        return bubbleRepository.findByIsPublicTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Bubble> findByCreator(User user) {
        return bubbleRepository.findByCreatedById(user.getId());
    }
}
