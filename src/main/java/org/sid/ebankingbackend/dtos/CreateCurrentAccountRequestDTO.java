package org.sid.ebankingbackend.dtos;

import lombok.Data;

@Data
public class CreateCurrentAccountRequestDTO {
    private double initialBalance;
    private double overDraft;
}

