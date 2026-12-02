package case3.account;
import java.util.*;
public final class AccountGroup implements AccountComponent {
    private final String name; private final List<AccountComponent> children=new ArrayList<>();
    public AccountGroup(String name){this.name=name;}
    public void add(AccountComponent account){children.add(account);}
    public long balancePaise(){return children.stream().mapToLong(AccountComponent::balancePaise).sum();}
    public String description(){return name;}
}