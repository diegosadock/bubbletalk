package br.com.bubbletalk.bubblemember.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import br.com.bubbletalk.bubble.model.Bubble;
import br.com.bubbletalk.user.model.User;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(
    name = "tbl_bubble_members",
    uniqueConstraints = @UniqueConstraint(columnNames = {"bubble_id", "user_id"})
)
public class BubbleMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "bubble_id")
    private Bubble bubble;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    private BubbleRole role = BubbleRole.MEMBER;

    @CreationTimestamp
    private LocalDateTime joinedAt;
    
    public BubbleMember() {}

	public BubbleMember(Long id, Bubble bubble, User user, BubbleRole role, LocalDateTime joinedAt) {
		super();
		this.id = id;
		this.bubble = bubble;
		this.user = user;
		this.role = role;
		this.joinedAt = joinedAt;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Bubble getBubble() {
		return bubble;
	}

	public void setBubble(Bubble bubble) {
		this.bubble = bubble;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public BubbleRole getRole() {
		return role;
	}

	public void setRole(BubbleRole role) {
		this.role = role;
	}

	public LocalDateTime getJoinedAt() {
		return joinedAt;
	}

	public void setJoinedAt(LocalDateTime joinedAt) {
		this.joinedAt = joinedAt;
	}
    
    
}

