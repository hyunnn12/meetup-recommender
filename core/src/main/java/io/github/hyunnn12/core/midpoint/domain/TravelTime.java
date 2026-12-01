package io.github.hyunnn12.core.midpoint.domain;

import io.github.hyunnn12.core.meetup.domain.Origin;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "travel_time")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class TravelTime {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "candidate_id", nullable = false)
	private MidpointCandidate candidate;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "origin_id", nullable = false)
	private Origin origin;
	
	@Column(nullable = false)
	private int minutes;
	
	// 같은 패키지(MidpointCandidate)에서만 호출
	TravelTime(MidpointCandidate candidate, Origin origin, int minutes) {
		this.candidate = candidate;
		this.origin = origin;
		this.minutes = minutes;
	}
}
