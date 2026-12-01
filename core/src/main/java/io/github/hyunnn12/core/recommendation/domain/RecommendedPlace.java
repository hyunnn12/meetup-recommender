package io.github.hyunnn12.core.recommendation.domain;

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
@Table(name = "recommended_place")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class RecommendedPlace {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "recommendation_id", nullable = false)
	private Recommendation recommendation;
	
	@Column(nullable = false)
	private short rank;
	
	@Column(nullable = false, length = 50)
	private String externalPlaceId;
	
	@Column(nullable = false, length = 200)
	private String name;
	
	@Column(length = 100)
	private String placeCategory;
	
	@Column(nullable = false)
	private double lat;
	
	@Column(nullable = false)
	private double lng;
	
	@Column(nullable = false, columnDefinition = "text")
	private String reason;
	
	RecommendedPlace(Recommendation recommendation, short rank, String externalPlaceId, String name, String placeCategory, double lat, double lng, String reason) {
		this.recommendation = recommendation;
		this.rank = rank;
		this.externalPlaceId = externalPlaceId;
		this.name = name;
		this.placeCategory = placeCategory;
		this.lat = lat;
		this.lng = lng;
		this.reason = reason;
	}
}
