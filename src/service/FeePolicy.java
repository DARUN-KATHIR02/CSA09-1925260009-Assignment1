package service;
import model.Patient;
import java.math.BigDecimal;
public interface FeePolicy {
    BigDecimal calculate(BigDecimal baseFee, Patient patient, boolean teleconsultation);
}