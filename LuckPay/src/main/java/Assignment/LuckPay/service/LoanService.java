package Assignment.LuckPay.service;

import Assignment.LuckPay.dto.EmiDetailsDto;
import Assignment.LuckPay.dto.LoanApiResponseDto;
import Assignment.LuckPay.dto.LoanResponseDto;
import Assignment.LuckPay.entity.LoanAccount;
import Assignment.LuckPay.integration.LoanIntegrationClient;
import Assignment.LuckPay.repo.LoanAccountRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class LoanService {

    private final LoanAccountRepository repository;
    private final LoanIntegrationClient loanIntegrationClient;

    public LoanResponseDto getLoanAccount(String loanAccountNumber) throws Exception {

        log.info("Fetching loan details for account {}", loanAccountNumber);

        // ===== TEST MODE JSON =====
//        String json = """
//        {
//          "loanAccountNumber": "1",
//          "emiDetails": [
//            {
//              "month": "April 2024",
//              "emiAmount": 10000,
//              "paidStatus": false,
//              "dueStatus": true
//            },
//            {
//              "month": "March 2024",
//              "emiAmount": 10000,
//              "paidStatus": true,
//              "dueStatus": false
//            }
//          ]
//        }
//        """;
//
//        LoanApiResponseDto apiResponse = objectMapper.readValue(json, LoanApiResponseDto.class);
        
        log.info("Fetching loan details for account {}", loanAccountNumber);

        LoanApiResponseDto apiResponse = loanIntegrationClient.fetchLoanDetails(loanAccountNumber);

        if (apiResponse == null || apiResponse.getEmiDetails() == null) {
            throw new RuntimeException("Invalid response from loan API");
        }


        EmiDetailsDto dueEmi = apiResponse.getEmiDetails()
                .stream()
                .filter(EmiDetailsDto::isDueStatus)
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No due EMI found"));

        LoanAccount loan = LoanAccount.builder()
                .loanAccountNumber(apiResponse.getLoanAccountNumber())
                .dueDate(dueEmi.getMonth())
                .emiAmount(dueEmi.getEmiAmount())
                .build();

        repository.save(loan);
        log.info("Loan data saved for account {}", loanAccountNumber);

        return LoanResponseDto.builder()
                .loanAccountNumber(apiResponse.getLoanAccountNumber())
                .dueDate(dueEmi.getMonth())
                .emiAmount(dueEmi.getEmiAmount())
                .build();
    }
}
