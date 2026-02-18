package com.enigmacamp.gobuy.dto.response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WalletDebitResponse {
    private String status;
    private String transactionId;
    private String message;
}
