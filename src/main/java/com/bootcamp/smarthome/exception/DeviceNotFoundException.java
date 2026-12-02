package com.bootcamp.smarthome.exception;

public class DeviceNotFoundException extends RuntimeException {
    public DeviceNotFoundException(String deviceId, String message) {
        super("Device not found: id=" + deviceId + " " + message);
    }
}
