package com.example.bank.endpoint;

import java.math.BigDecimal;
import jakarta.xml.bind.annotation.*;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "TransferResponse", namespace = "http://example.com/bank")
public class TransferResponse {

    @XmlElement(required = true)
    private BigDecimal newBalance;

    public BigDecimal getNewBalance() { return newBalance; }
    public void setNewBalance(BigDecimal newBalance) { this.newBalance = newBalance; }
}
