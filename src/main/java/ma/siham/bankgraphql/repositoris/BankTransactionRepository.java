package ma.siham.bankgraphql.repositoris;


import ma.siham.bankgraphql.models.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

/**
 * Repository JPA pour les transactions bancaires
 */
public interface BankTransactionRepository extends JpaRepository<BankTransaction, Long> {

    // Transactions par compte
    List<BankTransaction> findByAccount(BankAccount account);

    // Somme par type de transaction
    @Query("SELECT SUM(t.amount) FROM BankTransaction t WHERE t.type = :type")
    double sumByType(TransactionType type);
}
