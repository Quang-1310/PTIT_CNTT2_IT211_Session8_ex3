package ra.edu.ptit_cntt2_it211_session8_ex3.model.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentRequest {

    @Min(value = 1, message = "Amount phải lớn hơn 0")
    private Double amount;

    @NotBlank(message = "Currency không được để trống")
    private String currency;
}
