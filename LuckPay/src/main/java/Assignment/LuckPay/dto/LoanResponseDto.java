package Assignment.LuckPay.dto;

import lombok.*;

@Getter @Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoanResponseDto {
    private String loanAccountNumber;
    private String dueDate;
    private Integer emiAmount;
}