package com.nikhil.lc4j.guardrails;

public record RefundRecommendation(
        boolean approved,
        int refundAmount,
        String reason
) {
}
