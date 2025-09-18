import java.util.HashMap;
import java.util.Map;

public final class AccountManager {
    private static final AccountManager INSTANCE = new AccountManager();
    private final Map<String, Double> accounts = new HashMap<>();
    private AccountManager() {
        // Inicializando algumas contas para demonstração
        accounts.put("cliente1", 1000.0);
        accounts.put("cliente2", 500.0);
    }

    /**
     * Retorna a única instância do AccountManager.
     *
     * @return A instância única do AccountManager.
     */
    public static AccountManager getInstance() {
        return INSTANCE;
    }

    /**
     * Deposita um valor na conta de um cliente.
     *
     * @param accountId O ID da conta.
     * @param amount    O valor a ser depositado.
     */
    public void deposit(String accountId, double amount) {
        if (accounts.containsKey(accountId)) {
            double currentBalance = accounts.get(accountId);
            accounts.put(accountId, currentBalance + amount);
            System.out.printf("Depósito de R$%.2f realizado na conta %s. Novo saldo: R$%.2f%n", amount, accountId, accounts.get(accountId));
        } else {
            System.out.printf("Erro: Conta %s não encontrada.%n", accountId);
        }
    }

    /**
     * Saca um valor da conta de um cliente.
     *
     * @param accountId O ID da conta.
     * @param amount    O valor a ser sacado.
     */
    public void withdraw(String accountId, double amount) {
        if (accounts.containsKey(accountId)) {
            double currentBalance = accounts.get(accountId);
            if (currentBalance >= amount) {
                accounts.put(accountId, currentBalance - amount);
                System.out.printf("Saque de R$%.2f realizado na conta %s. Novo saldo: R$%.2f%n", amount, accountId, accounts.get(accountId));
            } else {
                System.out.printf("Erro: Saldo insuficiente na conta %s. Saldo atual: R$%.2f%n", accountId, currentBalance);
            }
        } else {
            System.out.printf("Erro: Conta %s não encontrada.%n", accountId);
        }
    }

    /**
     * Exibe o saldo da conta de um cliente.
     *
     * @param accountId O ID da conta.
     */
    public void checkBalance(String accountId) {
        if (accounts.containsKey(accountId)) {
            System.out.printf("Saldo da conta %s: R$%.2f%n", accountId, accounts.get(accountId));
        } else {
            System.out.printf("Erro: Conta %s não encontrada.%n", accountId);
        }
    }
    public void listActiveAccounts() {
        System.out.println("--- Contas Ativas ---");
        accounts.forEach((accountId, balance) -> System.out.printf("Conta: %s, Saldo: R$%.2f%n", accountId, balance));
        System.out.println("---------------------");
    }
}
