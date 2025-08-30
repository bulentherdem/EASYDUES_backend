package com.easyapps.easydues.dto;

import java.time.Instant;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AnnouncementDTO {

    private Long id;

    /** Sistemsel kayıt durumu: 1 - aktif, 0 - silinmiş */
    private int recStatusCode;

    /** Duyuru durumu: 0 - Taslak, 1 - Yayınlandı, 2 - Arşivlendi */
    private int status;

    /** Duyuru başlığı */
    private String title;

    /** Duyuru metni */
    private String content;

    /** Duyuru tarihi */
    private Instant announcementDate;

    /** Yöneticinin ID'si */
    private Long managerId;

    /** Apartmanın ID'si */
    private Long apartmentId;
    private String apartmentName;
}
