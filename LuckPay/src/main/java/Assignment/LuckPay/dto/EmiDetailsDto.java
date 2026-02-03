package Assignment.LuckPay.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EmiDetailsDto {
    private String month;
    private Integer emiAmount;
    private boolean paidStatus;
    private boolean dueStatus;
}
