package com.uni.autoweb.services.llm;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

class LocalModelServiceTest {
    @Test
    void sendsExpectedJsonBodyToGenerateEndpoint() {
        RestClient.Builder builder = RestClient.builder();
        MockRestServiceServer server = MockRestServiceServer.bindTo(builder).build();
        LocalModelService service = new LocalModelService(
                builder.baseUrl("http://127.0.0.1:8000").build());

        server.expect(requestTo("http://127.0.0.1:8000/generate"))
                .andExpect(method(HttpMethod.POST))
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(content().json("""
                        {
                          "prompt": "hello",
                          "max_new_tokens": 1024,
                          "temperature": 0.7
                        }
                        """))
                .andRespond(withSuccess("{\"response\":\"generated\"}", MediaType.APPLICATION_JSON));

        assertEquals("generated", service.generate("hello"));
        server.verify();
    }
}
