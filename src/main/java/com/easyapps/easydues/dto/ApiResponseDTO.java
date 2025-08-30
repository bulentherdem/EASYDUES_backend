package com.easyapps.easydues.dto;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.Collections;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * API response wrapper for all endpoints.
 * Data her zaman JSON listesi olacak şekilde
 */
@AllArgsConstructor
@NoArgsConstructor
@Data
public class ApiResponseDTO {

    // Machine-readable code for the message, e.g. "USER_REGISTRATION_SUCCESS"
    private String messageCode;

    // Localized human-readable message
    private String messageTxt;

    // HTTP status code, e.g. 200, 400, 500
    private int httpStatus;

    // Her zaman list olarak dönsün; boş olabilir
    private List<Object> data = Collections.emptyList();

    // Timestamp of the response
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSX")
    private ZonedDateTime timestamp;
}
