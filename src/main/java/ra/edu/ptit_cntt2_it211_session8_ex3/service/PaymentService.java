package ra.edu.ptit_cntt2_it211_session8_ex3.service;

import ra.edu.ptit_cntt2_it211_session8_ex3.model.entity.Transaction;

public interface PaymentService {
    Transaction processDomesticPayment(Double amount, String currency);
    Transaction processInternationalPayment(Double amount, String currency);
    Transaction processRefund(String transactionCode, Double amount);
}
