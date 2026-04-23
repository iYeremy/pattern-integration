package app;

public final class SystemConfig {

    private static SystemConfig instance;

    private double tax;
    private double discount;
    private String currency;

    private SystemConfig() {
        this.tax = 0.19;  // 1.9%      
        this.discount = 0.05;   // 5%
        this.currency = "COP"; // moneda 
    }

    public static SystemConfig getInstance() {
        if (instance == null) {
            instance = new SystemConfig();
        }
        return instance;
    }

    public double getTax() {
        return tax;
    }

    public double getDiscount() {
        return discount;
    }

    public String getCurrency() {
        return currency;
    }

    public void setTax(double tax) {
        this.tax = tax;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }
}
