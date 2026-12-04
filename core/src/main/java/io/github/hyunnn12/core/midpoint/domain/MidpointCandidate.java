package io.github.hyunnn12.core.midpoint.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import io.github.hyunnn12.core.meetup.domain.Meetup;
import io.github.hyunnn12.core.meetup.domain.Origin;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "midpoint_candidate")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class MidpointCandidate {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "meetup_id", nullable = false)
	private Meetup meetup;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "station_id", nullable = false)
	private Station staion;
	
	@Column(nullable = false)
	private short rank;
	
	@Column(nullable = false)
	private int totalMinutes;
	
	@Column(nullable = false)
	private int maxMinutes;
	
	@OneToMany(mappedBy = "candidate", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<TravelTime> travelTimes = new ArrayList<>();
	
	public static MidpointCandidate create(Meetup meetup, Station station, short rank) {
		MidpointCandidate candidate = new MidpointCandidate();
		candidate.meetup = meetup;
		candidate.staion = station;
		candidate.rank = rank;
		return candidate;
	}
	
	// 출발지별 이동시간을 추가하면서 총합과 최댓값을 함께 갱신
	public void addTravelTime(Origin origin, int minutes) {
		travelTimes.add(new TravelTime(this, origin, minutes));
		this.totalMinutes += minutes;
		this.maxMinutes = Math.max(this.maxMinutes, minutes);
	}
	
	public List<TravelTime> getTravelTimes() {
		return Collections.unmodifiableList(travelTimes);
	}
}
