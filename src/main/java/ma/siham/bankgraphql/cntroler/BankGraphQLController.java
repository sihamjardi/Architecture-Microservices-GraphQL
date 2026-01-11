package ma.siham.bankgraphql.cntroler;
import lombok.AllArgsConstructor;
import ma.siham.bankgraphql.dtos.BankAccountInput;
import ma.siham.bankgraphql.dtos.BankTransactionInput;
import ma.siham.bankgraphql.models.BankAccount;
import ma.siham.bankgraphql.models.BankTransaction;
import ma.siham.bankgraphql.models.TransactionType;
import ma.siham.bankgraphql.repositoris.BankAccountRepository;
import ma.siham.bankgraphql.repositoris.BankTransactionRepository;
import org.springframework.graphql.data.method.annotation.*;
import org.springframework.stereotype.Controller;

import java.util.*;

/**
 * Contrôleur GraphQL principal
 */
@Controller
@AllArgsConstructor
public class BankGraphQLController {

    private BankAccountRepository accountRepository;
    private BankTransactionRepository transactionRepository;

    /* ===================== QUERIES ===================== */

    @QueryMapping
    public List<BankAccount> allAccounts() {
        return accountRepository.findAll();
    }

    @QueryMapping
    public BankAccount accountById(@Argument Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
    }

    @QueryMapping
    public Map<String, Object> balanceStats() {
        long count = accountRepository.count();
        double sum = accountRepository.sumBalances();
        double average = count > 0 ? sum / count : 0;

        return Map.of(
                "count", count,
                "sum", sum,
                "average", average
        );
    }

    @QueryMapping
    public List<BankTransaction> accountTransactions(@Argument Long id) {
        BankAccount account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));
        return transactionRepository.findByAccount(account);
    }


    @QueryMapping
    public Map<String, Object> transactionStats() {
        long count = transactionRepository.count();
        double deposits = transactionRepository.sumByType(TransactionType.DEPOSIT);
        double withdrawals = transactionRepository.sumByType(TransactionType.WITHDRAWAL);

        return Map.of(
                "count", count,
                "totalDeposits", deposits,
                "totalWithdrawals", withdrawals
        );
    }


    /* ===================== MUTATIONS ===================== */

    @MutationMapping
    public BankAccount saveAccount(@Argument("account") BankAccountInput input) {
        BankAccount account = new BankAccount();
        account.setBalance(input.getBalance());
        try {
            account.setCreatedAt(java.sql.Date.valueOf(input.getCreatedAt())); // String -> Date
        } catch (Exception e) {
            throw new RuntimeException("Invalid date format, use yyyy-MM-dd");
        }
        account.setType(input.getType());
        return accountRepository.save(account);
    }


    @MutationMapping
    public BankTransaction addTransaction(@Argument("transaction") BankTransactionInput input) {
        BankAccount account = accountRepository.findById(input.getAccountId())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        BankTransaction tx = new BankTransaction();
        tx.setAmount(input.getAmount());
        tx.setType(input.getType());
        try {
            tx.setTransactionDate(java.sql.Date.valueOf(input.getTransactionDate()));
        } catch (Exception e) {
            throw new RuntimeException("Invalid date format, use yyyy-MM-dd");
        }
        tx.setAccount(account);

        return transactionRepository.save(tx);
    }

}
