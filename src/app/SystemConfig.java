package app;

public final class SystemConfig {
    private static SystemConfig instance;
    private double tax = 0.15;
    private double discount = 0.10;
    private String currency = "USD";

    private SystemConfig() {}

    public static synchronized SystemConfig getInstance() {
        if (instance == null) instance = new SystemConfig();
        return instance;
    }

    public double getTax() { return tax; }
    public double getDiscount() { return discount; }
    public String getCurrency() { return currency; }
}
