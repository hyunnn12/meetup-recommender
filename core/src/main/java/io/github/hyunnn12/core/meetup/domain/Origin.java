package io.github.hyunnn12.core.meetup.domain;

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
@Table(name = "origin")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Origin {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	// ManyToOne(fetch = LAZY) : 출발지를 조회할 때 Meetup까지 같이 조회하지 않고, 실제로 쓸 때만 가져온다. 기본값은 필요 없는 쿼리를 날려 성능 문제를 일으키기 쉽기 때문에
	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "meetup_id", nullable = false)
	private Meetup meetup;
	
	@Column(length = 30)
	private String label;
	
	@Column(nullable = false, length = 200)
	private String addressName;
	
	@Column(nullable = false)
	private double lat;
	
	@Column(nullable = false)
	private double lng;
	
	// DB 컬럼이 SMALLINT라서 자바도 short로 맞춘다. int로 쓰면 ddl-auto: validate가 "타입이 다르다"며 서버 시작을 막는다.
	@Column(nullable = false)
	private short sortOrder;
	
	// 같은 패키지(Meetup)에서만 호출 가능
	Origin(Meetup meetup, String label, String addressName, double lat, double lng, short sortOrder) {
		this.meetup = meetup;
		this.label = label;
		this.addressName = addressName;
		this.lat = lat;
		this.lng = lng;
		this.sortOrder = sortOrder;
	}
}
