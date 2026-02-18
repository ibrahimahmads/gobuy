package com.enigmacamp.gobuy.service;

import com.enigmacamp.gobuy.dto.request.WalletDebitRequest;
import com.enigmacamp.gobuy.dto.response.WalletDebitResponse;
import com.enigmacamp.gobuy.entity.Wallet;

import java.math.BigDecimal;
import java.util.List;

public interface WalletService {
    Wallet createWallet(Wallet wallet);
    List<Wallet> findAllWallet();
    WalletDebitResponse debit(WalletDebitRequest walletDebitRequest);
}
