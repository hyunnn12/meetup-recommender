package io.github.hyunnn12.core.midpoint.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.hyunnn12.core.midpoint.domain.MidpointCandidate;

public interface MidpointCandidateRepository extends JpaRepository<MidpointCandidate, Long>{
	// 이 검색의 후보들을 1위부터 순서대로
	List<MidpointCandidate> findByMeetupIdOrderByRankAsc(Long meetupId);
}
