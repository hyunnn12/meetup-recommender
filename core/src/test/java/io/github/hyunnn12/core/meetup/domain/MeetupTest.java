package io.github.hyunnn12.core.meetup.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.Instant;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MeetupTest {

	// Instant.now()를 쓰면 실행할 때마다 값이 달라져서 30일 계산을 정확히 비교할 수 없다.
    private final Instant now = Instant.parse("2026-12-01T00:00:00Z");

    // 이 메서드가 테스트다.
    @Test
    // 결과 화면에 보일 한글 이름. 테스트가 곧 규칙 문서가 된다.
    @DisplayName("검색을 만들면 대기 상태이고 30일 뒤 만료된다")
    void create() {
        Meetup meetup = Meetup.create(Category.CAFE, "조용한 곳", now);

        // assertThat(실제값).isEqualTo(기대값) - 실제값이 기대값과 같아야 한다.
        assertThat(meetup.getStatus()).isEqualTo(MeetupStatus.PENDING);
        assertThat(meetup.getExpiresAt()).isEqualTo(now.plus(Duration.ofDays(30)));
        assertThat(meetup.getPublicId()).isNotNull();
    }

    @Test
    @DisplayName("출발지는 추가한 순서대로 0번부터 번호가 붙는다")
    void addOrigin_sortOrder() {
        Meetup meetup = Meetup.create(Category.CAFE, null, now);

        meetup.addOrigin("나", "망원역", 37.556, 126.910);
        meetup.addOrigin("민수", "잠실역", 37.513, 127.100);

        assertThat(meetup.getOrigins())
                .extracting(Origin::getSortOrder)
                .containsExactly((short) 0, (short) 1);
    }

    @Test
    @DisplayName("출발지를 7개째 추가하면 예외가 발생한다")
    void addOrigin_max() {
        Meetup meetup = Meetup.create(Category.CAFE, null, now);
        for (int i = 0; i < 6; i++) {
            meetup.addOrigin("친구" + i, "강남역", 37.49, 127.02);
        }

        // assertThatThrownBy(() -> ...) - 이 코드는 예외를 던져야 된다.
        assertThatThrownBy(() -> meetup.addOrigin("7번째", "강남역", 37.49, 127.02))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("최대 6개");
    }
    
    @Test
    @DisplayName("밖에서 출발지 목록을 직접 수정할 수 없다")
    void origins_unmodifiable() {
        Meetup meetup = Meetup.create(Category.CAFE, null, now);
        meetup.addOrigin("나", "망원역", 37.556, 126.910);

        assertThatThrownBy(() -> meetup.getOrigins().clear())
                .isInstanceOf(UnsupportedOperationException.class);
    }
}