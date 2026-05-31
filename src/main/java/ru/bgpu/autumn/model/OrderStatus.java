package ru.bgpu.autumn.model;

public enum OrderStatus {
    CREATED,      // создана
    IN_PROGRESS,  // в работе
    READY,        // готова к выдаче
    CANCELED,     // отменена
    COMPLETED     // завершена
}