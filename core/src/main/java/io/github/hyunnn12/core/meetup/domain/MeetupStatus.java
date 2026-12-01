package io.github.hyunnn12.core.meetup.domain;

public enum MeetupStatus {
	PENDING,				// 대기
	CALCULATING_MIDPOINT,	// 중간 지점 계산 중
	RECOMMENDING,			// 장소 추천 중
	COMPLETED,				// 완료
	FAILED					// 실패
}
