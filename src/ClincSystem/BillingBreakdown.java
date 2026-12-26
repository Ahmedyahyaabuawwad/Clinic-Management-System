package ClincSystem;

public class BillingBreakdown {
private double baseFee;
private double additionalFee;
private double discount;

    public BillingBreakdown() {
    }

    public BillingBreakdown(double baseFee, double additionalFee, double discount) {
        this.baseFee = baseFee;
        this.additionalFee = additionalFee;
        this.discount = discount;
    }
    public double calculateTotal(){
        return Math.max(0, baseFee + additionalFee - discount);
    }
    public double getBaseFee() {
        return baseFee;
    }

    public void setBaseFee(double baseFee) {
        this.baseFee = baseFee;
    }

    public double getAdditionalFee() {
        return additionalFee;
    }

    public void setAdditionalFee(double additionalFee) {
        this.additionalFee = additionalFee;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    @Override
    public String toString() {
        return "BillingBreakdown{" + "baseFee=" + baseFee + ", additionalFee=" + additionalFee + ", discount=" + discount + '}';
    }

}
