package com.ledger.wallet_financial_settlement_engine;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    @GetMapping("/ping")
    public String ping()
    {
        return "wallet engine is running";
    }
}
