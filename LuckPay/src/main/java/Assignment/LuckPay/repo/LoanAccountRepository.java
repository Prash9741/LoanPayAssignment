package Assignment.LuckPay.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Assignment.LuckPay.entity.LoanAccount;

@Repository
public interface LoanAccountRepository extends JpaRepository<LoanAccount, Long> {
}