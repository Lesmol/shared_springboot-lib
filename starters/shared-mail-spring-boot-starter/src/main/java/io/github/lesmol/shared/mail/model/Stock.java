package io.github.lesmol.shared.mail.model;

/**
 * A stock's price and how it has changed. Values are shown as given, so format them first.
 *
 * @param symbol               the ticker symbol, such as {@code UBER}
 * @param open                 the current opening price, without a currency symbol
 * @param pastOpen             the opening price one month ago, without a currency symbol
 * @param percentageDifference the change between the two, without a percent sign
 */
public record Stock(String symbol, String open, String pastOpen, String percentageDifference) {
}
