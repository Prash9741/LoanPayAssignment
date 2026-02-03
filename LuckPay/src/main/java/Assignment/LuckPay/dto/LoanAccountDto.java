package Assignment.LuckPay.dto;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "loan_account")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanAccountDto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String loanAccountNumber;
    private String dueDate;
    private Integer emiAmount;
}
