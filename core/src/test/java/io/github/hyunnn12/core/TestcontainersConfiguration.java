package io.github.hyunnn12.core;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

@TestConfiguration(proxyBeanMethods = false)
public class TestcontainersConfiguration {

	@Bean
	// 컨테이너가 뜨면 DB 주소를 Spring에 자동으로 연결. local.yaml의 localhost 설정 대신 이 컨테이너를 쓴다.
	@ServiceConnection
	PostgreSQLContainer postgresContainer() {
		// pgvector/pgvector:pg17 - 운영과 같은 DB 이미지
		// .asCompatibleSubstituteFor("postgres") - 이 이미지는 PostgreSQL과 호환된다고 알려준다. 이게 없으면 Testcontainers가 공식 postgres 이미지가 아니라며 거부
		return new PostgreSQLContainer(DockerImageName.parse("pgvector/pgvector:pg17").asCompatibleSubstituteFor("postgres"));
	}

}
