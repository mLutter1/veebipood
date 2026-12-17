package ee.magnus.veebipood.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentData {
    private String account_name;
    private String nonce;
    private String timestamp;
    private BigDecimal amount;
    private String order_reference;
    private String customer_url;
    private String api_username;
}
