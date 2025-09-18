public class Main {
    public static void main(String[] args) {
        // Criando múltiplos clientes. Todos usarão a mesma instância do AccountManager.
        Client client1 = new Client("cliente1", "João");
        Client client2 = new Client("cliente2", "Maria");
        Client client3 = new Client("cliente3", "Pedro");

        System.out.println("--- DEMONSTRAÇÃO DO SINGLETON ---");
        AccountManager manager1 = AccountManager.getInstance();
        AccountManager manager2 = AccountManager.getInstance();

        System.out.println("As instâncias de AccountManager são as mesmas? " + (manager1 == manager2));

        System.out.println("\n--- Operações de Clientes ---");

        // Operações do primeiro cliente
        client1.checkBalance();
        client1.deposit(200.0);
        client1.checkBalance();

        System.out.println();

        // Operações do segundo cliente
        client2.checkBalance();
        client2.withdraw(150.0);
        client2.checkBalance();

        System.out.println();

        // Tentando uma operação com saldo insuficiente
        client1.withdraw(1500.0);

        System.out.println();
        client3.deposit(50.0);
        System.out.println("\n--- Saldo Final das Contas ---");
        manager1.listActiveAccounts();
    }
}