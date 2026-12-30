// 우리가 쓰기 좋게 정리한 장소 정보

package io.github.hyunnn12.core.place;

public record PlaceCandidate(
		String externalId,			// 카카오 장소 id -> 나중에 recommended_place.exteranl_place_id
		String name,
		String categoryName,		// 예: "음식점 > 카페 > 공차"
		String categoryGroupCode,	// 예: "CE7", 업종 코드가 없으면 ""
		String address,
		double lat,
		double lng,
		Integer distanceMeters,		// 기준 좌표가 없었으면 null
		String placeUrl
		) {
}
