package io.github.hyunnn12.core.meetup.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.Instant;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.annotation.Import;
import org.springframework.transaction.annotation.Transactional;

import io.github.hyunnn12.core.TestcontainersConfiguration;
import io.github.hyunnn12.core.meetup.domain.Category;
import io.github.hyunnn12.core.meetup.domain.Meetup;
import io.github.hyunnn12.core.meetup.domain.Origin;
import jakarta.persistence.EntityManager;

// 실제 서버처럼 Spring 전체를 띄움
@SpringBootTest
// TestcontainersConfiguration 컨테이너 설정을 사용
@Import(TestcontainersConfiguration.class)
// 테스트가 끝나면 저장한 데이터를 자동으로 되돌린다.(다음 테스트에 영향 없음)
@Transactional
class MeetupRepositoryTest {

    @Autowired MeetupRepository meetupRepository;
    @Autowired EntityManager em;

    @Test
    @DisplayName("검색을 저장하면 출발지도 함께 저장되고, publicId로 순서대로 꺼낼 수 있다")
    void saveWithOrigins() {
        Meetup meetup = Meetup.create(Category.CAFE, "조용한 곳", Instant.now());
        meetup.addOrigin("나", "망원역", 37.556, 126.910);
        meetup.addOrigin("민수", "잠실역", 37.513, 127.100);
        // Origin은 따로 저장하지 않는다. -> cascade가 동작하는지 확인
        meetupRepository.save(meetup);

        /*
        flush()와 clear()를 쓰는 이유?
        JPA는 저장한 객체를 메모리(1차 캐시)에 들고 있다. 이 두 줄이 없으면 findByPublicId()가 DB를 안 보고 메모리에 있던 객체를 그대로 돌려줘서, DB에 진짜로 들어갔는지 확인이 되지 않는다.
        flush()로 DB에 실제로 넣고, clear()로 메모리를 비워서 반드시 DB에서 다시 꺼내게 만드는 것.
        */
        em.flush();   // 지금까지의 변경을 DB에 실제로 INSERT
        em.clear();   // JPA가 들고 있던 객체를 비움 → 다음 조회는 반드시 DB에서

        Meetup found = meetupRepository.findByPublicId(meetup.getPublicId()).orElseThrow();

        assertThat(found.getOrigins())
                .extracting(Origin::getLabel)
                .containsExactly("나", "민수");
    }
}