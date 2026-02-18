package com.enigmacamp.gobuy.controller;

import com.enigmacamp.gobuy.dto.request.WalletDebitRequest;
import com.enigmacamp.gobuy.dto.response.WalletDebitResponse;
import com.enigmacamp.gobuy.entity.Wallet;
import com.enigmacamp.gobuy.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/wallets")
public class WalletController {
    private final WalletService walletService;

    @Autowired
    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @GetMapping
    public List<Wallet> findAllWallet() {
        return walletService.findAllWallet();
    }

    @PostMapping
    public Wallet createWallet(@RequestBody Wallet wallet) {
        return walletService.createWallet(wallet);
    }

    @PostMapping("/debit")
    public WalletDebitResponse debit(@RequestBody WalletDebitRequest walletDebitRequest) {
        return walletService.debit(walletDebitRequest);
    }
}
