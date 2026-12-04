package io.github.hyunnn12.core.midpoint.domain;

import io.github.hyunnn12.core.meetup.domain.Category;
import io.github.hyunnn12.core.meetup.domain.Meetup;
import io.github.hyunnn12.core.meetup.domain.Origin;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class MidpointCandidateTest {

    @Test
    @DisplayName("이동시간을 추가하면 총합과 최댓값이 자동으로 계산된다")
    void addTravelTime() {
        Meetup meetup = Meetup.create(Category.CAFE, null, Instant.now());
        meetup.addOrigin("나", "망원역", 37.556, 126.910);
        meetup.addOrigin("민수", "잠실역", 37.513, 127.100);
        meetup.addOrigin("지영", "사당역", 37.476, 126.981);
        List<Origin> origins = meetup.getOrigins();

        Station hapjeong = Station.of("합정", "2호선,6호선", 37.549, 126.913);
        MidpointCandidate candidate = MidpointCandidate.create(meetup, hapjeong, (short) 1);

        candidate.addTravelTime(origins.get(0), 20);
        candidate.addTravelTime(origins.get(1), 35);
        candidate.addTravelTime(origins.get(2), 28);

        assertThat(candidate.getTotalMinutes()).isEqualTo(83);
        assertThat(candidate.getMaxMinutes()).isEqualTo(35);
        assertThat(candidate.getTravelTimes()).hasSize(3);
    }
}