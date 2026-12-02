package case3.account;
public final class BankAccount implements AccountComponent {
    private final String name; private final long balance;
    public BankAccount(String name,long balance){this.name=name;this.balance=balance;}
    public long balancePaise(){return balance;}
    public String description(){return name;}
}