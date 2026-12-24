package service;
import model.Patient;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class SubsidisedFeePolicy implements FeePolicy {
    private final BigDecimal discountRate;
    public SubsidisedFeePolicy(BigDecimal discountRate) {
        if (discountRate == null || discountRate.signum() < 0 || discountRate.compareTo(BigDecimal.ONE) > 0)
            throw new IllegalArgumentException("Discount rate must be from 0 to 1");
        this.discountRate = discountRate;
    }
    @Override public BigDecimal calculate(BigDecimal baseFee, Patient patient, boolean teleconsultation) {
        BigDecimal fee = teleconsultation ? baseFee.multiply(new BigDecimal("0.80")) : baseFee;
        if (patient.isSubsidyEligible()) fee = fee.multiply(BigDecimal.ONE.subtract(discountRate));
        return fee.setScale(2, RoundingMode.HALF_UP);
    }
}