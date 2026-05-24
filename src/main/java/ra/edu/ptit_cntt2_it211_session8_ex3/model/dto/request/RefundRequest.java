package ra.edu.ptit_cntt2_it211_session8_ex3.model.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RefundRequest {

    @Pattern(
            regexp = "^[A-Z0-9]+$",
            message = "Mã giao dịch không hợp lệ"
    )
    private String transactionCode;

    @Min(value = 1, message = "Số tiền phải lớn hơn 0")
    private Double amount;
}
