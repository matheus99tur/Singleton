class Client {
    private final String clientId;
    private final String name;
    private final AccountManager accountManager;

    public Client(String clientId, String name) {
        this.clientId = clientId;
        this.name = name;
        this.accountManager = AccountManager.getInstance();
    }

    public String getClientId() {
        return clientId;
    }

    public String getName() {
        return name;
    }

    public void deposit(double amount) {
        System.out.printf("%s (%s) está depositando R$%.2f...%n", name, clientId, amount);
        accountManager.deposit(clientId, amount);
    }

    public void withdraw(double amount) {
        System.out.printf("%s (%s) está sacando R$%.2f...%n", name, clientId, amount);
        accountManager.withdraw(clientId, amount);
    }

    public void checkBalance() {
        System.out.printf("%s (%s) está verificando o saldo...%n", name, clientId);
        accountManager.checkBalance(clientId);
    }
}
