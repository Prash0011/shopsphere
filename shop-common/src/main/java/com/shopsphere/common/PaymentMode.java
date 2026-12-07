package com.shopsphere.common;

import java.math.BigDecimal;
import java.math.RoundingMode;

public enum PaymentMode {
    UPI {
        @Override
        public BigDecimal fee(BigDecimal amount) {
            return BigDecimal.ZERO;
        }
    },
    CARD {
        @Override
        public BigDecimal fee(BigDecimal amount) {
            // TODO: 2% of amount, rounded to 2 decimal places
		BigDecimal rate = new BigDecimal("0.02");        // 2% as a decimal
        BigDecimal fee = amount.multiply(rate);          // amount * 0.02
        return fee.setScale(2, RoundingMode.HALF_UP);    // round to 2 decimals
        }
    },
    COD {
        @Override
        public BigDecimal fee(BigDecimal amount) {
            // TODO: flat 30
            return new BigDecimal("30"); 
        }
    };

    public abstract BigDecimal fee(BigDecimal amount);
}