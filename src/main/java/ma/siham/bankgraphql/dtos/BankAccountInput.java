package ma.siham.bankgraphql.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import ma.siham.bankgraphql.models.AccountType;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankAccountInput {
    private double balance;
    private String createdAt;
    private AccountType type;

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public AccountType getType() {
        return type;
    }

    public void setType(AccountType type) {
        this.type = type;
    }
}