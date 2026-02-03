package Assignment.LuckPay.dto;

import lombok.*;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LoanApiResponseDto {
    private String loanAccountNumber;
    private List<EmiDetailsDto> emiDetails;
}
