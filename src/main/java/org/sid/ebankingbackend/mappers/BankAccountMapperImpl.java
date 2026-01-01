package org.sid.ebankingbackend.mappers;

import org.sid.ebankingbackend.dtos.*;
import org.sid.ebankingbackend.entities.*;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
public class BankAccountMapperImpl {

    /* ===================== CUSTOMER ===================== */

    public CustomerDTO fromCustomer(Customer customer) {
        CustomerDTO dto = new CustomerDTO();
        BeanUtils.copyProperties(customer, dto);

        if (customer.getBankAccounts() != null) {
            dto.setBankAccounts(
                    customer.getBankAccounts()
                            .stream()
                            .map(this::fromBankAccount)
                            .collect(Collectors.toList())
            );
        }
        return dto;
    }

    // ✅ THIS METHOD WAS MISSING — REQUIRED BY SERVICE
    public Customer fromCustomerDTO(CustomerDTO dto) {
        Customer customer = new Customer();
        BeanUtils.copyProperties(dto, customer);
        return customer;
    }

    /* ===================== BANK ACCOUNT ===================== */

    public BankAccountDTO fromBankAccount(BankAccount bankAccount) {
        BankAccountDTO dto = new BankAccountDTO();
        dto.setId(bankAccount.getId());
        dto.setBalance(bankAccount.getBalance());
        dto.setType(bankAccount.getClass().getSimpleName());

        if (bankAccount.getCustomer() != null) {
            dto.setCustomerId(bankAccount.getCustomer().getId());
            dto.setCustomerName(bankAccount.getCustomer().getName());
        }
        return dto;
    }

    public CurrentBankAccountDTO fromCurrentBankAccount(CurrentAccount account) {
        CurrentBankAccountDTO dto = new CurrentBankAccountDTO();
        BeanUtils.copyProperties(account, dto);
        dto.setType(account.getClass().getSimpleName());
        return dto;
    }

    public SavingBankAccountDTO fromSavingBankAccount(SavingAccount account) {
        SavingBankAccountDTO dto = new SavingBankAccountDTO();
        BeanUtils.copyProperties(account, dto);
        dto.setType(account.getClass().getSimpleName());
        return dto;
    }

    /* ===================== OPERATIONS ===================== */

    public AccountOperationDTO fromAccountOperation(AccountOperation op) {
        AccountOperationDTO dto = new AccountOperationDTO();
        BeanUtils.copyProperties(op, dto);
        return dto;
    }
}
