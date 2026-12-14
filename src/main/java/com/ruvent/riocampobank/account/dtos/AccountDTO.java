package com.ruvent.riocampobank.account.dtos;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.ruvent.riocampobank.auth_users.dtos.UserDTO;
import com.ruvent.riocampobank.auth_users.entity.User;
import com.ruvent.riocampobank.enums.AccountStatus;
import com.ruvent.riocampobank.enums.AccountType;
import com.ruvent.riocampobank.enums.Currency;
import com.ruvent.riocampobank.transaction.dtos.TransactionDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@AllArgsConstructor
@NoArgsConstructor
public class AccountDTO {

    private Long id;

    private String accountNumber;

    private BigDecimal balance;

    private AccountType accountType;

    @JsonBackReference // this will not be added to the account dto. it will be ignored to avoid back reference loop
    private UserDTO user;

    private Currency currency;

    private AccountStatus accountStatus;

    @JsonManagedReference // it helps avoid recursion loop by ignoring the accountDTO within the TransactionDTO
    private List<TransactionDTO> transactions;

    private LocalDateTime closedAt;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
