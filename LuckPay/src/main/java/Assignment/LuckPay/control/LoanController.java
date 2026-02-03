package Assignment.LuckPay.control;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import Assignment.LuckPay.dto.LoanResponseDto;
import Assignment.LuckPay.service.LoanService;

@RestController
@RequestMapping("/loanaccount")
public class LoanController {

	@Autowired
    private LoanService loanService;

    @GetMapping("/{loanAccountNumber}")
    public LoanResponseDto getLoanAccount( @PathVariable String loanAccountNumber) throws Exception{
        return loanService.getLoanAccount(loanAccountNumber);
    }
}
