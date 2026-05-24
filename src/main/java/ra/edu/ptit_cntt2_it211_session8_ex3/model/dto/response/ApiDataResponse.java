package ra.edu.ptit_cntt2_it211_session8_ex3.model.dto.response;

import lombok.*;
import org.springframework.http.HttpStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiDataResponse<T> {

    private Boolean success;

    private String message;

    private T data;

    private HttpStatus status;
}
