package com.enigmacamp.gobuy.service.impl;

import com.enigmacamp.gobuy.dto.request.WalletDebitRequest;
import com.enigmacamp.gobuy.dto.response.WalletDebitResponse;
import com.enigmacamp.gobuy.entity.Wallet;
import com.enigmacamp.gobuy.repository.WalletRepository;
import com.enigmacamp.gobuy.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class WalletServiceImpl implements WalletService {

    private final WalletRepository walletRepository;
    @Autowired
    public WalletServiceImpl(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    @Override
    public Wallet createWallet(Wallet wallet) {
        return walletRepository.save(wallet);
    }

    @Override
    public List<Wallet> findAllWallet() {
        return walletRepository.findAll();
    }

    @Override
    public WalletDebitResponse debit(WalletDebitRequest walletDebitRequest) {
        Wallet wallet = walletRepository.findWalletByEmail(walletDebitRequest.email())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,"Wallet not found for email: " + walletDebitRequest.email()));

        if(wallet.getBalance().compareTo(walletDebitRequest.amount()) < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Insufficient balance in wallet");
        }

        wallet.setBalance(wallet.getBalance().subtract(walletDebitRequest.amount()));
        walletRepository.save(wallet);
        WalletDebitResponse response = new WalletDebitResponse();
        response.setStatus("SUCCESS");
        response.setTransactionId(UUID.randomUUID().toString());
        response.setMessage("Debited successfully");
        return response;
    }
}
