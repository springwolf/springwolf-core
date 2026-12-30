// SPDX-License-Identifier: Apache-2.0
package io.github.springwolf.plugins.kafka.controller;

import io.github.springwolf.asyncapi.v3.model.schema.SchemaObject;
import io.github.springwolf.core.asyncapi.schemas.SchemasService;
import io.github.springwolf.plugins.kafka.fixture.SpringwolfIntegrationTest;
import io.github.springwolf.plugins.kafka.integrationtests.application.basic.TestApplication;
import io.github.springwolf.plugins.kafka.publish.SpringwolfKafkaPublisher;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.json.JsonMapper;

import java.util.HashMap;
import java.util.Map;

import static org.mockito.ArgumentMatchers.anyMap;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@SpringBootTest(classes = TestApplication.class, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@SpringwolfIntegrationTest
class SpringwolfKafkaPublisherIntegrationTest {

    @LocalServerPort
    private int port;

    private final RestClient restClient = RestClient.create();

    @Autowired
    private JsonMapper jsonMapper;

    @Autowired
    private SchemasService schemasService;

    @MockitoBean
    private SpringwolfKafkaPublisher publisher;

    @BeforeEach
    void setup() {
        when(publisher.isEnabled()).thenReturn(true);
        schemasService.registerSchema(SchemaObject.builder()
                .title(String.class.getName())
                .properties(new HashMap<>())
                .build());
    }

    @Test
    void publishEndpointSendsMessageToKafkaPublisher() {
        // given
        String body = jsonMapper.writeValueAsString(Map.of(
                "bindings",
                Map.of("key", "example-key"),
                "headers",
                Map.of(),
                "type",
                String.class.getCanonicalName(),
                "payload",
                "\"payload\""));

        // when
        restClient
                .post()
                .uri(url())
                .body(body)
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .retrieve()
                .body(String.class);

        // then
        verify(publisher).send(eq("example-topic"), eq("example-key"), anyMap(), eq("payload"));
    }

    private String url() {
        return "http://localhost:%d/springwolf/plugin/kafka/publish?topic=example-topic".formatted(port);
    }
}
