package org.sid.ebankingbackend.dtos;

import lombok.Data;

@Data
public class BankAccountDTO {

    private String id;
    private double balance;
    private String type;
    private Long customerId;
    private String customerName;
}
