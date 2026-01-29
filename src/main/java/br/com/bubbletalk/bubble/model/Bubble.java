package br.com.bubbletalk.bubble.model;

import java.time.LocalDateTime;
import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;

import br.com.bubbletalk.user.model.User;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "tbl_bubbles")
public class Bubble {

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

    @Column(nullable = false, unique = true, length = 100)
    private String name;

    @Column(length = 500)
    private String description;

    @Lob
    private String spiritualGuidelines;

    private Boolean isPublic = true;

    @ManyToOne(optional = false)
    @JoinColumn(name = "created_by")
    private User createdBy;
    
    @Enumerated(EnumType.STRING)
    private BubbleType bubbleType = BubbleType.GENERAL;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @PrePersist
    private void prePersist() {
        if (publicId == null) {
            publicId = UUID.randomUUID();
        }
    }
    
    public Bubble() {}

	public Bubble(Long id, UUID publicId, String name, String description, String spiritualGuidelines, Boolean isPublic,
			User createdBy, BubbleType bubbleType, LocalDateTime createdAt) {
		super();
		this.id = id;
		this.publicId = publicId;
		this.name = name;
		this.description = description;
		this.spiritualGuidelines = spiritualGuidelines;
		this.isPublic = isPublic;
		this.createdBy = createdBy;
		this.bubbleType = bubbleType;
		this.createdAt = createdAt;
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

	public String getSpiritualGuidelines() {
		return spiritualGuidelines;
	}

	public void setSpiritualGuidelines(String spiritualGuidelines) {
		this.spiritualGuidelines = spiritualGuidelines;
	}

	public Boolean getIsPublic() {
		return isPublic;
	}

	public void setIsPublic(Boolean isPublic) {
		this.isPublic = isPublic;
	}

	public User getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(User createdBy) {
		this.createdBy = createdBy;
	}

	public BubbleType getBubbleType() {
		return bubbleType;
	}

	public void setBubbleType(BubbleType bubbleType) {
		this.bubbleType = bubbleType;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}
    
    
}

