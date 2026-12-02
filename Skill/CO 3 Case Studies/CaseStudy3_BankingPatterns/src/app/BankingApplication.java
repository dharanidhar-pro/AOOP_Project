package case3.app;
import case3.adapters.*;
import case3.domain.*;
import case3.processing.*;
import case3.account.*;
public final class BankingApplication {
    public static void main(String[] args){
        var tx=new Transaction("TX-9001");
        tx.transitionTo(TransactionState.VALIDATED);
        TransactionStep stack=new AuditDecorator(new ValidationDecorator(new PaymentStep(new ProviderOneAdapter(new ProviderOne()))));
        stack.execute(tx,125000);
        AccountGroup group=new AccountGroup("Family Accounts");
        group.add(new BankAccount("Savings",250000)); group.add(new BankAccount("Current",125000));
        System.out.println(new AccountView(group,new TextAccountRenderer()).render());
        System.out.println("Five Boolean flags would create "+(1<<5)+" combinations.");
    }
}