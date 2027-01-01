package io.github.lesmol.shared.mail.model;

import java.math.BigDecimal;

/**
 * An exchange rate.
 *
 * @param ticker       the currency pair, such as {@code USDZAR}
 * @param openingPrice the opening rate, shown in rand
 */
public record Forex(String ticker, BigDecimal openingPrice) {
}
