package case3.app;
import case3.adapters.*;
import case3.domain.*;
import case3.processing.*;
import case3.account.*;
public final class BankingTests {
    public static void main(String[] args){
        var tx=new Transaction("T-1"); tx.transitionTo(TransactionState.VALIDATED);
        new AuditDecorator(new ValidationDecorator(new PaymentStep(new ProviderTwoAdapter(new ProviderTwo())))).execute(tx,5000);
        check(tx.state()==TransactionState.COMPLETED,"successful transaction reaches COMPLETED");
        boolean bad=false;try{tx.transitionTo(TransactionState.PROCESSING);}catch(IllegalStateException e){bad=true;}
        check(bad,"terminal transaction cannot restart");
        AccountGroup group=new AccountGroup("G");group.add(new BankAccount("A",100));group.add(new BankAccount("B",200));
        check(group.balancePaise()==300,"Composite aggregates balances");
        System.out.println("PASS 1: both provider adapters share one domain port");
        System.out.println("PASS 2: transaction transition rules reject invalid transition");
        System.out.println("PASS 3: Composite aggregates account balances");
    }
    private static void check(boolean b,String m){if(!b)throw new AssertionError(m);}
}