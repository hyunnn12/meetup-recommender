package io.github.hyunnn12.core.recommendation.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import io.github.hyunnn12.core.meetup.domain.Meetup;
import io.github.hyunnn12.core.midpoint.domain.MidpointCandidate;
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
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "recommendation")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Recommendation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "meetup_id", nullable = false)
	private Meetup meetup;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "candidate_id", nullable = false)
	private MidpointCandidate candidate;
	
	// AI 서비스가 만든 JSON을 Java가 그대로 보관만 한다. 자바가 안의 내용을 해석할 일이 없으니, 문자열 그대로 jsonb 컬럼에 넣고 꺼낸다. @JdbcTypeCode는 "이 문자열은 JSON이나 jsonb로 넣어라" 라는 표시
	@JdbcTypeCode(SqlTypes.JSON)
	@Column(columnDefinition = "jsonb")
	private String conditions;
	
	// DB 컬럼이 TEXT라서 JPA에게 알려준다. 안 적으면 JPA는 String을 VARCHAR(255)로 생각해서 validate가 타입이 다르다고 할 수 있다.
	@Column(columnDefinition = "text")
	private String summary;
	
	@Column(nullable = false, updatable = false)
	private Instant createdAt;
	
	@OneToMany(mappedBy = "recommendation", cascade = CascadeType.ALL, orphanRemoval = true)
	@OrderBy("rank ASC")
	private List<RecommendedPlace> places = new ArrayList<>();
	
	public static Recommendation create(Meetup meetup, MidpointCandidate candidate, String conditions, String summary, Instant now) {
		Recommendation recommendation = new Recommendation();
		recommendation.meetup = meetup;
		recommendation.candidate = candidate;
		recommendation.conditions = conditions;
		recommendation.summary = summary;
		recommendation.createdAt = now;
		return recommendation;
	}
	
	public void addPlace(String externalPlaceId, String name, String placeCategory, double lat, double lng, String reason) {
		short rank = (short) (places.size() + 1);	// 1위, 2위, 3위 ...
		places.add(new RecommendedPlace(this, rank, externalPlaceId, name, placeCategory, lat, lng, reason));
	}
	
	public List<RecommendedPlace> getPlaces() {
		return Collections.unmodifiableList(places);
	}
}
