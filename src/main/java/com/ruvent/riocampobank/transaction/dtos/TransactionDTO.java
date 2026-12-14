package com.ruvent.riocampobank.transaction.dtos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.ruvent.riocampobank.account.dtos.AccountDTO;
import com.ruvent.riocampobank.account.entity.Account;
import com.ruvent.riocampobank.enums.TransactionStatus;
import com.ruvent.riocampobank.enums.TransactionType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TransactionDTO {

    private Long id;

    private BigDecimal amount;

    private TransactionType transactionType;

    private LocalDateTime transactionDate;

    private String description;

    private TransactionStatus transactionStatus;

    @JsonBackReference // it helps avoid recursion loop by ignoring the accountDTO within the TransactionDTO
    private AccountDTO account;

    //for transfer
    private String sourceAccount;
    private String destinationAccount;

}
