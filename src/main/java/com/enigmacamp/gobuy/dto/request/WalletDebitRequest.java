package com.enigmacamp.gobuy.dto.request;

import java.math.BigDecimal;

public record WalletDebitRequest(String email, BigDecimal amount) {
}