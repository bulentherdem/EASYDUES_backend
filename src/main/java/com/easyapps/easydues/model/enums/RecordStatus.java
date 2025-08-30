package com.easyapps.easydues.model.enums;


public enum RecordStatus {
    ACTIVE((byte) 1),
    INACTIVE((byte) 2),
    DELETED((byte) 3),
    PENDING((byte) 4),
    APPROVED((byte) 5),
    REJECTED((byte) 6);

    private final byte code;

    RecordStatus(byte code) {
        this.code = code;
    }

    public byte getCode() {
        return code;
    }

    public static RecordStatus fromCode(byte code) {
        for (RecordStatus status : RecordStatus.values()) {
            if (status.code == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("Unknown RecordStatus code: " + code);
    }
}
