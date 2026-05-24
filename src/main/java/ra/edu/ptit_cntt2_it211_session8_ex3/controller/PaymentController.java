package ra.edu.ptit_cntt2_it211_session8_ex3.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.ptit_cntt2_it211_session8_ex3.model.dto.request.PaymentRequest;
import ra.edu.ptit_cntt2_it211_session8_ex3.model.dto.request.RefundRequest;
import ra.edu.ptit_cntt2_it211_session8_ex3.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session8_ex3.model.entity.Transaction;
import ra.edu.ptit_cntt2_it211_session8_ex3.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/domestic")
    public ResponseEntity<ApiDataResponse<Transaction>> domestic(
            @Valid @RequestBody PaymentRequest request
    ) {

        Transaction transaction =
                paymentService.processDomesticPayment(
                        request.getAmount(),
                        request.getCurrency()
                );

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Thanh toán nội địa thành công",
                        transaction,
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }

    @PostMapping("/international")
    public ResponseEntity<ApiDataResponse<Transaction>> international(
            @Valid @RequestBody PaymentRequest request
    ) {

        Transaction transaction =
                paymentService.processInternationalPayment(
                        request.getAmount(),
                        request.getCurrency()
                );

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Thanh toán quốc tế thành công",
                        transaction,
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }

    @PostMapping("/refund")
    public ResponseEntity<ApiDataResponse<Transaction>> refund(
            @Valid @RequestBody RefundRequest request
    ) {

        Transaction transaction =
                paymentService.processRefund(
                        request.getTransactionCode(),
                        request.getAmount()
                );

        return new ResponseEntity<>(
                new ApiDataResponse<>(
                        true,
                        "Hoàn tiền thành công",
                        transaction,
                        HttpStatus.OK
                ),
                HttpStatus.OK
        );
    }

}
