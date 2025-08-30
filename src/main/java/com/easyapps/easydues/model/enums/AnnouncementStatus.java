package com.easyapps.easydues.model.enums;

public enum AnnouncementStatus {
    DRAFT((byte) 0),      // Taslak / Yayınlanmamış
    PUBLISHED((byte) 1),  // Yayınlandı
    ARCHIVED((byte) 2);   // Arşivlendi

    private final byte code;

    AnnouncementStatus(byte code) {
        this.code = code;
    }

    public byte getCode() {
        return code;
    }

    public static AnnouncementStatus fromCode(byte code) {
        for (AnnouncementStatus status : AnnouncementStatus.values()) {
            if (status.code == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown AnnouncementStatus code: " + code);
    }
}
