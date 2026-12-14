package com.ruvent.riocampobank.transaction.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.ruvent.riocampobank.enums.TransactionStatus;
import com.ruvent.riocampobank.enums.TransactionType;
import lombok.Data;

import java.math.BigDecimal;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class TransactionRequest {

    private TransactionType transactionType;
    private BigDecimal amount;
    private String accountNumber;
    private String description;

    private String destinationAccountNumber; // the receiving account number if it is a transfer
}
