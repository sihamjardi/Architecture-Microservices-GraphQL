package ma.siham.bankgraphql.repositoris;


import ma.siham.bankgraphql.models.BankAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Repository JPA pour les comptes bancaires
 */
public interface BankAccountRepository extends JpaRepository<BankAccount, Long> {

    // Somme totale des soldes
    @Query("SELECT SUM(a.balance) FROM BankAccount a")
    double sumBalances();
}
