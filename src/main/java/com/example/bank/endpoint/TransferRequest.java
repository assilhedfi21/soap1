package com.example.bank.endpoint;

import java.math.BigDecimal;
import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "TransferRequest", namespace = "http://example.com/bank")
public class TransferRequest {

    @XmlElement(required = true)
    private Long fromAccountId;

    @XmlElement(required = true)
    private Long toAccountId;

    @XmlElement(required = true)
    private BigDecimal amount;

    // Getters & Setters
    public Long getFromAccountId() { return fromAccountId; }
    public void setFromAccountId(Long fromAccountId) { this.fromAccountId = fromAccountId; }

    public Long getToAccountId() { return toAccountId; }
    public void setToAccountId(Long toAccountId) { this.toAccountId = toAccountId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
}
