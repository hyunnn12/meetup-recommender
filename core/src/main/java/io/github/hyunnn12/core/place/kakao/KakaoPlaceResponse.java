// 카카오 JSON을 모양 그대로 받음

package io.github.hyunnn12.core.place.kakao;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import io.github.hyunnn12.core.place.PlaceCandidate;

// 카카오 장소 검색 응답을 "그대로" 받는 그릇
// 카카오가 우리가 안 적은 필드(category_group_name, same_name등)을 줘도 에러 없이 무시
@JsonIgnoreProperties(ignoreUnknown = true)
public record KakaoPlaceResponse(List<Document> documents, Meta meta) {
	
	@JsonIgnoreProperties(ignoreUnknown = true)
	// 카카오 응답에서만 쓰는 모양이라 한 파일에 묶는다.
	public record Document(
			String id,
			// 카카오는 place_name(snake_case), Java는 placeName(camelCase). 이름표를 이어 줌
			@JsonProperty("place_name") String placeName,
			@JsonProperty("category_name") String categoryName,
			@JsonProperty("category_group_code") String categoryGroupCode,
			// 도로명 주소가 비면 지번 주소 : 도로명 주소가 빈 곳이 있는지 체크하기 위해(ex. 사람 많이 없는 프린트카페)
			@JsonProperty("road_address_name") String roadAddressName,
			@JsonProperty("address_name") String addressName,
			String phone,
			@JsonProperty("place_url") String placeUrl,
			String x,			// 경도(lng), 문자열로 온다.
			String y,			// 위도(lat), 문자열로 온다.
			String distance) {	// 미터, 좌표를 안 주면 ""로 온다.
		
		// 카카오 모양 -> 우리 모양. x/y 변환은 여기 한 곳에서만 한다.
		public PlaceCandidate toCandidate() {
			return new PlaceCandidate(
					id,
					placeName,
					categoryName,
					categoryGroupCode,
					isBlank(roadAddressName) ? addressName : roadAddressName,
					Double.parseDouble(y),	// lat <- y
					Double.parseDouble(x),	// lng <- x
					// 값이 없을 때 null을 넣고 int는 null을 못 담음
					isBlank(distance) ? null : Integer.valueOf(distance),
					placeUrl);
		}
		
		private static boolean isBlank(String s) {
			return s == null || s.isBlank();
		}
	}
	
	@JsonIgnoreProperties(ignoreUnknown = true)
	// 카카오 응답에서만 쓰는 모양이라 한 파일에 묶는다.
	public record Meta(
			@JsonProperty("total_count") int totalCount,
			@JsonProperty("pageable_count") int pageableCount,
			@JsonProperty("is_end") boolean isEnd) {
	}
}
