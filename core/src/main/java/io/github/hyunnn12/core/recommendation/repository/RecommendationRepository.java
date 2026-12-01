package io.github.hyunnn12.core.recommendation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.hyunnn12.core.recommendation.domain.Recommendation;

public interface RecommendationRepository extends JpaRepository<Recommendation, Long>{
	List<Recommendation> findByMeetupIdOrderByCreatedAtAsc(Long meetupId);
}
