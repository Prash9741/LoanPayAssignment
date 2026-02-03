package Assignment.LuckPay.integration;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import Assignment.LuckPay.dto.LoanApiResponseDto;

@Component
@Slf4j
public class LoanIntegrationClient {

	@Autowired
    private RestTemplate restTemplate = new RestTemplate();

    public LoanApiResponseDto fetchLoanDetails(String loanAccountNumber) {
        String url = "https://demo9993930.mockable.io/loanaccount/" + loanAccountNumber;
        log.info("Calling external loan API: {}", url);
        return restTemplate.getForObject(url, LoanApiResponseDto.class);
    }
}