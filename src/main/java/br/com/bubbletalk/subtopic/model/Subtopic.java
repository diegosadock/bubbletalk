package br.com.bubbletalk.subtopic.model;

import java.util.UUID;

import br.com.bubbletalk.bubble.model.Bubble;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "tbl_subtopics",
    uniqueConstraints = @UniqueConstraint(columnNames = {"bubble_id", "name"})
)
public class Subtopic {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
        name = "public_id",
        nullable = false,
        unique = true,
        columnDefinition = "BINARY(16)"
    )
    private UUID publicId;

    @ManyToOne(optional = false)
    @JoinColumn(name = "bubble_id")
    private Bubble bubble;

    @Column(nullable = false, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    @PrePersist
    private void prePersist() {
        if (publicId == null) {
            publicId = UUID.randomUUID();
        }
    }

	public Subtopic(Long id, UUID publicId, Bubble bubble, String name, String description) {
		super();
		this.id = id;
		this.publicId = publicId;
		this.bubble = bubble;
		this.name = name;
		this.description = description;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public UUID getPublicId() {
		return publicId;
	}

	public void setPublicId(UUID publicId) {
		this.publicId = publicId;
	}

	public Bubble getBubble() {
		return bubble;
	}

	public void setBubble(Bubble bubble) {
		this.bubble = bubble;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}
    
    
}

