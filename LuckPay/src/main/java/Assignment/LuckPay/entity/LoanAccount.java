package Assignment.LuckPay.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "loan_account")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoanAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String loanAccountNumber;

    @Column(nullable = false)
    private String dueDate;

    @Column(nullable = false)
    private Integer emiAmount;
}
