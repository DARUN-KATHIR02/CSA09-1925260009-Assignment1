package model;

import java.math.BigDecimal;
import java.util.Objects;

public class Bill {
    private final String billId;
    private final Patient patient;
    private final BigDecimal grossAmount;
    private final BigDecimal discount;
    private final BigDecimal amountDue;
    private boolean paid;

    public Bill(String id, Patient patient, BigDecimal gross, BigDecimal discount) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Bill ID is required");
        this.patient = Objects.requireNonNull(patient);
        if (gross == null || discount == null || gross.signum() < 0 || discount.signum() < 0 || discount.compareTo(gross) > 0)
            throw new IllegalArgumentException("Invalid bill amounts");
        this.billId = id; this.grossAmount = gross; this.discount = discount;
        this.amountDue = gross.subtract(discount); this.paid = false;
    }
    public void markPaid() { paid = true; }
    public String getBillId() { return billId; }
    public Patient getPatient() { return patient; }
    public BigDecimal getGrossAmount() { return grossAmount; }
    public BigDecimal getDiscount() { return discount; }
    public BigDecimal getAmountDue() { return amountDue; }
    public boolean isPaid() { return paid; }
}