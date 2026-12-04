package io.github.hyunnn12.core.meetup.domain;

import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "meetup")
@Getter
// JPA는 DB에서 엔티티를 꺼낼 때 기본 생성자가 필요. 하지만 개발자가 new Meetup()으로 빈 객체를 만드는 건 막기 위해 protected로 해둔다.
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Meetup {
	private static final Duration RETENTION = Duration.ofDays(30);
	private static final int MAX_ORIGINS = 6;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	// updatable = false : 한번 정해지면 절대 바뀌면 안 되는 값을 JPA 수준에서 막음
	@Column(nullable = false, unique = true, updatable = false)
	private UUID publicId;
	
	// 기본값은 enum의 순서 번호(0, 1, 2...)를 저장한다. 나중에 enum 중간에 값을 추가하면 기존 데이터의 의미가 바뀌는 사고가 난다. 그래서 string으로
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 30)
	private Category category;
	
	@Column(length = 500)
	private String prompt;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 30)
	private MeetupStatus status;
	
	// TIMESTAMPTZ와 짝을 이루는 타입. 시간대 걱정 없는 "절대 시각"
	@Column(nullable = false, updatable = false)
	private Instant createdAt;
	
	@Column(nullable = false)
	private Instant expiresAt;
	
	// cascade = CascadeType.ALL, orphanRemoval = true =>
	// Meetup을 저장하면 Origin도 같이 저장되고, 목록에서 빼면 DB에서도 지워진다. 출발지는 검색 없이는 존재할 수 없어서 생명주기가 같다.
	@OneToMany(mappedBy = "meetup", cascade = CascadeType.ALL, orphanRemoval = true)
	@OrderBy("sortOrder ASC")
	private List<Origin> origins = new ArrayList<>();
	
	// 생성은 이 메서드로만
	public static Meetup create(Category category, String prompt, Instant now) {
		Meetup meetup = new Meetup();
		meetup.publicId = UUID.randomUUID();
		meetup.category = category;
		meetup.prompt = prompt;
		meetup.status = MeetupStatus.PENDING;
		meetup.createdAt = now;
		meetup.expiresAt = now.plus(RETENTION);
		return meetup;
	}
	
	public void addOrigin(String label, String addressName, double lat, double lng) {
		if (origins.size() >= MAX_ORIGINS) {
			throw new IllegalStateException("출발지는 최대 "+ MAX_ORIGINS + "개까지 입력할 수 있습니다.");
		}
		origins.add(new Origin(this, label, addressName, lat, lng, (short) origins.size()));
	}
	
	public void changeStatus(MeetupStatus next) {
		this.status = next;
	}
	
	public List<Origin> getOrigins() {
		return Collections.unmodifiableList(origins);
	}
}
