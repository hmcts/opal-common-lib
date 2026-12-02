package uk.gov.hmcts.opal.common.legacy.client;

import java.time.Duration;
import feign.Request;
import feign.Retryer;
import org.springframework.cloud.openfeign.FeignClientBuilder;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Conditional;
import org.springframework.context.annotation.Configuration;
import uk.gov.hmcts.opal.common.legacy.config.LegacyGatewayProperties;

/** Registers the Legacy Feign client when a gateway URL is configured. */
@Configuration(proxyBeanMethods = false)
@Conditional(LegacyGatewayUrlCondition.class)
public class LegacyGatewayClientConfiguration {

    @Bean
    LegacyGatewayClient legacyGatewayClient(ApplicationContext context, LegacyGatewayProperties properties) {
        return new FeignClientBuilder(context)
            .forType(LegacyGatewayClient.class, "legacyGateway")
            .url(properties.getUrl())
            .customize(builder -> builder
                .retryer(Retryer.NEVER_RETRY)
                .options(new Request.Options(Duration.ofSeconds(30), Duration.ofSeconds(10), false)))
            .build();
    }
}
