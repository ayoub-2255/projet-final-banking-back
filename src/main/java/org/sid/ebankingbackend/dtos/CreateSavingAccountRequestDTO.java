package org.sid.ebankingbackend.dtos;

import lombok.Data;

@Data
public class CreateSavingAccountRequestDTO {
    private double initialBalance;
    private double interestRate;
}

