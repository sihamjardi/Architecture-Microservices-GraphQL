package ma.siham.bankgraphql.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.siham.bankgraphql.models.TransactionType;

import java.util.Date;

/**
 * Classe DTO utilisée pour les mutations GraphQL
 * Correspond au input BankTransactionInput du schéma GraphQL
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankTransactionInput {

    // ID du compte concerné par la transaction
    private Long accountId;

    // Montant de la transaction
    private double amount;

    // Date de la transaction
    // Passer en String (yyyy-MM-dd)
    private String transactionDate;

    // Type de transaction : DEPOSIT ou WITHDRAWAL
    private TransactionType type;
}
