package io.github.lesmol.shared.mail.model;

import lombok.*;

import java.util.List;

/** The content of a market update, shown by the {@code market-report} template. */
@Data
@SuperBuilder
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class MarketUpdate extends BaseEmail {
    /** The stocks to list, in display order. */
    private List<Stock> stocks;
    /** The exchange rate to show below the stocks. */
    private Forex forex;
}
