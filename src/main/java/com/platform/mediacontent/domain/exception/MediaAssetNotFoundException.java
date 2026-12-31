package com.platform.mediacontent.domain.exception;

public class MediaAssetNotFoundException extends RuntimeException {
    public MediaAssetNotFoundException(String message) {
        super(message);
    }
}