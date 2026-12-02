package case3.adapters;
import case3.ports.*;
public final class ProviderTwoAdapter implements PaymentGateway {
    private final ProviderTwo provider;
    public ProviderTwoAdapter(ProviderTwo provider){this.provider=provider;}
    public GatewayResult charge(String account,long amount){int code=provider.debitCustomer(account,amount);return new GatewayResult(code==200,"P2-"+account);}
}