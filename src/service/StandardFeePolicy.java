package service;
import model.Patient;
import java.math.BigDecimal;
import java.math.RoundingMode;
public class StandardFeePolicy implements FeePolicy {
    @Override public BigDecimal calculate(BigDecimal baseFee, Patient patient, boolean teleconsultation) {
        BigDecimal fee = teleconsultation ? baseFee.multiply(new BigDecimal("0.80")) : baseFee;
        return fee.setScale(2, RoundingMode.HALF_UP);
    }
}