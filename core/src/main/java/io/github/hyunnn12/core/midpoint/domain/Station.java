package io.github.hyunnn12.core.midpoint.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "station")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Station {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false, length = 50)
	private String name;
	
	@Column(nullable = false, length = 100)
	private String lines;
	
	@Column(nullable = false)
	private double lat;
	
	@Column(nullable = false)
	private double lng;
	
	// 역 목록은 나중에 flyway로 넣지만, 테스트 코드에서 역을 만들 때 쓰려고 of()를 열어뒀다.
	public static Station of(String name, String lines, double lat, double lng) {
		Station station = new Station();
		station.name = name;
		station.lines = lines;
		station.lat = lat;
		station.lng = lng;
		return station;
	}
}
