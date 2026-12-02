package case1.domain;
/** Law of Demeter example: callers ask Customer for the required delivery city. */
public final class Customer {
    private final Address address;
    public Customer(Address address) { this.address = address; }
    public String deliveryCity() { return address.city(); }
}
