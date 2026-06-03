package ra.edu.ptit_cntt2_it211_session18_ex1.model.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiDataReponse<T> {
    private Boolean success;
    private String message;
    private T data;
    private HttpStatus httpStatus;
}
