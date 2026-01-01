package org.sid.ebankingbackend.web;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.sid.ebankingbackend.dtos.*;
import org.sid.ebankingbackend.exceptions.CustomerNotFoundException;
import org.sid.ebankingbackend.services.BankAccountService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@Slf4j
@CrossOrigin("*")
public class CustomerRestController {

    private BankAccountService bankAccountService;

    /* ===================== CUSTOMERS ===================== */

    @GetMapping("/customers")
    public List<CustomerDTO> customers() {
        return bankAccountService.listCustomers();
    }

    @GetMapping("/customers/search")
    public List<CustomerDTO> searchCustomers(
            @RequestParam(name = "keyword", defaultValue = "") String keyword
    ) {
        return bankAccountService.searchCustomers("%" + keyword + "%");
    }

    @GetMapping("/customers/{id}")
    public CustomerDTO getCustomer(@PathVariable Long id)
            throws CustomerNotFoundException {
        return bankAccountService.getCustomer(id);
    }

    @PostMapping("/customers")
    public CustomerDTO saveCustomer(@RequestBody CustomerDTO customerDTO) {
        return bankAccountService.saveCustomer(customerDTO);
    }

    @PutMapping("/customers/{id}")
    public CustomerDTO updateCustomer(
            @PathVariable Long id,
            @RequestBody CustomerDTO customerDTO
    ) {
        customerDTO.setId(id);
        return bankAccountService.updateCustomer(customerDTO);
    }

    @DeleteMapping("/customers/{id}")
    public void deleteCustomer(@PathVariable Long id) {
        bankAccountService.deleteCustomer(id);
    }

    /* ===================== ACCOUNTS FOR CUSTOMER ===================== */

    @PostMapping("/customers/{id}/accounts/current")
    public CurrentBankAccountDTO createCurrentAccount(
            @PathVariable Long id,
            @RequestBody CreateCurrentAccountRequestDTO dto
    ) throws CustomerNotFoundException {

        return bankAccountService.saveCurrentBankAccount(
                dto.getInitialBalance(),   // ✅ FIXED
                dto.getOverDraft(),
                id
        );
    }

    @PostMapping("/customers/{id}/accounts/saving")
    public SavingBankAccountDTO createSavingAccount(
            @PathVariable Long id,
            @RequestBody CreateSavingAccountRequestDTO dto
    ) throws CustomerNotFoundException {

        return bankAccountService.saveSavingBankAccount(
                dto.getInitialBalance(),   // ✅ FIXED
                dto.getInterestRate(),
                id
        );
    }
}
