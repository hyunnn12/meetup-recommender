package io.github.hyunnn12.core.meetup.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.hyunnn12.core.meetup.domain.Meetup;

public interface MeetupRepository extends JpaRepository<Meetup, Long>{
	Optional<Meetup> findByPublicId(UUID publicId);
}
