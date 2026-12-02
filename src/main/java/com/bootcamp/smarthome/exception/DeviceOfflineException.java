package com.bootcamp.smarthome.exception;

public class DeviceOfflineException extends HomeAutomationException{
    public DeviceOfflineException(String deviceId, String message) {
        super("Device is offline: id=" + deviceId + " " + message);
    }
}