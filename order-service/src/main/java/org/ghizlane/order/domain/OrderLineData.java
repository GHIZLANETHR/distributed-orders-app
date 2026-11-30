package org.ghizlane.order.domain;

import java.math.BigDecimal;

public record OrderLineData(
        String id,
        String productId,
        int quantity,
        BigDecimal unitPrice,
        BigDecimal discount
) {
    public BigDecimal total() {
        BigDecimal gross = unitPrice.multiply(BigDecimal.valueOf(quantity));
        return gross.subtract(gross.multiply(discount));
    }
}