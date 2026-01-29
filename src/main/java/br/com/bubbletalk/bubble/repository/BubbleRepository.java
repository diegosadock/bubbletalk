package br.com.bubbletalk.bubble.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.bubbletalk.bubble.model.Bubble;

public interface BubbleRepository extends JpaRepository<Bubble, Long> {

    Optional<Bubble> findByPublicId(UUID publicId);

    boolean existsByNameIgnoreCase(String name);

    List<Bubble> findByIsPublicTrue();

    List<Bubble> findByCreatedById(Long userId);
}
