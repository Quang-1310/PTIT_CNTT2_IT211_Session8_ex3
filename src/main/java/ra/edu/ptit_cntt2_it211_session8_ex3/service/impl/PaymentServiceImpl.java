package ra.edu.ptit_cntt2_it211_session8_ex3.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session8_ex3.annotation.RequireManagerApproval;
import ra.edu.ptit_cntt2_it211_session8_ex3.annotation.RequireOtp;
import ra.edu.ptit_cntt2_it211_session8_ex3.model.entity.Transaction;
import ra.edu.ptit_cntt2_it211_session8_ex3.repository.TransactionRepository;
import ra.edu.ptit_cntt2_it211_session8_ex3.service.PaymentService;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final TransactionRepository transactionRepository;

    @Override
    public Transaction processDomesticPayment(Double amount, String currency) {
        Transaction transaction = Transaction.builder()
                .amount(amount)
                .currency(currency)
                .transactionCode("TXN1")
                .type("DOMESTIC")
                .build();

        return transactionRepository.save(transaction);
    }

    @Override
    @RequireOtp
    public Transaction processInternationalPayment(Double amount, String currency) {
        Transaction transaction = Transaction.builder()
                .amount(amount)
                .currency(currency)
                .transactionCode("TXN2")
                .type("INTERNATIONAL")
                .build();

        return transactionRepository.save(transaction);
    }

    @Override
    @RequireManagerApproval
    public Transaction processRefund(String transactionCode, Double amount) {
        Transaction transaction = Transaction.builder()
                .transactionCode(transactionCode)
                .amount(amount)
                .type("REFUND")
                .build();

        return transactionRepository.save(transaction);
    }
}
