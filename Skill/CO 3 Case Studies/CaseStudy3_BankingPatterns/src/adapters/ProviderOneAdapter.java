package case3.adapters;
import case3.ports.*;
public final class ProviderOneAdapter implements PaymentGateway {
    private final ProviderOne provider;
    public ProviderOneAdapter(ProviderOne provider){this.provider=provider;}
    public GatewayResult charge(String account,long amount){return new GatewayResult(true,provider.makePayment(account,amount));}
}