// 환경변수의 카카오 키를 Java가 쓸 수 있게 담아 둠

package io.github.hyunnn12.core.place.kakao;

import org.springframework.boot.context.properties.ConfigurationProperties;

// application.yaml의 kakao: 아래 값을 이 record에 담아 준다
@ConfigurationProperties(prefix = "kakao")
public record KakaoProperties(String restApikey, String baseUrl) {
}
