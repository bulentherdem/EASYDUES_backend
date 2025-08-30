package com.easyapps.easydues.util;

import com.easyapps.easydues.dto.ApiResponseDTO;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Collections;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;

@Component
public class ApiResponseHelper {

    /** Her zaman List<Object> dönen basit success metodu */
    public ApiResponseDTO buildSuccess(String messageCode, String messageTxt, List<Object> data) {
        ApiResponseDTO response = new ApiResponseDTO();
        response.setMessageCode(messageCode);
        response.setMessageTxt(messageTxt);
        response.setHttpStatus(HttpStatus.OK.value());
        response.setTimestamp(ZonedDateTime.now(ZoneOffset.UTC));
        response.setData(data != null ? data : Collections.emptyList());
        return response;
    }

    public ApiResponseDTO buildSuccessSingle(String messageCode, String messageTxt, Object singleData) {
        return buildSuccess(messageCode, messageTxt, singleData != null
                ? Collections.singletonList(singleData)
                : Collections.emptyList());
    }

    public ApiResponseDTO buildEmptySuccess(String messageCode, String messageTxt) {
        return buildSuccess(messageCode, messageTxt, Collections.emptyList());
    }
}
