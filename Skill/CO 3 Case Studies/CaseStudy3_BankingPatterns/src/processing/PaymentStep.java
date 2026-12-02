package case3.processing;
import case3.domain.*;
import case3.ports.PaymentGateway;
public final class PaymentStep implements TransactionStep {
    private final PaymentGateway gateway;
    public PaymentStep(PaymentGateway gateway){this.gateway=gateway;}
    public void execute(Transaction tx,long amount){
        tx.transitionTo(TransactionState.PROCESSING);
        var result=gateway.charge(tx.id(),amount);
        if(result.accepted()) tx.transitionTo(TransactionState.COMPLETED); else tx.transitionTo(TransactionState.FAILED);
        System.out.println("Gateway accepted: "+result.accepted()+"; state: "+tx.state());
    }
}