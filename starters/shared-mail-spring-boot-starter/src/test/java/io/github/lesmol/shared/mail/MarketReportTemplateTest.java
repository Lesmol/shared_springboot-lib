package io.github.lesmol.shared.mail;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.lesmol.shared.mail.model.Forex;
import io.github.lesmol.shared.mail.model.Stock;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.boot.thymeleaf.autoconfigure.ThymeleafAutoConfiguration;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

class MarketReportTemplateTest {

    @Test
    void rendersStocksAndForex() {
        var variables = Map.<String, Object>of(
                "title", "Weekly Market Insights",
                "stocks", List.of(new Stock("UBER", "75.40", "70.20", "7.41")),
                "forex", new Forex("USDZAR", new BigDecimal("18.45")));

        new ApplicationContextRunner()
                .withConfiguration(AutoConfigurations.of(ThymeleafAutoConfiguration.class))
                .run(context -> {
                    var html = context.getBean(TemplateEngine.class)
                            .process("market-report", new Context(null, variables));
                    assertThat(html).contains("Weekly Market Insights", "UBER", "$75.40", "$70.20", "7.41%",
                            "Forex: USDZAR", "R 18.45");
                });
    }
}
