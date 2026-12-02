package case5.adapters;
/** Simulates a third-party diagnostic API with a vendor-specific method. */
public final class ExternalDiagnosticLab {
    public String inspectDevice(String serialNumber){return "OK:"+serialNumber;}
}